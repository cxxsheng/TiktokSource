package X;

import com.bytedance.alligator.tools.now.camera.shoot.permission.ViewShape;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0DZ3, reason: invalid class name */
/* loaded from: classes53.dex */
public /* synthetic */ class C0DZ3 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ViewShape.values().length];
        try {
            iArr[ViewShape.Circle.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.sho34.per.SystemPermissionComponent$refreshExemptView$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ViewShape.Rectangle.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.all1.t.now.cam1.sho34.per.SystemPermissionComponent$refreshExemptView$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
