package com.byted.cast.linkcommon.cybergarage.http;

import android.content.Context;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.byted.cast.common.CommandExecuteStatus;
import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.net.HostInterface;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.Constants;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.StringTokenizer;

/* loaded from: classes43.dex */
public class HTTPRequest extends HTTPPacket {
    public static final String TAG = "HTTPRequest";
    public HTTPSocket httpSocket;
    public String method;
    public Socket postSocket;
    public String remoteSocketAddress;
    public String requestHost;
    public int requestPort;
    public int soTimeout;
    public int timeout;
    public String uri;

    public static String com_byted_cast_linkcommon_cybergarage_http_HTTPRequest_1116875117_android_net_NetworkInfo_getExtraInfo(NetworkInfo networkInfo) {
        if (HeliosOptimize.shouldSkip(102026, networkInfo)) {
            return networkInfo.getExtraInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102026, networkInfo, objArr)) {
            return networkInfo.getExtraInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1116875117);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String extraInfo2 = networkInfo.getExtraInfo();
        heliosApiHook.postInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, extraInfo2, extraInfo, true);
        return extraInfo2;
    }

    public static String com_byted_cast_linkcommon_cybergarage_http_HTTPRequest_508440441_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(508440441);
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

    public String getRequestHost() {
        return this.requestHost;
    }

    public int getRequestPort() {
        return this.requestPort;
    }

    public HTTPSocket getSocket() {
        return this.httpSocket;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(1:4)(1:6)|5|(8:345|7|(8:337|9|329|10|335|11|(5:13|(1:27)(4:17|(2:18|(2:20|(1:350)(1:351))(2:349|26))|22|(1:24))|25|339|28)|29)|333|62|331|63|(2:347|65)(1:70))|(11:72|(3:74|343|78)|79|(1:81)|82|327|91|341|92|(5:(2:274|103)|(2:305|107)|110|(2:286|112)|246)|247)(1:75)|(1:82)|327|91|341|92|(0)|247|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0279, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0280, code lost:
    
        r2 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0287, code lost:
    
        r5 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x028e, code lost:
    
        r9 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0302, code lost:
    
        if (r1 != null) goto L303;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0304, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0308, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0309, code lost:
    
        r2 = r27.mCastMonitor;
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("InputStream close failure, ip:");
        r1.append(r30);
        r1.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
        r1.append(r31);
        r1.append(",Exception:");
        r1.append(r3.getMessage());
        r1.append(",cause:");
        r1.append(r3.getCause());
        r2.sendCustomEvent(r29, "Http_Post_Failure", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x033c, code lost:
    
        if (r4 != null) goto L325;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x033e, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0342, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0343, code lost:
    
        r2 = r27.mCastMonitor;
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("OutputStream close failure, ip:");
        r1.append(r30);
        r1.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
        r1.append(r31);
        r1.append(",Exception:");
        r1.append(r3.getMessage());
        r1.append(",cause:");
        r1.append(r3.getCause());
        r2.sendCustomEvent(r29, "Http_Post_Failure", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0376, code lost:
    
        r0 = r27.postSocket;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0378, code lost:
    
        if (r0 != null) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x037a, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x037e, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x037f, code lost:
    
        r2 = r27.mCastMonitor;
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("PostSocket close failure, ip:");
        r1.append(r30);
        r1.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
        r1.append(r31);
        r1.append(",Exception:");
        r1.append(r3.getMessage());
        r1.append(",cause:");
        r1.append(r3.getCause());
        r2.sendCustomEvent(r29, "Http_Post_Failure", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x03b4, code lost:
    
        r27.postSocket = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x03b7, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x03c8, code lost:
    
        r0 = 502;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x03cb, code lost:
    
        r0 = com.vivo.push.BuildConfig.VERSION_CODE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x043d, code lost:
    
        if (r1 != null) goto L323;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x043f, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0443, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0444, code lost:
    
        r2 = r27.mCastMonitor;
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("InputStream close failure, ip:");
        r1.append(r30);
        r1.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
        r1.append(r31);
        r1.append(",Exception:");
        r1.append(r3.getMessage());
        r1.append(",cause:");
        r1.append(r3.getCause());
        r2.sendCustomEvent(r29, "Http_Post_Failure", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0477, code lost:
    
        if (r4 != null) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0479, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x047d, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x047e, code lost:
    
        r2 = r27.mCastMonitor;
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("OutputStream close failure, ip:");
        r1.append(r30);
        r1.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
        r1.append(r31);
        r1.append(",Exception:");
        r1.append(r3.getMessage());
        r1.append(",cause:");
        r1.append(r3.getCause());
        r2.sendCustomEvent(r29, "Http_Post_Failure", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x04b1, code lost:
    
        r0 = r27.postSocket;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x04b3, code lost:
    
        if (r0 != null) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x04b5, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x04ba, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x04bb, code lost:
    
        r2 = r27.mCastMonitor;
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("PostSocket close failure, ip:");
        r1.append(r30);
        r1.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
        r1.append(r31);
        r1.append(",Exception:");
        r1.append(r3.getMessage());
        r1.append(",cause:");
        r1.append(r3.getCause());
        r2.sendCustomEvent(r29, "Http_Post_Failure", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0513, code lost:
    
        r27.mCastLogger.e("networkInfo == null");
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x051a, code lost:
    
        r5 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0521, code lost:
    
        if (r10.isConnected() == false) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0523, code lost:
    
        r27.mCastLogger.e("network disconnected");
        r27.mCastLogger.e(r10.getDetailedState().toString());
        r3 = r27.mCastLogger;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x053d, code lost:
    
        if (com_byted_cast_linkcommon_cybergarage_http_HTTPRequest_1116875117_android_net_NetworkInfo_getExtraInfo(r10) == null) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x053f, code lost:
    
        r0 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0541, code lost:
    
        r0 = com_byted_cast_linkcommon_cybergarage_http_HTTPRequest_1116875117_android_net_NetworkInfo_getExtraInfo(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0545, code lost:
    
        r3.e(r0);
        r3 = r27.mCastLogger;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x054e, code lost:
    
        if (r10.getReason() != null) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0550, code lost:
    
        r9 = r10.getReason();
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0554, code lost:
    
        r3.e(r9);
        r3 = r27.mCastLogger;
        r9 = com.bytedance.memoryx.StringBuilderCache.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x055d, code lost:
    
        r9.append("isAvailable=");
        r9.append(r10.isAvailable());
        r3.e(com.bytedance.memoryx.StringBuilderCache.release(r9));
        r3 = r27.mCastLogger;
        r9 = com.bytedance.memoryx.StringBuilderCache.get();
        r9.append("isConnected=");
        r9.append(r10.isConnected());
        r3.e(com.bytedance.memoryx.StringBuilderCache.release(r9));
        r3 = r27.mCastLogger;
        r9 = com.bytedance.memoryx.StringBuilderCache.get();
        r9.append("isConnectedOrConnecting=");
        r9.append(r10.isConnectedOrConnecting());
        r3.e(com.bytedance.memoryx.StringBuilderCache.release(r9));
        r3 = r27.mCastLogger;
        r9 = com.bytedance.memoryx.StringBuilderCache.get();
        r9.append("isFailover=");
        r9.append(r10.isFailover());
        r3.e(com.bytedance.memoryx.StringBuilderCache.release(r9));
        r3 = r27.mCastLogger;
        r9 = com.bytedance.memoryx.StringBuilderCache.get();
        r9.append("isRoaming=");
        r9.append(r10.isRoaming());
        r3.e(com.bytedance.memoryx.StringBuilderCache.release(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x05d5, code lost:
    
        r5 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x05d8, code lost:
    
        r27.mCastLogger.e("network connected...");
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x05e6, code lost:
    
        r0 = 503;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x05e9, code lost:
    
        r0 = 501;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x0658, code lost:
    
        if (r1 != null) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x065a, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x065e, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x065f, code lost:
    
        r2 = r27.mCastMonitor;
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("InputStream close failure, ip:");
        r1.append(r30);
        r1.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
        r1.append(r31);
        r1.append(",Exception:");
        r1.append(r3.getMessage());
        r1.append(",cause:");
        r1.append(r3.getCause());
        r2.sendCustomEvent(r29, "Http_Post_Failure", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0692, code lost:
    
        if (r4 != null) goto L288;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0694, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0698, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0699, code lost:
    
        r2 = r27.mCastMonitor;
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("OutputStream close failure, ip:");
        r1.append(r30);
        r1.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
        r1.append(r31);
        r1.append(",Exception:");
        r1.append(r3.getMessage());
        r1.append(",cause:");
        r1.append(r3.getCause());
        r2.sendCustomEvent(r29, "Http_Post_Failure", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x06cc, code lost:
    
        r0 = r27.postSocket;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x06ce, code lost:
    
        if (r0 != null) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x06d0, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x06d4, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x06d5, code lost:
    
        r2 = r27.mCastMonitor;
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("PostSocket close failure, ip:");
        r1.append(r30);
        r1.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
        r1.append(r31);
        r1.append(",Exception:");
        r1.append(r3.getMessage());
        r1.append(",cause:");
        r1.append(r3.getCause());
        r2.sendCustomEvent(r29, "Http_Post_Failure", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x070a, code lost:
    
        r27.postSocket = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x070d, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0748, code lost:
    
        r5 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01df, code lost:
    
        r5 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01e2, code lost:
    
        r9 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01e5, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01e8, code lost:
    
        r2 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x051d A[Catch: all -> 0x074a, TRY_ENTER, TryCatch #26 {all -> 0x074a, blocks: (B:206:0x0513, B:209:0x051d, B:211:0x0523, B:215:0x0545, B:217:0x0550, B:218:0x0554, B:214:0x0541), top: B:292:0x050f }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0754  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0511 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.byted.cast.linkcommon.cybergarage.http.HTTPResponse post(android.content.Context r28, java.lang.String r29, java.lang.String r30, int r31, boolean r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2058
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.linkcommon.cybergarage.http.HTTPRequest.post(android.content.Context, java.lang.String, java.lang.String, int, boolean):com.byted.cast.linkcommon.cybergarage.http.HTTPResponse");
    }

    public boolean isGetRequest() {
        return isMethod("GET");
    }

    public boolean isHeadRequest() {
        return isMethod("HEAD");
    }

    public boolean isNotifyRequest() {
        return isMethod("NOTIFY");
    }

    public boolean isPostRequest() {
        return isMethod("POST");
    }

    public boolean isSOAPAction() {
        return hasHeader("SOAPACTION");
    }

    public boolean isSubscribeRequest() {
        return isMethod("SUBSCRIBE");
    }

    public boolean isUnsubscribeRequest() {
        return isMethod("UNSUBSCRIBE");
    }

    public boolean returnBadRequest() {
        return returnResponse(400);
    }

    public boolean returnOK() {
        return returnResponse(CameraPositionSearchWaitTime.DEFAULT);
    }

    public String getLocalAddress() {
        return getSocket().getLocalAddress();
    }

    public int getLocalPort() {
        return getSocket().getLocalPort();
    }

    public String getMethod() {
        String str = this.method;
        if (str != null) {
            return str;
        }
        return getFirstLineToken(0);
    }

    public String getURI() {
        String str = this.uri;
        if (str != null) {
            return str;
        }
        return getFirstLineToken(1);
    }

    public void print() {
        System.out.println(toString());
    }

    public boolean read() {
        return super.read(getSocket());
    }

    public String getHeader() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getFirstLineString());
        stringBuffer.append(getHeaderString());
        return stringBuffer.toString();
    }

    public String getRemoteAddress() {
        Socket socket;
        SocketAddress remoteSocketAddress;
        HTTPSocket hTTPSocket = this.httpSocket;
        if (hTTPSocket != null && (socket = hTTPSocket.getSocket()) != null && socket.isConnected() && (remoteSocketAddress = socket.getRemoteSocketAddress()) != null) {
            this.remoteSocketAddress = remoteSocketAddress.toString();
        }
        return this.remoteSocketAddress;
    }

    public String getRemoteIp() {
        String str;
        String remoteAddress = getRemoteAddress();
        if (TextUtils.isEmpty(remoteAddress)) {
            return "";
        }
        String[] strArrSplit = remoteAddress.split(Constants.COLON_SEPARATOR);
        if (strArrSplit.length < 1 || (str = strArrSplit[0]) == null) {
            return "";
        }
        return str;
    }

    public boolean isKeepAlive() {
        if (isCloseConnection()) {
            return false;
        }
        if (!isKeepAliveConnection() && getHTTPVersion().indexOf("1.0") > 0) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getHeader());
        stringBuffer.append("\r\n");
        stringBuffer.append(getContentString());
        return stringBuffer.toString();
    }

    public String getFirstLineString() {
        String uri = getURI();
        if (TextUtils.isEmpty(uri)) {
            uri = "/";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getMethod());
        sb.append(" ");
        sb.append(uri);
        sb.append(" ");
        sb.append(getHTTPVersion());
        sb.append("\r\n");
        return StringBuilderCache.release(sb);
    }

    public String getHTTPVersion() {
        if (hasFirstLine()) {
            return getFirstLineToken(2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HTTP/");
        sb.append(super.getVersion());
        return StringBuilderCache.release(sb);
    }

    public ParameterList getParameterList() {
        int iIndexOf;
        int length;
        ParameterList parameterList = new ParameterList();
        String uri = getURI();
        if (uri == null || (iIndexOf = uri.indexOf(63)) < 0) {
            return parameterList;
        }
        while (iIndexOf > 0) {
            int i = iIndexOf + 1;
            int iIndexOf2 = uri.indexOf(61, i);
            String strSubstring = uri.substring(i, iIndexOf2);
            int i2 = iIndexOf2 + 1;
            iIndexOf = uri.indexOf(38, i2);
            if (iIndexOf > 0) {
                length = iIndexOf;
            } else {
                length = uri.length();
            }
            parameterList.add(new Parameter(strSubstring, uri.substring(i2, length)));
        }
        return parameterList;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setRequestHost(String str) {
        this.requestHost = str;
    }

    public void setRequestPort(int i) {
        this.requestPort = i;
    }

    public void setSoTimeout(int i) {
        this.soTimeout = i;
    }

    public void setSocket(HTTPSocket hTTPSocket) {
        this.httpSocket = hTTPSocket;
    }

    public void setTimeout(int i) {
        this.timeout = i;
    }

    public void setURI(String str) {
        setURI(str, false);
    }

    public String getParameterValue(String str) {
        return getParameterList().getValue(str);
    }

    public boolean isMethod(String str) {
        String method = getMethod();
        if (method == null) {
            return false;
        }
        return method.equalsIgnoreCase(str);
    }

    public void set(HTTPRequest hTTPRequest) {
        set((HTTPPacket) hTTPRequest);
        setSocket(hTTPRequest.getSocket());
    }

    public boolean returnResponse(int i) {
        HTTPResponse hTTPResponse = new HTTPResponse(this.mCastContext);
        hTTPResponse.setStatusCode(i);
        hTTPResponse.setContentLength(0L);
        return post(hTTPResponse);
    }

    public HTTPRequest(ContextManager.CastContext castContext) {
        super(castContext);
        this.requestHost = "";
        this.requestPort = -1;
        this.timeout = 15000;
        this.soTimeout = 15000;
        setVersion("1.0");
    }

    public boolean parseRequestLine(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, " ");
        if (!stringTokenizer.hasMoreTokens()) {
            return false;
        }
        setMethod(stringTokenizer.nextToken());
        if (!stringTokenizer.hasMoreTokens()) {
            return false;
        }
        setURI(stringTokenizer.nextToken());
        if (!stringTokenizer.hasMoreTokens()) {
            return false;
        }
        setVersion(stringTokenizer.nextToken());
        return true;
    }

    private String getLocalHost(String str) {
        ArrayList<String> hostAddresses = HostInterface.getHostAddresses();
        if (!TextUtils.isEmpty(str) && !hostAddresses.isEmpty()) {
            String[] strArrSplit = str.split("\\.");
            Iterator<String> it = hostAddresses.iterator();
            while (it.hasNext()) {
                String next = it.next();
                String[] strArrSplit2 = next.split("\\.");
                if (strArrSplit.length == 4 && strArrSplit2.length == 4 && TextUtils.equals(strArrSplit[0], strArrSplit2[0]) && TextUtils.equals(strArrSplit[1], strArrSplit2[1]) && TextUtils.equals(strArrSplit[2], strArrSplit2[2])) {
                    return next;
                }
            }
        }
        return "";
    }

    public boolean post(HTTPResponse hTTPResponse) {
        long contentRangeFirstPosition;
        long j;
        HTTPSocket socket = getSocket();
        long contentLength = hTTPResponse.getContentLength();
        if (hasContentRange()) {
            contentRangeFirstPosition = getContentRangeFirstPosition();
            long contentRangeLastPosition = getContentRangeLastPosition();
            if (contentRangeLastPosition <= 0) {
                contentRangeLastPosition = contentLength - 1;
            }
            if (contentRangeFirstPosition <= contentLength && contentRangeLastPosition <= contentLength) {
                hTTPResponse.setContentRange(contentRangeFirstPosition, contentRangeLastPosition, contentLength);
                hTTPResponse.setStatusCode(206);
                j = (contentRangeLastPosition - contentRangeFirstPosition) + 1;
            } else {
                return returnResponse(416);
            }
        } else {
            contentRangeFirstPosition = 0;
            j = contentLength;
        }
        return socket.post(hTTPResponse, contentRangeFirstPosition, j, isHeadRequest());
    }

    public HTTPRequest(ContextManager.CastContext castContext, HTTPSocket hTTPSocket) {
        this(castContext, hTTPSocket.getInputStream());
        setSocket(hTTPSocket);
    }

    public void setURI(String str, boolean z) {
        this.uri = str;
        if (!z) {
            return;
        }
        this.uri = HTTP.toRelativeURL(str);
    }

    public HTTPRequest(ContextManager.CastContext castContext, InputStream inputStream) {
        super(castContext, inputStream);
        this.requestHost = "";
        this.requestPort = -1;
        this.timeout = 15000;
        this.soTimeout = 15000;
    }

    private boolean isInSameNetwork(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = str2.split("\\.");
            if (strArrSplit.length == 4 && strArrSplit2.length == 4 && (!TextUtils.equals(strArrSplit[0], strArrSplit2[0]) || !TextUtils.equals(strArrSplit[1], strArrSplit2[1]) || !TextUtils.equals(strArrSplit[2], strArrSplit2[2]))) {
                return false;
            }
        }
        return true;
    }

    public HTTPResponse post(String str, int i) {
        CommandExecuteStatus commandExecuteStatus;
        HTTPResponse hTTPResponsePost = post(str, i, false, 0, 0, false);
        if (hTTPResponsePost != null && !hTTPResponsePost.isSuccessful() && (commandExecuteStatus = hTTPResponsePost.getCommandExecuteStatus()) != null && ((commandExecuteStatus.getPlayErrorCode() == 22530000 || commandExecuteStatus.getPlayErrorCode() == 22530001) && !isInSameNetwork(commandExecuteStatus.getLocalAddrHost(), str))) {
            return post(str, i, false, 0, 0, true);
        }
        return hTTPResponsePost;
    }

    public HTTPResponse post(Context context, String str, String str2, int i) {
        return post(context, str, str2, i, false);
    }

    public HTTPResponse post(String str, int i, int i2, int i3) {
        CommandExecuteStatus commandExecuteStatus;
        HTTPResponse hTTPResponsePost = post(str, i, false, i2, i3, false);
        if (hTTPResponsePost != null && !hTTPResponsePost.isSuccessful() && (commandExecuteStatus = hTTPResponsePost.getCommandExecuteStatus()) != null && ((commandExecuteStatus.getPlayErrorCode() == 22530000 || commandExecuteStatus.getPlayErrorCode() == 22530001) && !isInSameNetwork(commandExecuteStatus.getLocalAddrHost(), str))) {
            return post(str, i, false, i2, i3, true);
        }
        return hTTPResponsePost;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0164 A[Catch: Exception -> 0x025b, all -> 0x027a, TRY_ENTER, TRY_LEAVE, TryCatch #11 {Exception -> 0x025b, blocks: (B:62:0x0164, B:85:0x01bd, B:100:0x020b, B:115:0x0258), top: B:159:0x002a }] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.byted.cast.linkcommon.cybergarage.http.HTTPResponse post(java.lang.String r13, int r14, boolean r15, int r16, int r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 637
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.linkcommon.cybergarage.http.HTTPRequest.post(java.lang.String, int, boolean, int, int, boolean):com.byted.cast.linkcommon.cybergarage.http.HTTPResponse");
    }
}
