package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_feed_digg_and_avatar_decoupling")
/* renamed from: X.01Xy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C393101Xy {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        boolean z2;
        int intValue = 7;
        try {
            intValue = SettingsManager.getInstance().getIntValue("im_feed_digg_and_avatar_decoupling", 7);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.ImFeedDiggAndAvatarDecoupling", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        boolean z3 = false;
        if ((intValue & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if ((intValue & 4) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZIZ = z2;
        if ((intValue & 1) != 0) {
            z3 = true;
        }
        LIZJ = z3;
    }
}
