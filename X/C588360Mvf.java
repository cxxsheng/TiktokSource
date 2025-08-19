package X;

import com.bytedance.android.shopping.api.mall.feed.ECMallFeedState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Mvf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C588360Mvf {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ECMallFeedState.values().length];
        try {
            iArr[ECMallFeedState.INIT_FAILED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.gue23.AnchorV4GuessULikeVH$initializeMallFeedComponentIfNeed$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ECMallFeedState.INITIALIZING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc1.vo.gue23.AnchorV4GuessULikeVH$initializeMallFeedComponentIfNeed$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ECMallFeedState.INIT_DATA_PREPARED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.sh.anc1.vo.gue23.AnchorV4GuessULikeVH$initializeMallFeedComponentIfNeed$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ECMallFeedState.INIT_WITH_CACHE_SUCCESS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.sh.anc1.vo.gue23.AnchorV4GuessULikeVH$initializeMallFeedComponentIfNeed$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ECMallFeedState.INIT_SUCCESS.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.sh.anc1.vo.gue23.AnchorV4GuessULikeVH$initializeMallFeedComponentIfNeed$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
