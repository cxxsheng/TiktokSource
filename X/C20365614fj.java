package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.proto.ActionType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.14fj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public /* synthetic */ class C20365614fj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ActionType.values().length];
        try {
            iArr[ActionType.CONV_TOP_MSG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.not2.ut.CommandMessageCompensateUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionType.FAVORITE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.i.co.in.lin.ha.not2.ut.CommandMessageCompensateUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionType.UNREAD.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.i.co.in.lin.ha.not2.ut.CommandMessageCompensateUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionType.PIN.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.i.co.in.lin.ha.not2.ut.CommandMessageCompensateUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionType.UNKNOWN_ACTION.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.i.co.in.lin.ha.not2.ut.CommandMessageCompensateUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
