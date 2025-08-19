package X;

import com.bytedance.android.live.broadcastgame.api.xplay.LittleWindowPos;
import com.bytedance.android.live.broadcastgame.api.xplay.LittleWindowStyle;
import com.bytedance.android.livesdk.revenue.broadcast.xplay.RevLittleWindowPos;
import com.bytedance.android.livesdk.revenue.broadcast.xplay.RevLittleWindowStyle;
import com.bytedance.android.livesdk.revenue.broadcast.xplay.RevXplayScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UL0, reason: invalid class name */
/* loaded from: classes13.dex */
public final /* synthetic */ class C0UL0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RevXplayScene.values().length];
        try {
            iArr[RevXplayScene.Video.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.bro.xpl.RevXplayConvertUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RevXplayScene.RevenueLink.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.rev1.bro.xpl.RevXplayConvertUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RevXplayScene.TalkRoom.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.rev1.bro.xpl.RevXplayConvertUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        LittleWindowPos.values();
        try {
            LittleWindowPos.RIGHT.ordinal();
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.rev1.bro.xpl.RevXplayConvertUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LittleWindowPos.LEFT.ordinal();
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.rev1.bro.xpl.RevXplayConvertUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LittleWindowPos.RIGHT_BOTTOM.ordinal();
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.li.rev1.bro.xpl.RevXplayConvertUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LittleWindowPos.TOP.ordinal();
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.li.rev1.bro.xpl.RevXplayConvertUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LittleWindowPos.CUSTOM.ordinal();
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.a.li.rev1.bro.xpl.RevXplayConvertUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        RevLittleWindowPos.values();
        try {
            RevLittleWindowPos.RIGHT.ordinal();
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.a.li.rev1.bro.xpl.RevXplayConvertUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            RevLittleWindowPos.LEFT.ordinal();
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.a.li.rev1.bro.xpl.RevXplayConvertUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            RevLittleWindowPos.RIGHT_BOTTOM.ordinal();
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.a.li.rev1.bro.xpl.RevXplayConvertUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            RevLittleWindowPos.TOP.ordinal();
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.b.a.li.rev1.bro.xpl.RevXplayConvertUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            RevLittleWindowPos.CUSTOM.ordinal();
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.b.a.li.rev1.bro.xpl.RevXplayConvertUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        RevLittleWindowStyle.values();
        try {
            RevLittleWindowStyle.Large.ordinal();
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.b.a.li.rev1.bro.xpl.RevXplayConvertUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            RevLittleWindowStyle.Small.ordinal();
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.b.a.li.rev1.bro.xpl.RevXplayConvertUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LittleWindowStyle.values();
        try {
            LittleWindowStyle.Large.ordinal();
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.b.a.li.rev1.bro.xpl.RevXplayConvertUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LittleWindowStyle.Small.ordinal();
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.b.a.li.rev1.bro.xpl.RevXplayConvertUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
