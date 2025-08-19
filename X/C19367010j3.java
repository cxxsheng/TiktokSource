package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.userview.mate.AddMateStateType;

/* renamed from: X.10j3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public /* synthetic */ class C19367010j3 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AddMateStateType.values().length];
        try {
            iArr[AddMateStateType.NO_RELATION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre.RecommendMateVideoButtonWaterFallPresenter$bindPositiveButton$1$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AddMateStateType.FORWARD_APPLIED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pre.RecommendMateVideoButtonWaterFallPresenter$bindPositiveButton$1$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AddMateStateType.REVERSE_APPLIED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.pre.RecommendMateVideoButtonWaterFallPresenter$bindPositiveButton$1$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
