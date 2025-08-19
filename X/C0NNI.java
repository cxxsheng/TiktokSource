package X;

import com.bytedance.android.ec.window.base.utils.playable.controller.playcontrol.WindowPlayControlStrategy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0NNI, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0NNI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[WindowPlayControlStrategy.values().length];
        try {
            iArr[WindowPlayControlStrategy.KEEP_LAST.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.ut.pla5.con2.playcontrol.WindowPlayControllerFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WindowPlayControlStrategy.ORDER_FIRST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.wi.ba.ut.pla5.con2.playcontrol.WindowPlayControllerFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WindowPlayControlStrategy.ORDER_FIRST_IMAGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.e.wi.ba.ut.pla5.con2.playcontrol.WindowPlayControllerFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
