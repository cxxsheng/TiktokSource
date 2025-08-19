package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("profile_android_fav_preload_count")
/* renamed from: X.00hk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C191700hk {
    public static final int LIZ;

    static {
        int intValue = 4;
        try {
            intValue = SettingsManager.getInstance().getIntValue("profile_android_fav_preload_count", 4);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ex.ProfileFavPreloadCountSettings", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = intValue;
    }
}
