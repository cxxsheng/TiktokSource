package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dito.plugin.PoiTempoFullExperiment;

/* renamed from: X.0p0X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1499220p0X {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PoiTempoFullExperiment.Type.values().length];
        try {
            iArr[PoiTempoFullExperiment.Type.LIBRA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.plu.PoiTempoFullExperiment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PoiTempoFullExperiment.Type.SETTINGS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.dit.plu.PoiTempoFullExperiment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
