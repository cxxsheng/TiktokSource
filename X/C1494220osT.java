package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.experiment.PoiDynamicComponentLynxOptExperiment;

/* renamed from: X.0osT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1494220osT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PoiDynamicComponentLynxOptExperiment.Type.values().length];
        try {
            iArr[PoiDynamicComponentLynxOptExperiment.Type.LIBRA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ex.PoiDynamicComponentLynxOptExperiment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PoiDynamicComponentLynxOptExperiment.Type.SETTINGS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.ex.PoiDynamicComponentLynxOptExperiment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
