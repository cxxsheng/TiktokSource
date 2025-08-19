package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;

/* renamed from: X.0GLu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C418350GLu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AIGCLoadingEnum.values().length];
        try {
            iArr[AIGCLoadingEnum.AIGC_PROGRESS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aig.RecordAIGCLoadingComponent$onCreate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIGCLoadingEnum.AIGC_GENERATE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.rec1.aig.RecordAIGCLoadingComponent$onCreate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIGCLoadingEnum.AIGC_EXIT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.ga.rec1.aig.RecordAIGCLoadingComponent$onCreate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIGCLoadingEnum.AIGC_ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.ga.rec1.aig.RecordAIGCLoadingComponent$onCreate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
