package com.byted.cast.proxy.impl;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import com.byted.cast.proxy.CastProxyMonitor;
import com.byted.cast.proxy.INetwork;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONException;
import org.nanohttpd.protocols.http.response.Response;
import org.nanohttpd.protocols.http.response.Status;

/* loaded from: classes41.dex */
public class Utils {
    public static volatile int discardFrameDelay = 0;
    public static volatile Utils instance = null;
    public static volatile boolean isAVFrameOpt = false;
    public static volatile boolean isOpenInputOpt = false;
    public static volatile INetwork network = null;
    public static volatile String outputResolution = null;
    public static int queueLength = 4096;
    public static volatile String requestId = null;
    public static int socketBufferLength = 6144;
    public static int socketTimeout = 30000;
    public static volatile boolean switchSocketOptimization;
    public volatile boolean isWriteOver;
    public volatile long startDiscardTime;
    public final Handler statisticsHandler;
    public volatile LinkedBlockingQueue<byte[]> QUEUE = new LinkedBlockingQueue<>();
    public int consumeCount = 0;
    public int consumeSleepCount = 0;
    public int produceCount = 0;
    public int produceSleepCount = 0;
    public boolean needRecord = true;
    public volatile boolean isDiscasdingFrame = false;
    public final Runnable recordRunnable = new Runnable() { // from class: com.byted.cast.proxy.impl.Utils.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            HashMap map = new HashMap();
            map.put("consume_count", String.valueOf(Utils.this.consumeCount));
            map.put("consume_sleep_count", String.valueOf(Utils.this.consumeSleepCount));
            map.put("produce_count", String.valueOf(Utils.this.produceCount));
            map.put("produce_sleep_count", String.valueOf(Utils.this.produceSleepCount));
            Utils.this.notifyEvent("bytecastsdk_indicator_ffmpeg_data", map);
            Utils utils = Utils.this;
            utils.produceSleepCount = 0;
            utils.produceCount = 0;
            utils.consumeSleepCount = 0;
            utils.consumeCount = 0;
            utils.needRecord = true;
        }
    };
    public final Runnable discardFrameRunnable = new Runnable() { // from class: com.byted.cast.proxy.impl.Utils.2
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!Utils.this.isDiscasdingFrame) {
                    Utils.this.isDiscasdingFrame = true;
                    Utils.this.startDiscardTime = System.currentTimeMillis();
                    CastProxyMonitor.getInstance().notifyEvent("bytecastsdk_indicator_castproxy_start_discard_pkt", new HashMap());
                    DecodeUtil.startDiscardFrame();
                }
            } catch (Exception unused) {
            }
        }
    };

    /* renamed from: com_byted_cast_proxy_impl_Utils_-2092437519_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m236x22f1ec61(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-2092437519);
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

    /* renamed from: com_byted_cast_proxy_impl_Utils_-2092437519_java_net_NetworkInterface_getInetAddresses, reason: not valid java name */
    public static Enumeration m237x7c5c7c40(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-2092437519);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    /* renamed from: com_byted_cast_proxy_impl_Utils_-2092437519_java_net_NetworkInterface_getNetworkInterfaces, reason: not valid java name */
    public static Enumeration m238x5d00b4fa() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-2092437519);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    /* renamed from: com_byted_cast_proxy_impl_Utils_-924455499_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m239x335943e0(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-924455499);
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

    /* renamed from: com_byted_cast_proxy_impl_Utils_-924455499_java_net_NetworkInterface_getInetAddresses, reason: not valid java name */
    public static Enumeration m240x890a87e1(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-924455499);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    /* renamed from: com_byted_cast_proxy_impl_Utils_-924455499_java_net_NetworkInterface_getNetworkInterfaces, reason: not valid java name */
    public static Enumeration m241x68e081b() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-924455499);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    public static String getMimeType(String str) {
        return "";
    }

    public static Utils getInstance() {
        if (instance == null) {
            synchronized (Utils.class) {
                if (instance == null) {
                    instance = new Utils();
                }
            }
        }
        return instance;
    }

    public void clear() {
        this.isWriteOver = false;
        this.QUEUE.clear();
        this.needRecord = true;
        QmiHandler.removeCallbacks2(this.statisticsHandler, this.recordRunnable);
        QmiHandler.removeCallbacks2(this.statisticsHandler, this.discardFrameRunnable);
        this.produceSleepCount = 0;
        this.produceCount = 0;
        this.consumeSleepCount = 0;
        this.consumeCount = 0;
        System.gc();
    }

    public Utils() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("Statistics");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "Utils_<init>_statisticsHandler");
        this.statisticsHandler = transmitHandler;
    }

    public static List<String> getLocalIpAddr() {
        Enumeration<NetworkInterface> enumerationM238x5d00b4fa;
        ArrayList arrayList = new ArrayList();
        try {
            INetwork iNetwork = network;
            if (iNetwork != null) {
                enumerationM238x5d00b4fa = iNetwork.getNetworkInterfaces();
            } else {
                enumerationM238x5d00b4fa = m238x5d00b4fa();
            }
            while (enumerationM238x5d00b4fa.hasMoreElements()) {
                Enumeration enumerationM237x7c5c7c40 = m237x7c5c7c40(enumerationM238x5d00b4fa.nextElement());
                while (enumerationM237x7c5c7c40.hasMoreElements()) {
                    InetAddress inetAddress = (InetAddress) enumerationM237x7c5c7c40.nextElement();
                    if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet4Address)) {
                        String strM236x22f1ec61 = m236x22f1ec61(inetAddress);
                        strM236x22f1ec61.toString();
                        arrayList.add(strM236x22f1ec61);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public byte[] consume() {
        if (this.needRecord) {
            this.needRecord = false;
            QmiHandler.removeCallbacks2(this.statisticsHandler, this.recordRunnable);
            this.statisticsHandler.postDelayed(this.recordRunnable, 30000L);
        }
        if (discardFrameDelay > 0) {
            QmiHandler.removeCallbacks2(this.statisticsHandler, this.discardFrameRunnable);
            stopDiscardFrame();
            this.statisticsHandler.postDelayed(this.discardFrameRunnable, discardFrameDelay * 1000);
        }
        this.consumeCount++;
        while (this.QUEUE.size() <= 0 && !this.isWriteOver) {
            try {
                this.consumeSleepCount++;
                Thread.sleep(200L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        return this.QUEUE.poll();
    }

    public void stopDiscardFrame() {
        try {
            if (this.isDiscasdingFrame) {
                int[] discardEvent = DecodeUtil.getDiscardEvent();
                HashMap map = new HashMap();
                map.put("discarded_video_packet_count", String.valueOf(discardEvent[0]));
                map.put("discarded_video_packet_size", String.valueOf(discardEvent[1]));
                map.put("discarded_audio_packet_count", String.valueOf(discardEvent[2]));
                map.put("discarded_audio_packet_size", String.valueOf(discardEvent[3]));
                map.put("discard_duration", String.valueOf(System.currentTimeMillis() - this.startDiscardTime));
                CastProxyMonitor.getInstance().notifyEvent("bytecastsdk_indicator_castproxy_stop_discard_pkt", map);
                DecodeUtil.stopDiscardFrame();
                this.isDiscasdingFrame = false;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getDefaultLocalIpAddr() {
        /*
            java.lang.String r5 = "eth"
            java.lang.String r4 = "ap"
            java.lang.String r3 = "wlan"
            java.lang.String r11 = ""
            com.byted.cast.proxy.INetwork r0 = com.byted.cast.proxy.impl.Utils.network     // Catch: java.lang.Exception -> La0
            if (r0 == 0) goto L11
            java.util.Enumeration r10 = r0.getNetworkInterfaces()     // Catch: java.lang.Exception -> La0
            goto L15
        L11:
            java.util.Enumeration r10 = m241x68e081b()     // Catch: java.lang.Exception -> La0
        L15:
            r9 = r11
            r8 = 1
            r7 = r11
        L18:
            if (r10 == 0) goto La6
            boolean r0 = r10.hasMoreElements()     // Catch: java.lang.Exception -> L9e
            if (r0 == 0) goto La6
            java.lang.Object r2 = r10.nextElement()     // Catch: java.lang.Exception -> L9e
            java.net.NetworkInterface r2 = (java.net.NetworkInterface) r2     // Catch: java.lang.Exception -> L9e
            java.util.Enumeration r6 = m240x890a87e1(r2)     // Catch: java.lang.Exception -> L9e
        L2a:
            boolean r0 = r6.hasMoreElements()     // Catch: java.lang.Exception -> L9e
            if (r0 == 0) goto L18
            java.lang.Object r1 = r6.nextElement()     // Catch: java.lang.Exception -> L9e
            java.net.InetAddress r1 = (java.net.InetAddress) r1     // Catch: java.lang.Exception -> L9e
            boolean r0 = r1.isLoopbackAddress()     // Catch: java.lang.Exception -> L9e
            if (r0 != 0) goto L2a
            boolean r0 = r1 instanceof java.net.Inet4Address     // Catch: java.lang.Exception -> L9e
            if (r0 == 0) goto L2a
            if (r8 == 0) goto L47
            java.lang.String r11 = m239x335943e0(r1)     // Catch: java.lang.Exception -> L9e
            r8 = 0
        L47:
            java.lang.String r0 = r2.getName()     // Catch: java.lang.Exception -> L9e
            boolean r0 = r0.contains(r3)     // Catch: java.lang.Exception -> L9e
            if (r0 != 0) goto L99
            java.lang.String r0 = r2.getDisplayName()     // Catch: java.lang.Exception -> L9e
            boolean r0 = r0.contains(r3)     // Catch: java.lang.Exception -> L9e
            if (r0 != 0) goto L99
            java.lang.String r0 = r2.getName()     // Catch: java.lang.Exception -> L9e
            boolean r0 = r0.contains(r4)     // Catch: java.lang.Exception -> L9e
            if (r0 != 0) goto L6f
            java.lang.String r0 = r2.getDisplayName()     // Catch: java.lang.Exception -> L9e
            boolean r0 = r0.contains(r4)     // Catch: java.lang.Exception -> L9e
            if (r0 == 0) goto L7a
        L6f:
            boolean r0 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Exception -> L9e
            if (r0 == 0) goto L7a
            java.lang.String r7 = m239x335943e0(r1)     // Catch: java.lang.Exception -> L9e
            goto L2a
        L7a:
            java.lang.String r0 = r2.getName()     // Catch: java.lang.Exception -> L9e
            boolean r0 = r0.contains(r5)     // Catch: java.lang.Exception -> L9e
            if (r0 != 0) goto L8e
            java.lang.String r0 = r2.getDisplayName()     // Catch: java.lang.Exception -> L9e
            boolean r0 = r0.contains(r5)     // Catch: java.lang.Exception -> L9e
            if (r0 == 0) goto L2a
        L8e:
            boolean r0 = android.text.TextUtils.isEmpty(r9)     // Catch: java.lang.Exception -> L9e
            if (r0 == 0) goto L2a
            java.lang.String r9 = m239x335943e0(r1)     // Catch: java.lang.Exception -> L9e
            goto L2a
        L99:
            java.lang.String r0 = m239x335943e0(r1)     // Catch: java.lang.Exception -> L9e
            return r0
        L9e:
            r0 = move-exception
            goto La3
        La0:
            r0 = move-exception
            r7 = r11
            r9 = r11
        La3:
            r0.printStackTrace()
        La6:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto Lad
            return r7
        Lad:
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            if (r0 != 0) goto Lb4
            return r9
        Lb4:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.proxy.impl.Utils.getDefaultLocalIpAddr():java.lang.String");
    }

    public static String getFilePath(String str) {
        return Uri.parse(str).getPath();
    }

    public void notifyJniEvent(String str) throws JSONException {
        notifyEvent(str, new HashMap());
    }

    public static int conversionIpToInt(String str) {
        if (str == null) {
            return 0;
        }
        int i = 0;
        for (String str2 : str.split("\\.")) {
            i = (i << 8) ^ Integer.parseInt(str2);
        }
        return i;
    }

    public static String getConnectionIP(String str) {
        List<String> localIpAddr = getLocalIpAddr();
        String str2 = null;
        if (localIpAddr != null && localIpAddr.size() != 0) {
            int iConversionIpToInt = conversionIpToInt(str);
            int i = UserPublishActiveness.INVALID_VALUE;
            for (String str3 : localIpAddr) {
                int iAbs = Math.abs(conversionIpToInt(str3) ^ iConversionIpToInt);
                if (iAbs < i) {
                    str2 = str3;
                    i = iAbs;
                }
            }
        }
        return str2;
    }

    public void produce(byte[] bArr) throws InterruptedException {
        this.produceCount++;
        while (this.QUEUE.size() >= queueLength) {
            try {
                this.produceSleepCount++;
                Thread.sleep(200L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        try {
            this.QUEUE.offer(bArr);
        } catch (Exception unused) {
        }
    }

    private void notifyError(int i, String str) throws JSONException {
        CastProxyMonitor.getInstance().notifyError(i, str);
    }

    public void notifyEvent(String str, Map<String, String> map) throws JSONException {
        CastProxyMonitor.getInstance().notifyEvent(str, map);
    }

    public static boolean hasPermissions(Context context, String str) {
        if (context.getPackageManager().checkPermission(str, context.getPackageName()) == 0) {
            return true;
        }
        return false;
    }

    public void notifyJniError(int i, String str) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jni error: ");
        sb.append(str);
        CastProxyMonitor.getInstance().notifyError(i + 24100000, StringBuilderCache.release(sb));
    }

    public static Response getPartialResponse(File file, String str, String str2) throws IOException, NumberFormatException {
        long j;
        long j2;
        String strSubstring = str.trim().substring(6);
        long length = file.length();
        if (strSubstring.startsWith(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
            j2 = length - 1;
            j = j2 - Long.parseLong(strSubstring.substring(1));
        } else {
            String[] strArrSplit = strSubstring.split(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            j = Long.parseLong(strArrSplit[0]);
            if (strArrSplit.length > 1) {
                j2 = Long.parseLong(strArrSplit[1]);
            } else {
                j2 = length - 1;
            }
        }
        long j3 = length - 1;
        if (j2 > j3) {
            j2 = j3;
        }
        if (j <= j2) {
            long j4 = (j2 - j) + 1;
            FileInputStream fileInputStream = new FileInputStream(file);
            fileInputStream.skip(j);
            Response response = new Response(Status.PARTIAL_CONTENT, str2, fileInputStream, j4);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bytes ");
            sb.append(j);
            sb.append(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(j2);
            sb.append("/");
            sb.append(length);
            response.e.put("Content-Range", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j4);
            sb2.append("");
            response.e.put("Content-Length", StringBuilderCache.release(sb2));
            return response;
        }
        return Response.LJIIJ(Status.RANGE_NOT_SATISFIABLE, "text/html", str);
    }
}
