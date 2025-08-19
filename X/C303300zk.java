package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.00zk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C303300zk {
    public static int LIZ() {
        Integer numValueOf;
        try {
            numValueOf = Integer.valueOf(SettingsManager.getInstance().getIntValue("im_new_message_tips_show_times_per_session", 2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc.exp12.bub10", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
            numValueOf = 2;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public static int LIZIZ() {
        Integer numValueOf;
        try {
            numValueOf = Integer.valueOf(SettingsManager.getInstance().getIntValue("im_new_message_tips_show_time", 5000));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc.exp12.not62", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
            numValueOf = 5000;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
