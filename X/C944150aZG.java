package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dito.util.PoiViewLazyLoadExperiment;

/* renamed from: X.0aZG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C944150aZG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PoiViewLazyLoadExperiment.Type.values().length];
        try {
            iArr[PoiViewLazyLoadExperiment.Type.LIBRA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.uti.PoiViewLazyLoadExperiment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PoiViewLazyLoadExperiment.Type.SETTINGS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.dit.uti.PoiViewLazyLoadExperiment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
