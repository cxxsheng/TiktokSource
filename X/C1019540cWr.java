package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.common.experiment.PoiLynxOptExperiment;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0cWr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C1019540cWr {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PoiLynxOptExperiment.Type.values().length];
        try {
            iArr[PoiLynxOptExperiment.Type.LIBRA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.ex.PoiLynxOptExperiment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PoiLynxOptExperiment.Type.SETTINGS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.dit.com.ex.PoiLynxOptExperiment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
