package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.guider.background.BackgroundPlayableGuideLogicCenter;

/* renamed from: X.1Ak5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2192141Ak5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BackgroundPlayableGuideLogicCenter.GuideStatus.values().length];
        try {
            iArr[BackgroundPlayableGuideLogicCenter.GuideStatus.ALLOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.col.OtherCollectActivity$observerLiveData$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BackgroundPlayableGuideLogicCenter.GuideStatus.NEEDLESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.col.OtherCollectActivity$observerLiveData$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BackgroundPlayableGuideLogicCenter.GuideStatus.COMPLETED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ds.col.OtherCollectActivity$observerLiveData$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
