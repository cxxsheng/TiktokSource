package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.poi.dito.util.PoiViewLazyLoadExperiment;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0cWs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C1019550cWs {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PoiViewLazyLoadExperiment.Type.values().length];
        try {
            iArr[PoiViewLazyLoadExperiment.Type.LIBRA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.p.dit.uti.PoiViewLazyLoadExperiment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PoiViewLazyLoadExperiment.Type.SETTINGS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.p.dit.uti.PoiViewLazyLoadExperiment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
