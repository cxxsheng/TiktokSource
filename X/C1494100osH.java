package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.perf.PoiPredecodeExperimentV2;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0osH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1494100osH {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PoiPredecodeExperimentV2.Type.values().length];
        try {
            iArr[PoiPredecodeExperimentV2.Type.LIBRA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.biz.per1.PoiPredecodeExperimentV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PoiPredecodeExperimentV2.Type.SETTINGS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.biz.per1.PoiPredecodeExperimentV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
