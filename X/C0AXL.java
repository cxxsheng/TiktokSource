package X;

import com.bytedance.android.gamecp.host_api.model.GameStageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0AXL, reason: invalid class name */
/* loaded from: classes51.dex */
public /* synthetic */ class C0AXL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GameStageType.values().length];
        try {
            iArr[GameStageType.RESERVATION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.hos11.mo.GameStageType$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameStageType.DOWNLOAD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.hos11.mo.GameStageType$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
