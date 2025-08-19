package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("skip_feed_digg_and_avatar_decoupling")
/* renamed from: X.00iK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C195300iK {
    public static final boolean LIZ;

    static {
        boolean z = false;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dis1.ab.SkipFeedDiggAndAvatarDecoupling", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (SettingsManager.getInstance().getIntValue("skip_feed_digg_and_avatar_decoupling", 0) == 0) {
            z = true;
        }
        LIZ = z;
    }
}
