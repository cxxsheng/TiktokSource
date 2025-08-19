package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.experiment.InsertAwemeType;

/* renamed from: X.0UM9, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UM9 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InsertAwemeType.values().length];
        try {
            iArr[InsertAwemeType.GOODS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ex.NearbyShareReflowExperiment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InsertAwemeType.POI.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.ex.NearbyShareReflowExperiment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
