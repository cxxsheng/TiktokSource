package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0frV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147660frV {
    public static boolean LIZ(Context context, String str) {
        if (str != null && str.length() >= 4) {
            if (!str.matches("[0-9A-Za-z_.]*")) {
                DmtToast.makeNegativeToast(context, R.string.__res_0x7f113a70).show();
                return false;
            }
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[0-9]*").matcher(str).matches()) {
                    DmtToast.makeNegativeToast(context, R.string.__res_0x7f113a7c).show();
                    return false;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.idu", "isnum3", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            if (str.startsWith(".")) {
                DmtToast.makeNegativeToast(context, R.string.__res_0x7f113a7d).show();
                return false;
            }
            return true;
        }
        DmtToast.makeNegativeToast(context, R.string.__res_0x7f113a6f).show();
        return false;
    }

    public static void LIZIZ(Context context, String str, String str2, String str3) {
        if (SettingsManager.getInstance().getBooleanValue("profile_enable_dirty_words_toast", false) && ((str3 != null && str3.toLowerCase().contains("tiktok")) || TextUtils.equals(str, "2062"))) {
            DmtToast.makeNegativeToast(context, R.string.__res_0x7f113a7b).show();
        } else if (TextUtils.equals(str, "2064")) {
            DmtToast.makeNegativeToast(context, R.string.__res_0x7f113a75).show();
        } else if (!TextUtils.isEmpty(str2)) {
            DmtToast.makeNeutralToast(context, str2).show();
        }
    }
}
