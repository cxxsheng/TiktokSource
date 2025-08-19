package X;

import com.bytedance.android.ec.store.utils.playable.controller.playcontrol.PlayControlStrategy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0NN1, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0NN1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlayControlStrategy.values().length];
        try {
            iArr[PlayControlStrategy.KEEP_LAST.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.sto.ut.pla5.con2.playcontrol.PlayControllerFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayControlStrategy.ORDER_FIRST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.sto.ut.pla5.con2.playcontrol.PlayControllerFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayControlStrategy.ORDER_FIRST_IMAGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.e.sto.ut.pla5.con2.playcontrol.PlayControllerFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayControlStrategy.ALL_SAME.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.e.sto.ut.pla5.con2.playcontrol.PlayControllerFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
