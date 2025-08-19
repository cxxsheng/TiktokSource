package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.guider.background.BackgroundPlayableGuideLogicCenter;

/* renamed from: X.1AkD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2192221AkD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BackgroundPlayableGuideLogicCenter.GuideStatus.values().length];
        try {
            iArr[BackgroundPlayableGuideLogicCenter.GuideStatus.ALLOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cus2.MDCustomFragment$observeLiveData$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
