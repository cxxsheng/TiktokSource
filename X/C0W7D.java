package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0W7D, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W7D {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(String str) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 0;
        if (str == null) {
            return 0;
        }
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.col68", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        }
    }
}
