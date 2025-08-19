package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey(preciseExperiment = true, value = "profile_android_fav_preload_count_v2")
/* renamed from: X.00hX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C190400hX {
    public static final int LIZ;

    static {
        int intValue = -1;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "profile_android_fav_preload_count_v2", 31744, -1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ex.ProfileFavPreloadCountExperient", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = intValue;
    }
}
