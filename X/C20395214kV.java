package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.14kV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public /* synthetic */ class C20395214kV {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IMCMD.values().length];
        LIZ = iArr;
        try {
            iArr[IMCMD.BATCH_GAT_CONVERSATION_PARTICIPANTS_READINDEX.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.CONVERSATION_PARTICIPANTS_LIST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.CREATE_CONVERSATION_V2.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.DELETE_ALL_STRANGER_CONVERSATIONS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.GET_CONVERSATION_INFO_LIST_V2.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.GET_CONVERSATION_INFO_V2.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.GET_MESSAGES_BY_CONVERSATION.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.GET_MESSAGE_BY_INIT.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.GET_CONVERSATIONS_CHECKINFO_V2.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.GET_MESSAGE_INFO_BY_INDEX_V2_RANGE.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.GET_STRANGER_MESSAGES_IN_CONVERSATION.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.GET_USER_CONVERSATION_LIST.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.MARK_ALL_STRANGER_CONVERSATIONS_READ.ordinal()] = 13;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.SEND_MESSAGE_P2P.ordinal()] = 14;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.MARK_STRANGER_CONVERSATION_READ.ordinal()] = 15;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.BATCH_UPSERT_CONVERSATION_SETTING_EXT_INFO.ordinal()] = 16;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.GET_CONVERSATION_SPECIFIED_MESSAGE_LIST.ordinal()] = 17;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.MODIFY_MESSAGE_EXT.ordinal()] = 18;
        } catch (NoSuchFieldError e18) {
            CatcherTrace.reportThrowable(e18, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.GET_CONFIGS.ordinal()] = 19;
        } catch (NoSuchFieldError e19) {
            CatcherTrace.reportThrowable(e19, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.GET_RECENT_MESSAGE.ordinal()] = 20;
        } catch (NoSuchFieldError e20) {
            CatcherTrace.reportThrowable(e20, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.UNREAD_COUNT_REPORT.ordinal()] = 21;
        } catch (NoSuchFieldError e21) {
            CatcherTrace.reportThrowable(e21, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.GET_STRANGER_CONVERSATION_LIST.ordinal()] = 22;
        } catch (NoSuchFieldError e22) {
            CatcherTrace.reportThrowable(e22, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.REPORT_CLIENT_METRICS.ordinal()] = 23;
        } catch (NoSuchFieldError e23) {
            CatcherTrace.reportThrowable(e23, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.GET_CONVERSATION_AUDIT_UNREAD.ordinal()] = 24;
        } catch (NoSuchFieldError e24) {
            CatcherTrace.reportThrowable(e24, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.BATCH_GET_CONVERSATION_AUDIT_UNREAD.ordinal()] = 25;
        } catch (NoSuchFieldError e25) {
            CatcherTrace.reportThrowable(e25, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.GET_CONVERSATION_MESSAGES_BY_TIME.ordinal()] = 26;
        } catch (NoSuchFieldError e26) {
            CatcherTrace.reportThrowable(e26, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.IS_CONVS_MEMBER.ordinal()] = 27;
        } catch (NoSuchFieldError e27) {
            CatcherTrace.reportThrowable(e27, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.PULL_MARK_MESSAGE.ordinal()] = 28;
        } catch (NoSuchFieldError e28) {
            CatcherTrace.reportThrowable(e28, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.GET_CONVERSATIONS_CHECKINFO.ordinal()] = 29;
        } catch (NoSuchFieldError e29) {
            CatcherTrace.reportThrowable(e29, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IMCMD.GET_RECENT_STRANGER_MESSAGE.ordinal()] = 30;
        } catch (NoSuchFieldError e30) {
            CatcherTrace.reportThrowable(e30, "c.b.i.co.in.qu.BaseRequestManager$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
