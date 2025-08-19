package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

@ABKey("feed_dual_widget_reward_video")
/* renamed from: X.0195, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0195 {

    @Group(isDefault = true)
    public static final C362801Mh LIZ = new C362801Mh(false, 1000, 1, 5, 5, null);

    public static C362801Mh LIZ() {
        Object objCreateFailure;
        try {
            ABManager aBManager = ABManager.getInstance();
            objCreateFailure = LIZ;
            C362801Mh c362801Mh = (C362801Mh) aBManager.getValueSafely(true, "feed_dual_widget_reward_video", 31744, C362801Mh.class, objCreateFailure);
            if (c362801Mh != null) {
                objCreateFailure = c362801Mh;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rew.ab.FeedRewardVideoConfigAb", "g", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = LIZ;
        }
        return (C362801Mh) objCreateFailure;
    }
}
