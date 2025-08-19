package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.proto.MessageType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.14fl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public /* synthetic */ class C20365814fl {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MessageType.values().length];
        LIZ = iArr;
        try {
            iArr[MessageType.MESSAGE_TYPE_NOT_USED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_COMMAND.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_UPDATE_MESSAGE_EXT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_CONVERSATION_DESTROY.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_MODE_CHANGE.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_UPDATE_MESSAGE_PROPERTY.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_VOIP_SINGLE_CHAT_STATUS_COMMAND.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_BLOCK_COMMAND.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_MARK_COMMAND.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_SEND_FAILED_RESP.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_NOTIFY_STRANGER.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_NOTIFY_VOIP_COMMAND.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_NOTIFY_TOGETHER_END_COMMAND.ordinal()] = 13;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_ROLLBACK.ordinal()] = 14;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_NOTIFY_VOIP_UPDATE_COMMAND.ordinal()] = 15;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_RECALL_MSG_COMMAND.ordinal()] = 16;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_NOTIFY_SPRING_TASK_CHANGE_COMMAND.ordinal()] = 17;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_NOTIFY_SPRING_PLAY_CHANGE_COMMAND.ordinal()] = 18;
        } catch (NoSuchFieldError e18) {
            CatcherTrace.reportThrowable(e18, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_IM_SYNC.ordinal()] = 19;
        } catch (NoSuchFieldError e19) {
            CatcherTrace.reportThrowable(e19, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_IM_SYNC_COMMAND.ordinal()] = 20;
        } catch (NoSuchFieldError e20) {
            CatcherTrace.reportThrowable(e20, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_NOTIFY_THREAD_TOTAL_BADGE_COUNT_COMMAND.ordinal()] = 21;
        } catch (NoSuchFieldError e21) {
            CatcherTrace.reportThrowable(e21, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_PUSH_INCENTIVE_CHAT_DATA.ordinal()] = 22;
        } catch (NoSuchFieldError e22) {
            CatcherTrace.reportThrowable(e22, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_BIZ_COMMAND.ordinal()] = 23;
        } catch (NoSuchFieldError e23) {
            CatcherTrace.reportThrowable(e23, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_NOTIFY_THREAD_SUBSCRIBE_STATUS.ordinal()] = 24;
        } catch (NoSuchFieldError e24) {
            CatcherTrace.reportThrowable(e24, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_VISIBLE_MESSAGE_COMMAND.ordinal()] = 25;
        } catch (NoSuchFieldError e25) {
            CatcherTrace.reportThrowable(e25, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_NOTIFY_RESTORE_MESSAGE.ordinal()] = 26;
        } catch (NoSuchFieldError e26) {
            CatcherTrace.reportThrowable(e26, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.MESSAGE_TYPE_UPDATE_MIN_INDEX.ordinal()] = 27;
        } catch (NoSuchFieldError e27) {
            CatcherTrace.reportThrowable(e27, "c.b.i.co.in.ut.MessageUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
