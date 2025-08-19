package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.guider.background.BackgroundPlayableGuideLogicCenter;

/* renamed from: X.1AkB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2192201AkB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BackgroundPlayableGuideLogicCenter.GuideStatus.values().length];
        try {
            iArr[BackgroundPlayableGuideLogicCenter.GuideStatus.ALLOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.singlepage.sub1.MDSubPlayerFragment$observeLiveData$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
