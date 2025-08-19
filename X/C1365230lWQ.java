package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.gamegift.FloatBallEvent;

/* renamed from: X.0lWQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1365230lWQ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FloatBallEvent.values().length];
        try {
            iArr[FloatBallEvent.CLICK_ICON.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.gam26.GameGiftNewServiceImpl$onFloatBallCallBack$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatBallEvent.CLICK_BACK_ARROW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.bu.gam26.GameGiftNewServiceImpl$onFloatBallCallBack$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatBallEvent.ATTACH_TO_EDGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.mi.me.m.bu.gam26.GameGiftNewServiceImpl$onFloatBallCallBack$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatBallEvent.MOVE_END.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.mi.me.m.bu.gam26.GameGiftNewServiceImpl$onFloatBallCallBack$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatBallEvent.COUNTDOWN_OVER.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.mi.me.m.bu.gam26.GameGiftNewServiceImpl$onFloatBallCallBack$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
