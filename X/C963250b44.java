package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0b44, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963250b44 {
    public static final int LIZ(String str, String str2) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 0;
        if (str == null) {
            return 0;
        }
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ui.ColorUtilKt", "pacolwdef", "java/lang/Exception", ProfileManager.VERSION);
            try {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
                return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ui.ColorUtilKt", "pacolwdef", "java/lang/Exception", ProfileManager.VERSION);
                return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
            }
        }
    }
}
