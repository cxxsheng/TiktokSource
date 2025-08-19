package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParams;

/* renamed from: X.0Rqz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C712860Rqz {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FilterParams.AdjustmentTrackType.values().length];
        try {
            iArr[FilterParams.AdjustmentTrackType.ISOLATE_TRACK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ba.pac.man.ope19.adjustment.SwitchTrackAdjustmentUpdateOperation$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FilterParams.AdjustmentTrackType.MAIN_TRACK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.ba.pac.man.ope19.adjustment.SwitchTrackAdjustmentUpdateOperation$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
