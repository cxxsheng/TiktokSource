package com.byted.cast.proxy.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.byted.cast.proxy.CastProxyMediaType;
import com.byted.cast.proxy.CastProxyMonitor;
import com.byted.cast.proxy.CastProxyOutputResolution;
import com.byted.cast.proxy.CastProxyType;
import com.byted.cast.proxy.Config;
import com.byted.cast.proxy.Event;
import com.byted.cast.proxy.ILogger;
import com.byted.cast.proxy.IMonitor;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest.IMPicInlineSdkPayload;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.NetworkInterface;
import java.net.ServerSocket;
import java.net.SocketException;
import java.net.URL;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Enumeration;
import java.util.HashMap;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import org.json.JSONException;

/* loaded from: classes41.dex */
public class CastProxyImpl {
    public String appId;
    public Context context;
    public boolean enableDebug;
    public HttpServer httpServer;
    public ILogger logger = new ILogger() { // from class: com.byted.cast.proxy.impl.CastProxyImpl.1
        @Override // com.byted.cast.proxy.ILogger
        public void onDebug(String str, String str2) {
        }

        @Override // com.byted.cast.proxy.ILogger
        public void onError(String str, String str2) {
        }

        @Override // com.byted.cast.proxy.ILogger
        public void onError(String str, String str2, Throwable th) {
        }

        @Override // com.byted.cast.proxy.ILogger
        public void onInfo(String str, String str2) {
        }

        @Override // com.byted.cast.proxy.ILogger
        public void onVerbose(String str, String str2) {
        }

        @Override // com.byted.cast.proxy.ILogger
        public void onWarn(String str, String str2) {
        }
    };
    public IMonitor monitor;
    public int port;
    public CastProxyType type;

    public static String com_byted_cast_proxy_impl_CastProxyImpl_543726659_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(543726659);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public static Enumeration com_byted_cast_proxy_impl_CastProxyImpl_543726659_java_net_NetworkInterface_getInetAddresses(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(543726659);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    public static Enumeration com_byted_cast_proxy_impl_CastProxyImpl_543726659_java_net_NetworkInterface_getNetworkInterfaces() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(543726659);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    public String getVersion() {
        return "1.0.0";
    }

    private int getHttpServerPort() throws Throwable {
        int iCheckDefaultPort = checkDefaultPort();
        if (-1 == iCheckDefaultPort) {
            return findAvaiablePort();
        }
        return iCheckDefaultPort;
    }

    private int getPortValue() {
        return KevaSpAopHook.getSharedPreferences(this.context, "ByteCastLMS", 0).getInt("port", 0);
    }

    public static String getIpAddressString() {
        try {
            Enumeration enumerationCom_byted_cast_proxy_impl_CastProxyImpl_543726659_java_net_NetworkInterface_getNetworkInterfaces = com_byted_cast_proxy_impl_CastProxyImpl_543726659_java_net_NetworkInterface_getNetworkInterfaces();
            while (enumerationCom_byted_cast_proxy_impl_CastProxyImpl_543726659_java_net_NetworkInterface_getNetworkInterfaces.hasMoreElements()) {
                Enumeration enumerationCom_byted_cast_proxy_impl_CastProxyImpl_543726659_java_net_NetworkInterface_getInetAddresses = com_byted_cast_proxy_impl_CastProxyImpl_543726659_java_net_NetworkInterface_getInetAddresses((NetworkInterface) enumerationCom_byted_cast_proxy_impl_CastProxyImpl_543726659_java_net_NetworkInterface_getNetworkInterfaces.nextElement());
                while (enumerationCom_byted_cast_proxy_impl_CastProxyImpl_543726659_java_net_NetworkInterface_getInetAddresses.hasMoreElements()) {
                    InetAddress inetAddress = (InetAddress) enumerationCom_byted_cast_proxy_impl_CastProxyImpl_543726659_java_net_NetworkInterface_getInetAddresses.nextElement();
                    if ((inetAddress instanceof Inet4Address) && !inetAddress.isLoopbackAddress()) {
                        return com_byted_cast_proxy_impl_CastProxyImpl_543726659_java_net_InetAddress_getHostAddress(inetAddress);
                    }
                }
            }
            return "0.0.0.0";
        } catch (SocketException e) {
            e.printStackTrace();
            return "0.0.0.0";
        }
    }

    public boolean stop() throws JSONException {
        if (this.httpServer == null) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zStop = this.httpServer.stop();
        notifyEvent("bytecastsdk_indicator_castproxy_stop", new Event(this.context, this.appId, System.currentTimeMillis() - jCurrentTimeMillis, zStop));
        if (!zStop) {
            CastProxyMonitor.getInstance().notifyError(24000001, "CastProxy failed to stop");
        }
        return zStop;
    }

    private int checkDefaultPort() throws Throwable {
        ServerSocket serverSocket;
        ServerSocket serverSocket2 = null;
        try {
            try {
                serverSocket = new ServerSocket(getPortValue());
            } catch (Throwable th) {
                th = th;
                serverSocket = serverSocket2;
                if (serverSocket != null) {
                }
                throw th;
            }
        } catch (IOException unused) {
        }
        try {
            int localPort = serverSocket.getLocalPort();
            try {
                serverSocket.close();
                return localPort;
            } catch (IOException e) {
                e.printStackTrace();
                if (this.monitor != null) {
                    this.monitor.onException("socket close fail. ", e);
                }
                return localPort;
            }
        } catch (IOException unused2) {
            serverSocket2 = serverSocket;
            printDebugInfo("Couldn't assign port to your service.");
            if (serverSocket2 != null) {
                try {
                    serverSocket2.close();
                    return -1;
                } catch (IOException e2) {
                    e2.printStackTrace();
                    if (this.monitor != null) {
                        this.monitor.onException("socket close fail. ", e2);
                        return -1;
                    }
                    return -1;
                }
            }
            return -1;
        } catch (Throwable th2) {
            th = th2;
            try {
                serverSocket.close();
                throw th;
            } catch (IOException e3) {
                e3.printStackTrace();
                if (this.monitor != null) {
                    this.monitor.onException("socket close fail. ", e3);
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0048: IF  (r4 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:48:? (LINE:327752), block:B:28:0x0048 */
    private int findAvaiablePort() throws IOException {
        ServerSocket serverSocket;
        ServerSocket serverSocket2;
        try {
            try {
                serverSocket = new ServerSocket(0);
                try {
                    int localPort = serverSocket.getLocalPort();
                    try {
                        serverSocket.close();
                        return localPort;
                    } catch (IOException e) {
                        e.printStackTrace();
                        if (this.monitor != null) {
                            this.monitor.onException("socket close fail. ", e);
                        }
                        return localPort;
                    }
                } catch (IOException e2) {
                    e = e2;
                    printDebugInfo("Couldn't assign port to your service.");
                    IMonitor iMonitor = this.monitor;
                    if (iMonitor != null) {
                        iMonitor.onException("Couldn't assign port to your service. ", e);
                    }
                    if (serverSocket != null) {
                        try {
                            serverSocket.close();
                            return -1;
                        } catch (IOException e3) {
                            e3.printStackTrace();
                            if (this.monitor != null) {
                                this.monitor.onException("socket close fail. ", e3);
                                return -1;
                            }
                            return -1;
                        }
                    }
                    return -1;
                }
            } catch (Throwable th) {
                if (serverSocket2 != null) {
                    try {
                        serverSocket2.close();
                        throw th;
                    } catch (IOException e4) {
                        e4.printStackTrace();
                        if (this.monitor != null) {
                            this.monitor.onException("socket close fail. ", e4);
                            throw th;
                        }
                        throw th;
                    }
                }
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            serverSocket = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void printDebugInfo(String str) {
        ILogger iLogger;
        if (this.enableDebug && (iLogger = this.logger) != null) {
            iLogger.onDebug("CastProxy", str);
        }
    }

    private void printErrorInfo(String str) {
        ILogger iLogger = this.logger;
        if (iLogger != null) {
            iLogger.onError("CastProxy", str);
        }
    }

    private void printWarnInfo(String str) {
        ILogger iLogger = this.logger;
        if (iLogger != null) {
            iLogger.onWarn("CastProxy", str);
        }
    }

    private void setPortValue(int i) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(this.context, "ByteCastLMS", 0).edit();
        editorEdit.putInt("port", i);
        editorEdit.apply();
    }

    private CastProxyMediaType getMediaTypeByPath(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMediaTypeByPath path is ");
        sb.append(str);
        printDebugInfo(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.endsWith("m3u8")) {
            return CastProxyMediaType.M3U8;
        }
        if (str.endsWith("flv")) {
            return CastProxyMediaType.FLV;
        }
        if (!str.endsWith("mp4")) {
            return null;
        }
        return CastProxyMediaType.MP4;
    }

    public String getFileExtensionFromUrl(String str) {
        String strSubstring = "";
        try {
            String path = new URL(str).getPath();
            String strSubstring2 = path.substring(path.lastIndexOf(47) + 1);
            if (!strSubstring2.contains(".")) {
                return "";
            }
            strSubstring = strSubstring2.substring(strSubstring2.lastIndexOf(".") + 1);
            return strSubstring;
        } catch (Exception e) {
            e.printStackTrace();
            return strSubstring;
        }
    }

    private String encodeUrl(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
        SecretKey secretKeyGenerateAes128Key = EncryptUtils.generateAes128Key();
        byte[] bArrEncrypt = EncryptUtils.encrypt(str, secretKeyGenerateAes128Key.getEncoded());
        byte[] bArrHmac = EncryptUtils.hmac(str);
        byte[] bytes = "bytedance".getBytes("UTF-8");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefixKey length is ");
        sb.append(bytes.length);
        sb.append(", hashData length is ");
        sb.append(bArrHmac.length);
        printDebugInfo(StringBuilderCache.release(sb));
        byte[] bArr = new byte[32];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        System.arraycopy(bArrHmac, 2, bArr, bytes.length, 32 - bytes.length);
        byte[] bArrEncrypt2 = EncryptUtils.encrypt(secretKeyGenerateAes128Key.getEncoded(), bArr);
        byte[] bArr2 = new byte[bArrEncrypt2.length + bArrEncrypt.length + bArrHmac.length];
        System.arraycopy(bArrEncrypt2, 0, bArr2, 0, bArrEncrypt2.length);
        System.arraycopy(bArrEncrypt, 0, bArr2, bArrEncrypt2.length, bArrEncrypt.length);
        System.arraycopy(bArrHmac, 0, bArr2, bArrEncrypt2.length + bArrEncrypt.length, bArrHmac.length);
        return EncryptUtils.urlEncoded(Base64.encodeToString(bArr2, 8));
    }

    private void notifyEvent(String str, Event event) throws JSONException {
        IMonitor iMonitor = this.monitor;
        if (iMonitor != null) {
            iMonitor.onEvent(str, event);
        }
        HashMap map = new HashMap();
        map.put("success", String.valueOf(event.success));
        map.put("url_type", event.proxyUrlType);
        map.put("encrypt_type", event.urlEncryptType);
        CastProxyMonitor.getInstance().notifyEvent(str, map);
    }

    public String getLocalUrl(String str, String str2) throws JSONException {
        boolean zHasPermissions;
        printDebugInfo("getLocalUrl");
        if (TextUtils.isEmpty(str2)) {
            printWarnInfo("remote ip is null");
            String defaultLocalIpAddr = Utils.getDefaultLocalIpAddr();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("http://");
            sb.append(defaultLocalIpAddr);
            sb.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
            sb.append(this.port);
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("local url:");
            sb2.append(strRelease);
            printDebugInfo(StringBuilderCache.release(sb2));
            return strRelease;
        }
        String connectionIP = Utils.getConnectionIP(str2);
        if (TextUtils.isEmpty(connectionIP)) {
            printWarnInfo("failed to get local ip");
            CastProxyMonitor.getInstance().notifyError(24000006, "CastProxy failed to get local ip");
            return "";
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            zHasPermissions = Utils.hasPermissions(this.context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
        } else if (i >= 33) {
            zHasPermissions = Utils.hasPermissions(this.context, "android.permission.READ_MEDIA_VIDEO");
        } else {
            zHasPermissions = Utils.hasPermissions(this.context, "android.permission.READ_EXTERNAL_STORAGE");
        }
        if (!zHasPermissions) {
            printWarnInfo("not have read permission");
            CastProxyMonitor.getInstance().notifyError(24000007, "CastProxy do not have read permission");
            return "";
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("http://");
        sb3.append(connectionIP);
        sb3.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
        sb3.append(this.port);
        sb3.append(str);
        String strRelease2 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("local url:");
        sb4.append(strRelease2);
        printDebugInfo(StringBuilderCache.release(sb4));
        return strRelease2;
    }

    public boolean start(Context context, Config config) throws JSONException {
        boolean z = false;
        if (context != null && config != null) {
            CastProxyMonitor.getInstance().init(context, config);
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.context = context;
            Utils.network = config.getNetwork();
            this.port = getHttpServerPort();
            this.httpServer = new HttpServer(context, this.port, config);
            String proxy = config.getProxy();
            if (!TextUtils.isEmpty(proxy)) {
                this.httpServer.setProxy(proxy);
            }
            this.appId = config.getAppId();
            this.type = config.getCastProxyType();
            this.enableDebug = config.isEnableDebug();
            this.logger = config.getLogger();
            this.monitor = config.getMonitor();
            if (config.getDiscardFrameDelay() > 0) {
                Utils.discardFrameDelay = config.getDiscardFrameDelay();
            }
            if (config.isAVFrameOpt()) {
                Utils.isAVFrameOpt = config.isAVFrameOpt();
            }
            if (config.isOpenInputOpt()) {
                Utils.isOpenInputOpt = config.isOpenInputOpt();
            }
            if (config.getSwitchSocketOptimization()) {
                Utils.switchSocketOptimization = config.getSwitchSocketOptimization();
                if (config.getSocketTimeout() > 0) {
                    Utils.socketTimeout = config.getSocketTimeout();
                }
                if (config.getSocketBufferLength() > 0) {
                    Utils.socketBufferLength = config.getSocketBufferLength();
                }
                if (config.getQueueLength() > 0) {
                    Utils.queueLength = config.getQueueLength();
                } else {
                    Utils.queueLength = IMPicInlineSdkPayload.DEFAULT;
                }
            }
            ILogger iLogger = this.logger;
            if (iLogger != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("discardFrameDelay: ");
                sb.append(config.getDiscardFrameDelay());
                iLogger.onInfo("CastProxy", StringBuilderCache.release(sb));
            }
            try {
                this.httpServer.start();
                setPortValue(this.port);
                z = true;
            } catch (IOException e) {
                e.printStackTrace();
            }
            notifyEvent("bytecastsdk_indicator_castproxy_start", new Event(context, this.appId, System.currentTimeMillis() - jCurrentTimeMillis, z));
            if (!z) {
                CastProxyMonitor.getInstance().notifyError(24000000, "CastProxy failed to start");
            }
            printDebugInfo("http://" + Utils.getConnectionIP(getIpAddressString()) + com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR + this.port);
            return z;
        }
        printErrorInfo("context and config cannot be null");
        return false;
    }

    public String proxyUrl(String str, String str2, String str3, String str4) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) || (!TextUtils.isEmpty(str3) && TextUtils.isEmpty(str4))) {
            printDebugInfo("key and iv need both exist");
            notifyEvent("bytecastsdk_indicator_castproxy_proxy_url", new Event(this.context, this.appId, System.currentTimeMillis() - jCurrentTimeMillis, false));
            return null;
        }
        if (str3.getBytes().length < 16) {
            printDebugInfo("key's length should >= 16");
            notifyEvent("bytecastsdk_indicator_castproxy_proxy_url", new Event(this.context, this.appId, System.currentTimeMillis() - jCurrentTimeMillis, false));
            return null;
        }
        return proxyUrl(str, str2, str3, str4, null, null);
    }

    public String proxyUrl(String str, String str2, String str3, CastProxyMediaType castProxyMediaType, CastProxyOutputResolution castProxyOutputResolution) {
        return proxyUrl(str, str2, str3, null, castProxyMediaType, castProxyOutputResolution);
    }

    private String proxyUrl(String str, String str2, String str3, String str4, CastProxyMediaType castProxyMediaType, CastProxyOutputResolution castProxyOutputResolution) throws JSONException {
        CastProxyMediaType mediaTypeByPath;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String extension = null;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                String path = new URL(str2).getPath();
                String connectionIP = Utils.getConnectionIP(str);
                if (castProxyMediaType != null) {
                    mediaTypeByPath = castProxyMediaType;
                } else {
                    mediaTypeByPath = getMediaTypeByPath(path);
                }
                if (mediaTypeByPath == null) {
                    printWarnInfo("castProxyMediaType is null");
                    notifyEvent("bytecastsdk_indicator_castproxy_proxy_url", new Event(this.context, this.appId, System.currentTimeMillis() - jCurrentTimeMillis, false));
                    return null;
                }
                String strBuildProxyUrl = buildProxyUrl(str2, this.httpServer.getProxy(), connectionIP, this.port, str3, str4, castProxyMediaType, castProxyOutputResolution);
                if (TextUtils.isEmpty(strBuildProxyUrl)) {
                    printWarnInfo("proxyUrl is empty");
                    notifyEvent("bytecastsdk_indicator_castproxy_proxy_url", new Event(this.context, this.appId, System.currentTimeMillis() - jCurrentTimeMillis, false));
                    return null;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (this.monitor != null) {
                    if (castProxyMediaType != null) {
                        extension = castProxyMediaType.getExtension();
                    }
                    notifyEvent("bytecastsdk_indicator_castproxy_proxy_url", new Event(this.context, this.appId, jCurrentTimeMillis2 - jCurrentTimeMillis, extension, !TextUtils.isEmpty(str3), true));
                }
                return strBuildProxyUrl;
            } catch (MalformedURLException e) {
                e.printStackTrace();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MalformedURLException: ");
                sb.append(e);
                printDebugInfo(StringBuilderCache.release(sb));
                notifyEvent("bytecastsdk_indicator_castproxy_proxy_url", new Event(this.context, this.appId, System.currentTimeMillis() - jCurrentTimeMillis, false));
                return null;
            }
        }
        printDebugInfo("ip or url cannot be null");
        notifyEvent("bytecastsdk_indicator_castproxy_proxy_url", new Event(this.context, this.appId, System.currentTimeMillis() - jCurrentTimeMillis, false));
        return null;
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00dd: INVOKE (r6 I:com.byted.cast.proxy.impl.CastProxyImpl), (r0 I:java.lang.String) DIRECT call: com.byted.cast.proxy.impl.CastProxyImpl.printErrorInfo(java.lang.String):void A[MD:(java.lang.String):void (m)] (LINE:134611165), block:B:25:0x00cd */
    private String buildProxyUrl(String str, String str2, String str3, int i, String str4, String str5, CastProxyMediaType castProxyMediaType, CastProxyOutputResolution castProxyOutputResolution) {
        String resolution;
        CastProxyImpl castProxyImplPrintErrorInfo;
        String str6 = str5;
        String str7 = str4;
        if (str.contains("castproxy_resource")) {
            return str;
        }
        String extension = "none";
        if (TextUtils.isEmpty(str7)) {
            str7 = "none";
        }
        if (TextUtils.isEmpty(str6)) {
            str6 = "none";
        }
        if (castProxyMediaType != null) {
            extension = castProxyMediaType.getExtension();
        }
        if (castProxyOutputResolution == null) {
            resolution = null;
        } else {
            resolution = castProxyOutputResolution.getResolution();
        }
        try {
            String jsonIgnoreException = GsonUtils.toJsonIgnoreException(new UrlData(str, str7, str6, extension, resolution));
            String strEncodeUrl = encodeUrl(jsonIgnoreException);
            String fileExtensionFromUrl = getFileExtensionFromUrl(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("originData is ");
            sb.append(jsonIgnoreException);
            sb.append(", encodeUrl is ");
            sb.append(strEncodeUrl);
            sb.append(", extension is ");
            sb.append(fileExtensionFromUrl);
            printDebugInfo(StringBuilderCache.release(sb));
            if (TextUtils.isEmpty(fileExtensionFromUrl)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("http://");
                sb2.append(str3);
                sb2.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
                sb2.append(i);
                sb2.append("/");
                sb2.append(str2);
                sb2.append("/resource/");
                sb2.append(strEncodeUrl);
                sb2.append("/");
                sb2.append("castproxy_resource");
                return StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("http://");
            sb3.append(str3);
            sb3.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
            sb3.append(i);
            sb3.append("/");
            sb3.append(str2);
            sb3.append("/resource/");
            sb3.append(strEncodeUrl);
            sb3.append("/");
            sb3.append("castproxy_resource");
            sb3.append(".");
            sb3.append(fileExtensionFromUrl);
            return StringBuilderCache.release(sb3);
        } catch (Exception e) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("encode url exception: ");
            sb4.append(e);
            castProxyImplPrintErrorInfo.printErrorInfo(StringBuilderCache.release(sb4));
            return null;
        }
    }
}
