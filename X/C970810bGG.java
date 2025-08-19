package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0bGG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970810bGG {
    public static int LIZ(int i, String str) {
        if (str.length() == 0) {
            return i;
        }
        try {
            if (str.length() == 9) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#" + ((Object) str.subSequence(7, 9)) + ((Object) str.subSequence(1, 7)));
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.dow4.dow29", "gdowcol", "java/lang/Exception", ProfileManager.VERSION);
            return i;
        }
    }
}
