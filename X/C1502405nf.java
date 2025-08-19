package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.recall.RecallPersonalRecommendScene;

/* renamed from: X.05nf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public /* synthetic */ class C1502405nf {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RecallPersonalRecommendScene.values().length];
        try {
            iArr[RecallPersonalRecommendScene.HOME_RECOMMEND_DIALOG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.recall.RecallPersonalRecommendStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RecallPersonalRecommendScene.HOME_NEARBY_DIALOG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.recall.RecallPersonalRecommendStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RecallPersonalRecommendScene.PROFILE_BAR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.recall.RecallPersonalRecommendStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
