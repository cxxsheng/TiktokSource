package X;

import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.ReplayBarrageSettingFont;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.076X, reason: invalid class name */
/* loaded from: classes34.dex */
public /* synthetic */ class C076X {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ReplayBarrageSettingFont.values().length];
        LIZ = iArr;
        try {
            iArr[ReplayBarrageSettingFont.LARGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.ReplayDanmakuWidget$9", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ReplayBarrageSettingFont.BIG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.rep2.int13.dan.ReplayDanmakuWidget$9", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ReplayBarrageSettingFont.MID.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.rep2.int13.dan.ReplayDanmakuWidget$9", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ReplayBarrageSettingFont.SMALL.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.ch.rep2.int13.dan.ReplayDanmakuWidget$9", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
