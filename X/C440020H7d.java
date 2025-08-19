package X;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.token.TTTokenMonitor;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.net.URI;
import java.util.regex.Matcher;

/* renamed from: X.0H7d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440020H7d {
    public static volatile String LIZ;
    public static volatile boolean LIZIZ;

    public static String LIZIZ(String str) {
        String[] strArrSplit;
        String lowerCase = "";
        try {
            lowerCase = new URI(str).getHost().toLowerCase();
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[^\\.]+(\\.com|\\.net|\\.org|\\.cc|\\.me|\\.tel|\\.mobi|\\.asia|\\.biz|\\.info|\\.name|\\.tv|\\.app|\\.edu)").matcher(lowerCase);
            if (matcher.find()) {
                return matcher.group();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.tok2.TokenUtils", "getTopDomain", "java/lang/Exception", ProfileManager.VERSION);
            TTTokenMonitor.LIZLLL(e);
        }
        try {
            if (!TextUtils.isEmpty(lowerCase) && (strArrSplit = lowerCase.split("\\.")) != null && strArrSplit.length > 1) {
                new StringBuilder();
                return O.C(strArrSplit[strArrSplit.length - 2], ".", strArrSplit[strArrSplit.length - 1]);
            }
            return null;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.tok2.TokenUtils", "getTopDomain", "java/lang/Exception", ProfileManager.VERSION);
            TTTokenMonitor.LIZLLL(e2);
            return null;
        }
    }

    public static boolean LIZJ(Context context) throws IOException {
        if (C440580H9h.LIZ()) {
            return C709802j7.LIZJ(context);
        }
        String strLIZ = LIZ(context);
        if (!TextUtils.isEmpty(strLIZ)) {
            try {
                return strLIZ.equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 128).processName);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.tok2.TokenUtils", "com_ss_android_token_TokenUtils__isMainProcess$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                C0VYC.LIZ("Process", O.C("isMainProcess exception", Log.getStackTraceString(th)));
                if (!strLIZ.contains(Constants.COLON_SEPARATOR) && strLIZ.equals(context.getPackageName())) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(android.content.Context r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C440020H7d.LIZ(android.content.Context):java.lang.String");
    }
}
