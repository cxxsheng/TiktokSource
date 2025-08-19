package X;

import com.bytedance.android.gamecp.common.model.GameStageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11ij, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C19619811ij {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GameStageType.values().length];
        try {
            iArr[GameStageType.RESERVATION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.pag.roo.ef.AudienceRootPageTrackEffect$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
