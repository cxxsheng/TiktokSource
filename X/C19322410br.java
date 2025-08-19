package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.follow.RecommendScene;

/* renamed from: X.10br, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public /* synthetic */ class C19322410br {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RecommendScene.values().length];
        try {
            iArr[RecommendScene.VERTICAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec23.ex.RecommendUserFollowUserButtonTextSettings$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RecommendScene.HORIZONTAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.rec23.ex.RecommendUserFollowUserButtonTextSettings$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RecommendScene.BIG_CARD.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.rec23.ex.RecommendUserFollowUserButtonTextSettings$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RecommendScene.CONTACTS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.rec23.ex.RecommendUserFollowUserButtonTextSettings$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RecommendScene.DEFAULT.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.rec23.ex.RecommendUserFollowUserButtonTextSettings$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
