package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.proto.ActionType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.14fi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public /* synthetic */ class C20365514fi {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ActionType.values().length];
        LIZ = iArr;
        try {
            iArr[ActionType.CONV_TOP_MSG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.ms.PullMarkMessageHandler$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ActionType.PIN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.i.co.in.lin.ha.ms.PullMarkMessageHandler$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ActionType.UNREAD.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.i.co.in.lin.ha.ms.PullMarkMessageHandler$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ActionType.FAVORITE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.i.co.in.lin.ha.ms.PullMarkMessageHandler$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ActionType.UNKNOWN_ACTION.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.i.co.in.lin.ha.ms.PullMarkMessageHandler$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
