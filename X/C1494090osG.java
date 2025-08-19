package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.perf.PoiDynamicComponentLynxOptExperiment;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0osG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1494090osG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PoiDynamicComponentLynxOptExperiment.Type.values().length];
        try {
            iArr[PoiDynamicComponentLynxOptExperiment.Type.LIBRA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.biz.per1.PoiDynamicComponentLynxOptExperiment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PoiDynamicComponentLynxOptExperiment.Type.SETTINGS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.biz.per1.PoiDynamicComponentLynxOptExperiment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
