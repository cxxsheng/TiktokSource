package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.constant.AS_CAMERA_LENS_FACING;

/* renamed from: X.0Rf4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public /* synthetic */ class C705470Rf4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AS_CAMERA_LENS_FACING.values().length];
        try {
            iArr[AS_CAMERA_LENS_FACING.AS_CAMERA_LENS_BACK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.as.con55.AS_CAMERA_LENS_FACING$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AS_CAMERA_LENS_FACING.AS_CAMERA_LENS_FRONT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.as.con55.AS_CAMERA_LENS_FACING$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AS_CAMERA_LENS_FACING.AS_CAMERA_LENS_WIDE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.as.con55.AS_CAMERA_LENS_FACING$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
