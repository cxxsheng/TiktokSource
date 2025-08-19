package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardNativePendantV2State;

/* renamed from: X.0UJo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774490UJo {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedAdRewardNativePendantV2State.values().length];
        try {
            iArr[FeedAdRewardNativePendantV2State.START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rew.f.FeedAdRewardNativePendantCenterPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedAdRewardNativePendantV2State.IN_PROGRESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.rew.f.FeedAdRewardNativePendantCenterPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedAdRewardNativePendantV2State.FINISH.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.rew.f.FeedAdRewardNativePendantCenterPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
