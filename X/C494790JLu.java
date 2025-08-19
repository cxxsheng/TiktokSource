package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.entity.SubscribeMsgError;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0JLu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public /* synthetic */ class C494790JLu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SubscribeMsgError.values().length];
        try {
            iArr[SubscribeMsgError.TEMPLATE_INVALID.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.SubscribeModule$requestSubscribeMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SubscribeMsgError.TEMPLATE_TYPE_MIXED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.SubscribeModule$requestSubscribeMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SubscribeMsgError.NETWORK_ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.SubscribeModule$requestSubscribeMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SubscribeMsgError.SERVER_ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.SubscribeModule$requestSubscribeMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SubscribeMsgError.AUTH_DENY.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.SubscribeModule$requestSubscribeMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SubscribeMsgError.LOGIN_DENY.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.SubscribeModule$requestSubscribeMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SubscribeMsgError.COUNT_OUT_OF_LIMIT.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.SubscribeModule$requestSubscribeMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SubscribeMsgError.MAIN_SWITCH_OFF.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.SubscribeModule$requestSubscribeMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SubscribeMsgError.TEMPLATES_SWITCHES_ALL_OFF.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.SubscribeModule$requestSubscribeMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SubscribeMsgError.UNSUPPORTED.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.SubscribeModule$requestSubscribeMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SubscribeMsgError.FORBIDDEN.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.SubscribeModule$requestSubscribeMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
