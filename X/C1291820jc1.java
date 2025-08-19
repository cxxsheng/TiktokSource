package X;

import android.content.Context;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.ugc.aweme.update.UpdateHelper;
import java.net.InetAddress;

/* renamed from: X.0jc1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1291820jc1 {
    public final Context LIZ;
    public final UpdateHelper LIZIZ;
    public volatile boolean LIZJ;

    public static String LIZ(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1638003320);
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

    public C1291820jc1(UpdateHelper updateHelper, Context context) {
        this.LIZIZ = updateHelper;
        this.LIZ = context;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:25|(3:27|33|(10:35|40|(4:214|42|81|102)|39|43|192|44|(3:187|45|(4:215|47|(1:85)(1:84)|86)(4:48|202|49|(3:216|51|94)(2:52|(2:217|54)(1:55))))|105|(3:107|(1:110)|(3:194|112|223)(1:222))(8:200|117|118|(1:121)|(1:224)|176|152|226))(2:36|(8:38|39|43|192|44|(4:187|45|(0)(0)|55)|105|(0)(0))(4:213|42|81|102)))|178|76|80|101|102) */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0150, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0151, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.s.a.u.aw.upd.dow46", "dowfi", "java/net/UnknownHostException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0159, code lost:
    
        r8 = "";
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x023c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x021c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x024c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0242 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x01da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:221:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:225:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00af A[Catch: Exception -> 0x01ed, all -> 0x01fb, TryCatch #0 {Exception -> 0x01ed, blocks: (B:16:0x005a, B:18:0x006b, B:20:0x006f, B:22:0x0090, B:33:0x00a5, B:40:0x00c3, B:39:0x00bb, B:44:0x00d5, B:45:0x00d9, B:86:0x0194, B:48:0x00e4, B:94:0x01a8, B:52:0x00f3, B:54:0x00f7, B:55:0x00fc, B:90:0x019f, B:57:0x0103, B:63:0x0115, B:42:0x00cb, B:36:0x00af, B:38:0x00b7, B:76:0x013f, B:80:0x015b, B:78:0x0151, B:68:0x0125, B:96:0x01ad), top: B:175:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e4 A[Catch: IOException -> 0x0102, Exception -> 0x01ed, all -> 0x01fb, TRY_LEAVE, TryCatch #0 {Exception -> 0x01ed, blocks: (B:16:0x005a, B:18:0x006b, B:20:0x006f, B:22:0x0090, B:33:0x00a5, B:40:0x00c3, B:39:0x00bb, B:44:0x00d5, B:45:0x00d9, B:86:0x0194, B:48:0x00e4, B:94:0x01a8, B:52:0x00f3, B:54:0x00f7, B:55:0x00fc, B:90:0x019f, B:57:0x0103, B:63:0x0115, B:42:0x00cb, B:36:0x00af, B:38:0x00b7, B:76:0x013f, B:80:0x015b, B:78:0x0151, B:68:0x0125, B:96:0x01ad), top: B:175:0x005a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(java.lang.String r24, java.lang.String r25, boolean r26, java.lang.Exception[] r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1291820jc1.LIZIZ(java.lang.String, java.lang.String, boolean, java.lang.Exception[]):boolean");
    }
}
