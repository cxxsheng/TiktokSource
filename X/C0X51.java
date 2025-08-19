package X;

import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0X51, reason: invalid class name */
/* loaded from: classes14.dex */
public /* synthetic */ class C0X51 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GameOrientation.values().length];
        try {
            iArr[GameOrientation.PORTRAIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.pro4.CloudGameOrientationProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameOrientation.LANDSCAPE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.g.cl.pro4.CloudGameOrientationProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
