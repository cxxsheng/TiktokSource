package X;

import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0X50, reason: invalid class name */
/* loaded from: classes14.dex */
public /* synthetic */ class C0X50 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GameOrientation.values().length];
        try {
            iArr[GameOrientation.PORTRAIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.pro6.CGOrientationProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
