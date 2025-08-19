package X;

import com.bytedance.android.live.gift.GiftType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0sge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1640650sge {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GiftType.values().length];
        try {
            iArr[GiftType.GOLDEN_BEAN_CELL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.sco.se.GiftMessageService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GiftType.FREE_CELL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.gi.pla.co.sco.se.GiftMessageService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GiftType.NORMAL_GIFT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.gi.pla.co.sco.se.GiftMessageService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GiftType.TASK_GIFT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.gi.pla.co.sco.se.GiftMessageService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GiftType.STICKER_GIFT.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.gi.pla.co.sco.se.GiftMessageService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GiftType.GAME.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.li.gi.pla.co.sco.se.GiftMessageService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GiftType.BLIND_BOX.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.li.gi.pla.co.sco.se.GiftMessageService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GiftType.MULTI_INTERACT.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.a.li.gi.pla.co.sco.se.GiftMessageService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GiftType.MEMBER_GIFT.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.a.li.gi.pla.co.sco.se.GiftMessageService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GiftType.MIDDLE_GIFT.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.a.li.gi.pla.co.sco.se.GiftMessageService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GiftType.SPECIAL_GIFT.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.a.li.gi.pla.co.sco.se.GiftMessageService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GiftType.INTERACT_GIFT.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.b.a.li.gi.pla.co.sco.se.GiftMessageService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GiftType.UNKNOWN.ordinal()] = 13;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.b.a.li.gi.pla.co.sco.se.GiftMessageService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
