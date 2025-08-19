package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.INearbyC2PlayStateListener;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0bm4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C990530bm4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[INearbyC2PlayStateListener.FailedReason.values().length];
        try {
            iArr[INearbyC2PlayStateListener.FailedReason.UNINITIALIZED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.f.pla10.NearbyC2FeedPlayStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
