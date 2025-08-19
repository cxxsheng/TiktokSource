package X;

import com.bytedance.android.livesdkapi.gamestickerv2.config.ComponentMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1HOb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public /* synthetic */ class C2361141HOb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ComponentMode.values().length];
        try {
            iArr[ComponentMode.H5.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.gamestickerv2.componentv2.GameStickerComponentFactoryV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ComponentMode.BATTLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.gamestickerv2.componentv2.GameStickerComponentFactoryV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ComponentMode.LYNX.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.gamestickerv2.componentv2.GameStickerComponentFactoryV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ComponentMode.TEMPLATE_01.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.ch.gamestickerv2.componentv2.GameStickerComponentFactoryV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
