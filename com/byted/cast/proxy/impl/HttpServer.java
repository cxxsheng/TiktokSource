package com.byted.cast.proxy.impl;

import X.C2176681A0p;
import X.C2176691A0q;
import X.C2176701A0r;
import X.C440410H8q;
import X.InterfaceC2176731A0u;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.byted.cast.proxy.CastProxyMonitor;
import com.byted.cast.proxy.CastProxyType;
import com.byted.cast.proxy.Config;
import com.byted.cast.proxy.Event;
import com.byted.cast.proxy.ILogger;
import com.byted.cast.proxy.IMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.danikula.videocache.ProxyCacheException;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.Socket;
import java.net.SocketException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.nanohttpd.protocols.http.NanoHTTPD;
import org.nanohttpd.protocols.http.response.Response;
import org.nanohttpd.protocols.http.response.Status;

/* loaded from: classes41.dex */
public class HttpServer extends NanoHTTPD {
    public String appId;
    public final Handler castProxyHandler;
    public final HandlerThread castProxyHandlerThread;
    public final Config config;
    public Context context;
    public String domain;
    public boolean enableDebug;
    public C2176681A0p httpProxyCacheServer;
    public String lastEncodeData;
    public UrlData lastUrlData;
    public ILogger logger;
    public IMonitor monitor;
    public volatile MyInputStream myInputStream;
    public CastProxyType type;

    public class MyInputStream extends InputStream {
        public volatile boolean isStopped;

        @Override // java.io.InputStream
        public int read() {
            return 0;
        }

        public void stop() {
            this.isStopped = true;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.isStopped) {
                HttpServer.this.clear();
            }
            super.close();
        }

        public MyInputStream() {
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr) {
            return super.read(bArr);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws JSONException {
            if (bArr != null) {
                if (i >= 0 && i2 >= 0 && i2 <= bArr.length - i) {
                    int i3 = 0;
                    if (i2 == 0) {
                        HttpServer.this.printDebugInfo("read len is 0");
                        return 0;
                    }
                    if (this.isStopped) {
                        HttpServer.this.printDebugInfo("read isStopped");
                        HttpServer.this.notifyError(24000010, "read has stopped.");
                        return -1;
                    }
                    byte[] bArrConsume = Utils.getInstance().consume();
                    if (bArrConsume == null) {
                        HttpServer httpServer = HttpServer.this;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("isWriteOver: ");
                        sb.append(Utils.getInstance().isWriteOver);
                        sb.append(", size: ");
                        sb.append(Utils.getInstance().QUEUE.size());
                        httpServer.printDebugInfo(StringBuilderCache.release(sb));
                        HttpServer httpServer2 = HttpServer.this;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("isWriteOver: ");
                        sb2.append(Utils.getInstance().isWriteOver);
                        sb2.append(", size: ");
                        sb2.append(Utils.getInstance().QUEUE.size());
                        httpServer2.notifyError(24000009, StringBuilderCache.release(sb2));
                        return -1;
                    }
                    if (bArrConsume.length > i2) {
                        HttpServer.this.printWarnInfo("result len is longer than len");
                    }
                    while (i3 < bArrConsume.length && i3 < i2) {
                        bArr[i + i3] = bArrConsume[i3];
                        i3++;
                    }
                    return i3;
                }
                HttpServer.this.printDebugInfo("read index out of bounds");
                throw new IndexOutOfBoundsException();
            }
            HttpServer.this.printDebugInfo("read npe");
            throw null;
        }
    }

    public String getProxy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("domain:");
        sb.append(this.domain);
        printDebugInfo(StringBuilderCache.release(sb));
        return this.domain;
    }

    public void clear() {
        printDebugInfo("clear");
        if (this.myInputStream != null) {
            this.myInputStream.stop();
        }
        this.myInputStream = null;
        try {
            DecodeUtil.stopFfmpegDecode();
            DecodeUtil.releaseMediaCodec();
            Utils.getInstance().clear();
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopFfmpegDecode Exception: ");
            sb.append(th);
            printWarnInfo(StringBuilderCache.release(sb));
        }
    }

    @Override // org.nanohttpd.protocols.http.NanoHTTPD
    public boolean stop() {
        clear();
        C2176681A0p c2176681A0p = this.httpProxyCacheServer;
        if (c2176681A0p != null) {
            c2176681A0p.LIZLLL("Shutdown proxy server");
            synchronized (c2176681A0p.LIZ) {
                for (C2176701A0r c2176701A0r : ((ConcurrentHashMap) c2176681A0p.LIZIZ).values()) {
                    if (c2176701A0r.LIZJ != null) {
                        c2176701A0r.LIZJ = null;
                    }
                    c2176701A0r.LIZ.set(0);
                }
                ((ConcurrentHashMap) c2176681A0p.LIZIZ).clear();
            }
        }
        this.httpProxyCacheServer = null;
        return super.stop();
    }

    public void enableDebug(boolean z) {
        this.enableDebug = z;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setCastProxyType(CastProxyType castProxyType) {
        this.type = castProxyType;
    }

    public void setLogger(ILogger iLogger) {
        this.logger = iLogger;
    }

    public void setMonitor(IMonitor iMonitor) {
        this.monitor = iMonitor;
    }

    public void setProxy(String str) {
        this.domain = str;
    }

    private void printErrorInfo(String str) {
        ILogger iLogger = this.logger;
        if (iLogger != null) {
            iLogger.onError("CastProxy.HttpServer", str);
        }
    }

    public void printDebugInfo(String str) {
        ILogger iLogger;
        if (this.enableDebug && (iLogger = this.logger) != null) {
            iLogger.onDebug("CastProxy.HttpServer", str);
        }
    }

    public void printWarnInfo(String str) {
        ILogger iLogger = this.logger;
        if (iLogger != null) {
            iLogger.onWarn("CastProxy.HttpServer", str);
        }
    }

    private String getEncodedDataFromUrl(String str) {
        try {
            String[] strArrSplit = str.split("/");
            if (strArrSplit.length >= 4) {
                return strArrSplit[3];
            }
            return "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private String getFilePathFromUrl(String str) {
        try {
            return str.substring(0, str.lastIndexOf(47));
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private byte[] inputStreamToByteArray(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                inputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    private boolean isMeetDecodeRequirement(String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "none") && str.getBytes().length >= 16) {
            return true;
        }
        return false;
    }

    private void notifyReceiveUrlEvent(String str) throws JSONException {
        HashMap map = new HashMap();
        map.put("request", str);
        CastProxyMonitor.getInstance().notifyEvent("bytecastsdk_indicator_receive_url", map);
    }

    private void initByConfig(Config config) {
        String proxy = config.getProxy();
        if (!TextUtils.isEmpty(proxy)) {
            setProxy(proxy);
        }
        setAppId(config.getAppId());
        setCastProxyType(config.getCastProxyType());
        enableDebug(config.isEnableDebug());
        setLogger(config.getLogger());
        setMonitor(config.getMonitor());
        setServerListener(config.getServerListener());
    }

    private boolean isLocalHost(String str) {
        String host;
        try {
            host = new URI(str).getHost();
        } catch (URISyntaxException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("URISyntaxException: ");
            sb.append(e);
            printErrorInfo(StringBuilderCache.release(sb));
            host = null;
        }
        if (!"localhost".equals(host) && !"127.0.0.1".equals(host)) {
            return false;
        }
        return true;
    }

    private UrlData decodeUrlData(String str) throws UnsupportedEncodingException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("decodeUrlData origin data is ");
        sb.append(str);
        printDebugInfo(StringBuilderCache.release(sb));
        byte[] bArrDecode = Base64.decode(EncryptUtils.urlDecoded(str), 8);
        byte[] bArr = new byte[32];
        byte[] bArr2 = new byte[32];
        int length = (bArrDecode.length - 32) - 32;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArrDecode, 0, bArr, 0, 32);
        System.arraycopy(bArrDecode, bArrDecode.length - 32, bArr2, 0, 32);
        System.arraycopy(bArrDecode, 32, bArr3, 0, length);
        byte[] bytes = "bytedance".getBytes("UTF-8");
        byte[] bArr4 = new byte[32];
        System.arraycopy(bytes, 0, bArr4, 0, bytes.length);
        System.arraycopy(bArr2, 2, bArr4, bytes.length, 32 - bytes.length);
        String strDecryptData = EncryptUtils.decryptData(bArr3, EncryptUtils.decrypt(bArr, bArr4));
        UrlData urlData = (UrlData) GsonUtils.fromJsonIgnoreException(strDecryptData, UrlData.class);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("decryptData is ");
        sb2.append(strDecryptData);
        printDebugInfo(StringBuilderCache.release(sb2));
        return urlData;
    }

    private byte[] httpget(String str) throws ProtocolException {
        HttpURLConnection httpURLConnection;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request http ");
        sb.append(str);
        printDebugInfo(StringBuilderCache.release(sb));
        byte[] bArrInputStreamToByteArray = null;
        try {
            URL url = new URL(str);
            if (str.startsWith("https")) {
                httpURLConnection = (HttpsURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url);
            } else {
                httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url);
            }
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(10000);
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Connection", "close");
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) == 200) {
                bArrInputStreamToByteArray = inputStreamToByteArray(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection));
                return bArrInputStreamToByteArray;
            }
        } catch (Exception e) {
            IMonitor iMonitor = this.monitor;
            if (iMonitor != null) {
                iMonitor.onException("request url : ", e);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("request http fail. ");
            sb2.append(e);
            printErrorInfo(StringBuilderCache.release(sb2));
        }
        return bArrInputStreamToByteArray;
    }

    @Override // org.nanohttpd.protocols.http.NanoHTTPD
    public Response serve(InterfaceC2176731A0u interfaceC2176731A0u) throws JSONException, SocketException {
        UrlData urlDataDecodeUrlData;
        boolean z;
        UrlData urlData;
        notifyReceiveUrlEvent(interfaceC2176731A0u.LIZIZ());
        long jCurrentTimeMillis = System.currentTimeMillis();
        String uri = interfaceC2176731A0u.getUri();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive http request url: ");
        sb.append(uri);
        sb.append(", request is ");
        sb.append(interfaceC2176731A0u.LIZIZ());
        printDebugInfo(StringBuilderCache.release(sb));
        if (uri == null) {
            dealErrMsg(jCurrentTimeMillis, "receive url is null");
            return super.serve(interfaceC2176731A0u);
        }
        if (isLocalHost(uri)) {
            dealErrMsg(jCurrentTimeMillis, "receive url is local address");
            return super.serve(interfaceC2176731A0u);
        }
        if (Utils.switchSocketOptimization) {
            try {
                Socket socketLIZ = interfaceC2176731A0u.LIZ();
                socketLIZ.setSoTimeout(Utils.socketTimeout);
                socketLIZ.setSendBufferSize(Utils.socketBufferLength);
            } catch (SocketException e) {
                printErrorInfo(e.getMessage());
            }
        }
        Utils.requestId = UUID.randomUUID().toString();
        if (uri.contains(this.domain)) {
            try {
                String encodedDataFromUrl = getEncodedDataFromUrl(uri);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("encodeData is ");
                sb2.append(encodedDataFromUrl);
                printDebugInfo(StringBuilderCache.release(sb2));
                if (TextUtils.equals(this.lastEncodeData, encodedDataFromUrl) && (urlData = this.lastUrlData) != null) {
                    urlDataDecodeUrlData = urlData.deepCopy();
                } else {
                    urlDataDecodeUrlData = decodeUrlData(encodedDataFromUrl);
                    if (urlDataDecodeUrlData == null) {
                        return super.serve(interfaceC2176731A0u);
                    }
                    this.lastUrlData = urlDataDecodeUrlData.deepCopy();
                    this.lastEncodeData = encodedDataFromUrl;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("url is ");
                sb3.append(urlDataDecodeUrlData.getOriginUrl());
                printDebugInfo(StringBuilderCache.release(sb3));
                if (!uri.contains("castproxy_resource") && (uri.endsWith(".m3u8") || uri.endsWith(".ts"))) {
                    String filePathFromUrl = getFilePathFromUrl(urlDataDecodeUrlData.getOriginUrl());
                    String strSubstring = uri.substring(uri.lastIndexOf(encodedDataFromUrl) + encodedDataFromUrl.length());
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(filePathFromUrl);
                    sb4.append(strSubstring);
                    urlDataDecodeUrlData.setOriginUrl(StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("url is ");
                    sb5.append(urlDataDecodeUrlData.getOriginUrl());
                    sb5.append(", filePath is ");
                    sb5.append(filePathFromUrl);
                    sb5.append(", suffix is ");
                    sb5.append(strSubstring);
                    printDebugInfo(StringBuilderCache.release(sb5));
                }
                Utils.outputResolution = urlDataDecodeUrlData.getOutputResolution();
                if (this.monitor != null) {
                    String mediaType = urlDataDecodeUrlData.getMediaType();
                    String iv = urlDataDecodeUrlData.getIv();
                    if (TextUtils.equals("none", urlDataDecodeUrlData.getToken()) && TextUtils.equals("none", iv)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    notifyEvent("bytecastsdk_indicator_play_protocol", new Event(this.context, this.appId, mediaType, z), new HashMap());
                }
                return handleProxyServe(interfaceC2176731A0u, jCurrentTimeMillis, urlDataDecodeUrlData);
            } catch (Exception e2) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("serve Exception: ");
                sb6.append(e2);
                printErrorInfo(StringBuilderCache.release(sb6));
                return super.serve(interfaceC2176731A0u);
            }
        }
        return handleLocalServe(interfaceC2176731A0u, jCurrentTimeMillis);
    }

    private void notifyEvent(String str, Event event) throws JSONException {
        notifyEvent(str, event, null);
    }

    private void handleSampleAesM3u8(String str, String str2) throws JSONException {
        if (isMeetDecodeRequirement(str2)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            downloadAndFfmpegDecode(str2, str, false, false, 0);
            sendDecodeEvent(new byte[0], jCurrentTimeMillis, System.currentTimeMillis());
        }
    }

    private void dealErrMsg(long j, String str) throws JSONException {
        printErrorInfo(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.monitor != null) {
            notifyEvent("bytecastsdk_indicator_return_data", new Event(this.context, this.appId, jCurrentTimeMillis - j, false));
            this.monitor.onException("receive url : ", new Exception(str));
        }
        CastProxyMonitor.getInstance().notifyError(24000002, "CastProxy does not support the current url");
    }

    private Response getResponse(String str, long j) throws JSONException, InterruptedException {
        printDebugInfo("getResponse");
        while (this.myInputStream == null) {
            try {
                Thread.sleep(50L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        Response response = new Response(Status.OK, str, this.myInputStream, -1L);
        response.h = true;
        response.l = this.serverListener;
        notifyEvent("bytecastsdk_indicator_return_data", new Event(this.context, this.appId, System.currentTimeMillis() - j, true));
        return response;
    }

    private Response handleUnencryptedVideoUrl(InterfaceC2176731A0u interfaceC2176731A0u, String str) throws IOException {
        if (this.httpProxyCacheServer != null) {
            C2176691A0q c2176691A0q = new C2176691A0q(interfaceC2176731A0u.LIZIZ(), this.config);
            c2176691A0q.LIZ = str;
            C2176681A0p c2176681A0p = this.httpProxyCacheServer;
            Socket socketLIZ = interfaceC2176731A0u.LIZ();
            c2176681A0p.getClass();
            try {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Request to cache proxy:");
                    sb.append(c2176691A0q);
                    c2176681A0p.LIZLLL(StringBuilderCache.release(sb));
                    c2176681A0p.LIZ(C440410H8q.LIZ(c2176691A0q.LIZ)).LIZIZ(c2176691A0q, socketLIZ);
                } catch (ProxyCacheException e) {
                    e = e;
                    c2176681A0p.LIZJ(new ProxyCacheException("Error processing request", e));
                    CastProxyMonitor castProxyMonitor = CastProxyMonitor.getInstance();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("CastProxy mp4 error: ");
                    sb2.append(e);
                    castProxyMonitor.notifyError(24000008, StringBuilderCache.release(sb2));
                } catch (SocketException unused) {
                    c2176681A0p.LIZLLL("Closing socket… Socket is closed by client.");
                } catch (IOException e2) {
                    e = e2;
                    c2176681A0p.LIZJ(new ProxyCacheException("Error processing request", e));
                    CastProxyMonitor castProxyMonitor2 = CastProxyMonitor.getInstance();
                    StringBuilder sb22 = StringBuilderCache.get();
                    sb22.append("CastProxy mp4 error: ");
                    sb22.append(e);
                    castProxyMonitor2.notifyError(24000008, StringBuilderCache.release(sb22));
                }
                c2176681A0p.LJ(socketLIZ);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Opened connections: ");
                sb3.append(c2176681A0p.LIZIZ());
                c2176681A0p.LIZLLL(StringBuilderCache.release(sb3));
                return new Response() { // from class: X.19yl
                    {
                        Status status = Status.OK;
                    }
                };
            } catch (Throwable th) {
                c2176681A0p.LJ(socketLIZ);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Opened connections: ");
                sb4.append(c2176681A0p.LIZIZ());
                c2176681A0p.LIZLLL(StringBuilderCache.release(sb4));
                throw th;
            }
        }
        return super.serve(interfaceC2176731A0u);
    }

    private Response handleLocalServe(InterfaceC2176731A0u interfaceC2176731A0u, long j) {
        Response partialResponse;
        printDebugInfo("handleLocalServe");
        try {
            try {
                String filePath = Utils.getFilePath(interfaceC2176731A0u.getUri());
                if (TextUtils.isEmpty(filePath)) {
                    printWarnInfo("filePath is empty");
                    dealErrMsg(j, "file path is empty.");
                    return super.serve(interfaceC2176731A0u);
                }
                String value = null;
                for (Map.Entry<String, String> entry : interfaceC2176731A0u.getHeaders().entrySet()) {
                    if ("range".equals(entry.getKey())) {
                        value = entry.getValue();
                    }
                }
                File canonicalFile = new File(filePath).getCanonicalFile();
                if (canonicalFile != null && canonicalFile.exists() && canonicalFile.getAbsolutePath().startsWith(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath())) {
                    File file = new File(filePath);
                    String mimeType = Utils.getMimeType(filePath);
                    if (value == null) {
                        partialResponse = new Response(Status.OK, mimeType, new FileInputStream(file), -1L);
                        partialResponse.e.put("Content-Length", String.valueOf(file.length()));
                    } else {
                        partialResponse = Utils.getPartialResponse(file, value, mimeType);
                    }
                    notifyEvent("bytecastsdk_indicator_return_data", new Event(this.context, this.appId, System.currentTimeMillis() - j, true));
                    return partialResponse;
                }
                printErrorInfo("file is null");
                notifyEvent("bytecastsdk_indicator_return_data", new Event(this.context, this.appId, System.currentTimeMillis() - j, false));
                return super.serve(interfaceC2176731A0u);
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HttpServer serve:");
                sb.append(e);
                printErrorInfo(StringBuilderCache.release(sb));
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.monitor != null) {
                    notifyEvent("bytecastsdk_indicator_return_data", new Event(this.context, this.appId, jCurrentTimeMillis - j, false));
                    this.monitor.onException("handle url : ", e);
                }
                CastProxyMonitor castProxyMonitor = CastProxyMonitor.getInstance();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CastProxy failed to return data");
                sb2.append(e);
                castProxyMonitor.notifyError(24000004, StringBuilderCache.release(sb2));
                printDebugInfo("before return in server");
                return super.serve(interfaceC2176731A0u);
            }
        } finally {
            printDebugInfo("before return in server");
        }
    }

    public HttpServer(Context context, int i, Config config) {
        super(i);
        this.domain = "castproxy.video.bytedance.com";
        this.enableDebug = true;
        this.lastEncodeData = "";
        this.context = context;
        this.config = config;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("CastProxyThread");
        this.castProxyHandlerThread = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "HttpServer_<init>_castProxyHandler");
        this.castProxyHandler = transmitHandler;
        initByConfig(config);
        this.httpProxyCacheServer = new C2176681A0p(config);
    }

    private void notifyEvent(String str, Event event, Map<String, String> map) throws JSONException {
        IMonitor iMonitor = this.monitor;
        if (iMonitor != null) {
            iMonitor.onEvent(str, event);
        }
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        map2.put("success", String.valueOf(event.success));
        map2.put("url_type", event.proxyUrlType);
        map2.put("encrypt_type", event.urlEncryptType);
        CastProxyMonitor.getInstance().notifyEvent(str, map2);
    }

    private void sendDecodeEvent(byte[] bArr, long j, long j2) throws JSONException {
        boolean z;
        if (this.monitor != null) {
            if (bArr == null) {
                z = false;
            } else {
                z = true;
            }
            notifyEvent("bytecastsdk_indicator_decode_data", new Event(this.context, this.appId, j2 - j, z));
            if (!z) {
                CastProxyMonitor.getInstance().notifyError(24000003, "CastProxy failed to decode");
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0117, code lost:
    
        if (r20 == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0123, code lost:
    
        if (r6 != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x012b, code lost:
    
        if (isMeetDecodeRequirement(r5) == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x012d, code lost:
    
        r10 = java.lang.System.currentTimeMillis();
        downloadAndFfmpegDecode(r5, r4, true, false, r29);
        sendDecodeEvent(new byte[0], r10, java.lang.System.currentTimeMillis());
        r1 = getResponse("video/x-flv", r34);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x014e, code lost:
    
        printDebugInfo("before return in server");
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0151, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0152, code lost:
    
        if (r20 == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0154, code lost:
    
        r10 = java.lang.System.currentTimeMillis();
        downloadAndFfmpegDecode(null, r4, true, true, r29);
        sendDecodeEvent(new byte[0], r10, java.lang.System.currentTimeMillis());
        r1 = getResponse("video/x-flv", r34);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0175, code lost:
    
        printDebugInfo("before return in server");
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0178, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0179, code lost:
    
        r1 = super.serve(r33);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x017f, code lost:
    
        printDebugInfo("before return in server");
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0182, code lost:
    
        return r1;
     */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x04d5: INVOKE (r0 I:com.byted.cast.proxy.impl.HttpServer), (r7 I:java.lang.String) VIRTUAL call: com.byted.cast.proxy.impl.HttpServer.printDebugInfo(java.lang.String):void A[MD:(java.lang.String):void (m)] (LINE:50922709), block:B:204:0x04d5 */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0286 A[Catch: all -> 0x0387, Exception -> 0x0389, MalformedURLException -> 0x038b, UnsupportedEncodingException -> 0x038e, TRY_LEAVE, TryCatch #19 {all -> 0x0387, blocks: (B:58:0x0125, B:61:0x012d, B:65:0x0154, B:68:0x0179, B:71:0x0183, B:73:0x0189, B:76:0x0198, B:78:0x01b6, B:80:0x01bc, B:82:0x01c2, B:116:0x0283, B:118:0x0286, B:119:0x0288, B:120:0x028c, B:121:0x0295, B:122:0x0299, B:123:0x02b1, B:125:0x02ba, B:126:0x0313, B:128:0x0319, B:138:0x0349, B:143:0x0361, B:140:0x034c, B:142:0x0355, B:83:0x01d7, B:85:0x01dd, B:86:0x01f2, B:88:0x01fc, B:89:0x021d, B:91:0x0223, B:103:0x024c, B:104:0x0256, B:106:0x0272, B:94:0x0230, B:97:0x023b, B:100:0x0243, B:54:0x0119), top: B:209:0x010f }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x034c A[Catch: Exception -> 0x037f, MalformedURLException -> 0x0381, UnsupportedEncodingException -> 0x0384, all -> 0x0387, TryCatch #19 {all -> 0x0387, blocks: (B:58:0x0125, B:61:0x012d, B:65:0x0154, B:68:0x0179, B:71:0x0183, B:73:0x0189, B:76:0x0198, B:78:0x01b6, B:80:0x01bc, B:82:0x01c2, B:116:0x0283, B:118:0x0286, B:119:0x0288, B:120:0x028c, B:121:0x0295, B:122:0x0299, B:123:0x02b1, B:125:0x02ba, B:126:0x0313, B:128:0x0319, B:138:0x0349, B:143:0x0361, B:140:0x034c, B:142:0x0355, B:83:0x01d7, B:85:0x01dd, B:86:0x01f2, B:88:0x01fc, B:89:0x021d, B:91:0x0223, B:103:0x024c, B:104:0x0256, B:106:0x0272, B:94:0x0230, B:97:0x023b, B:100:0x0243, B:54:0x0119), top: B:209:0x010f }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0355 A[Catch: Exception -> 0x037f, MalformedURLException -> 0x0381, UnsupportedEncodingException -> 0x0384, all -> 0x0387, TryCatch #19 {all -> 0x0387, blocks: (B:58:0x0125, B:61:0x012d, B:65:0x0154, B:68:0x0179, B:71:0x0183, B:73:0x0189, B:76:0x0198, B:78:0x01b6, B:80:0x01bc, B:82:0x01c2, B:116:0x0283, B:118:0x0286, B:119:0x0288, B:120:0x028c, B:121:0x0295, B:122:0x0299, B:123:0x02b1, B:125:0x02ba, B:126:0x0313, B:128:0x0319, B:138:0x0349, B:143:0x0361, B:140:0x034c, B:142:0x0355, B:83:0x01d7, B:85:0x01dd, B:86:0x01f2, B:88:0x01fc, B:89:0x021d, B:91:0x0223, B:103:0x024c, B:104:0x0256, B:106:0x0272, B:94:0x0230, B:97:0x023b, B:100:0x0243, B:54:0x0119), top: B:209:0x010f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.nanohttpd.protocols.http.response.Response handleProxyServe(X.InterfaceC2176731A0u r33, long r34, com.byted.cast.proxy.impl.UrlData r36) {
        /*
            Method dump skipped, instructions count: 1241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.proxy.impl.HttpServer.handleProxyServe(X.1A0u, long, com.byted.cast.proxy.impl.UrlData):org.nanohttpd.protocols.http.response.Response");
    }

    private void downloadAndFfmpegDecode(final String str, final String str2, final boolean z, final boolean z2, final int i) {
        printDebugInfo("downloadAndFfmpegDecode.");
        clear();
        QmiHandler.removeCallbacksAndMessages2(this.castProxyHandler, null);
        this.castProxyHandler.post(new Runnable() { // from class: X.1A0y
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$downloadAndFfmpegDecode$0(i, str, str2, z, z2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$downloadAndFfmpegDecode$0(int i, String str, String str2, boolean z, boolean z2) {
        boolean z3;
        printDebugInfo("start write");
        Utils.getInstance().clear();
        this.myInputStream = new MyInputStream();
        if (i > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        try {
            DecodeUtil.setNeedRemoveSps(z3);
            DecodeUtil.ffmpegDecode(str, str2, this.enableDebug, z, z2, i, Utils.isAVFrameOpt, Utils.isOpenInputOpt);
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("downloadAndFfmpegDecode ffmpegDecode error: ");
            sb.append(th);
            printWarnInfo(StringBuilderCache.release(sb));
        }
        Utils.getInstance().isWriteOver = true;
        printDebugInfo("write over");
    }
}
