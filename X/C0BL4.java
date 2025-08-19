package X;

import com.bytedance.bdp.app.interactgame.biz.control.InteractControlViewManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0BL4, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0BL4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InteractControlViewManager.DialogType.values().length];
        try {
            iArr[InteractControlViewManager.DialogType.LOGIN_GUIDE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.con7.InteractControlViewService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InteractControlViewManager.DialogType.CERTIFICATE_GUIDE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.int4.biz.con7.InteractControlViewService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InteractControlViewManager.DialogType.ANTI_ADDICTION.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.ap.int4.biz.con7.InteractControlViewService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
