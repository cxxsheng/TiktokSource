package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.privacy.model.RecommendMeToFamiliarGuideScene;

/* renamed from: X.0BPq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public /* synthetic */ class C291950BPq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RecommendMeToFamiliarGuideScene.values().length];
        try {
            iArr[RecommendMeToFamiliarGuideScene.PUBLISH_SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.RecommendMeToFamiliarManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RecommendMeToFamiliarGuideScene.SELF_DETAIL_PAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.RecommendMeToFamiliarManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
