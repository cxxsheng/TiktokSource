package X;

import com.bytedance.android.livesdkapi.gamestickerv2.config.LogEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1AAp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2179281AAp {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LogEvent.values().length];
        try {
            iArr[LogEvent.CG_INTERACTION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.gamestickerv2.GameStickerTeaLoggerV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LogEvent.GAME_RECORD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.gamestickerv2.GameStickerTeaLoggerV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
