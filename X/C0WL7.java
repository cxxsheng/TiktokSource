package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.AuthorBox;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0WL7, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WL7 {
    public static Boolean LIZ;
    public static boolean LIZIZ;

    public static String LIZIZ() {
        C825650WKi c825650WKi = C825650WKi.LIZ;
        String strLJFF = C825650WKi.LJFF("help_url");
        if (strLJFF == null) {
            strLJFF = "";
        }
        StringBuilder sb = new StringBuilder(strLJFF);
        sb.append("?os_type=0");
        C825590WKc.LIZ(null, sb);
        return sb.toString();
    }

    public static boolean LJ() {
        C825650WKi c825650WKi = C825650WKi.LIZ;
        String strLJFF = C825650WKi.LJFF("cancellable");
        if (TextUtils.isEmpty(strLJFF)) {
            strLJFF = ProfileManager.VERSION;
        }
        return ProfileManager.VERSION.equals(strLJFF);
    }

    public static String LIZ() {
        C825650WKi c825650WKi = C825650WKi.LIZ;
        String strLJFF = C825650WKi.LJFF("agreement_url");
        if (TextUtils.isEmpty(strLJFF)) {
            strLJFF = "";
        }
        StringBuilder sb = new StringBuilder(strLJFF);
        sb.append("?os_type=0");
        C825590WKc.LIZ(null, sb);
        return sb.toString();
    }

    public static String LIZJ() {
        C825650WKi c825650WKi = C825650WKi.LIZ;
        String strLIZLLL = C825650WKi.LIZLLL(AuthorBox.TYPE);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(strLIZLLL)) {
            if (!strLIZLLL.startsWith("https://")) {
                sb.append("https://");
            }
            sb.append(strLIZLLL);
            if (!strLIZLLL.endsWith("/")) {
                sb.append("/");
            }
        }
        return sb.toString();
    }

    public static boolean LIZLLL() {
        Boolean bool = LIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = false;
        try {
            BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
            if (bdTuringConfig != null && bdTuringConfig.getApplicationContext() != null) {
                Context applicationContext = bdTuringConfig.getApplicationContext();
                String string = "";
                if (applicationContext != null && !TextUtils.isEmpty("turing_live_detect_cfg") && !TextUtils.isEmpty("app_lunch_state")) {
                    string = KevaSpAopHook.getSharedPreferences(applicationContext, "turing_live_detect_cfg", 0).getString("app_lunch_state", "");
                }
                z = !ProfileManager.VERSION.equals(string);
                if (z) {
                    C280650AsW.LIZ(bdTuringConfig.getApplicationContext(), "app_lunch_state");
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.ne.AuthHostConfig", "queryAppLaunchState", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        LIZ = boolValueOf;
        return boolValueOf.booleanValue();
    }
}
