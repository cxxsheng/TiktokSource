package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;

/* renamed from: X.1AYY, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1AYY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RedPacketReceiveActivity.PanelType.values().length];
        try {
            iArr[RedPacketReceiveActivity.PanelType.OPEN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.RedPacketReceiveActivity$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RedPacketReceiveActivity.PanelType.SPECIAL_OPEN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fun.red.RedPacketReceiveActivity$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RedPacketReceiveActivity.PanelType.DETAIL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fun.red.RedPacketReceiveActivity$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RedPacketReceiveActivity.PanelType.OVER_DUE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.fun.red.RedPacketReceiveActivity$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RedPacketReceiveActivity.PanelType.FACE_TO_FACE_OPEN.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.fun.red.RedPacketReceiveActivity$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RedPacketReceiveActivity.PanelType.FACE_TO_FACE_OVER.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.fun.red.RedPacketReceiveActivity$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
