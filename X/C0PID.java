package X;

import com.bytedance.android.gamecp.host_api.cloudgame.CGDownloadMediaType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0PID, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0PID {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CGDownloadMediaType.values().length];
        try {
            iArr[CGDownloadMediaType.VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.pro6.CGMediaDownloadProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CGDownloadMediaType.IMAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.g.cl.pro6.CGMediaDownloadProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
