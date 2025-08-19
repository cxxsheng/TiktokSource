package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.poi.experiment.PoiPreloadExperimentV2;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0p0b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1499260p0b {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PoiPreloadExperimentV2.Type.values().length];
        try {
            iArr[PoiPreloadExperimentV2.Type.LIBRA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.p.ex.PoiPreloadExperimentV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PoiPreloadExperimentV2.Type.SETTINGS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.p.ex.PoiPreloadExperimentV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
