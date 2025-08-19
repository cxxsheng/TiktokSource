package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.canvas.KryptonPermissionService;

/* renamed from: X.0wMX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1781940wMX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[KryptonPermissionService.PermissionType.values().length];
        try {
            iArr[KryptonPermissionService.PermissionType.CAMERA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.kr.KryptonPermissionServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KryptonPermissionService.PermissionType.RECORD_AUDIO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.kr.KryptonPermissionServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
