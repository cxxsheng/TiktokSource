package X;

import com.bytedance.android.livesdk.player.layout.GameLivePlayerLayoutManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ZOX, reason: invalid class name */
/* loaded from: classes16.dex */
public /* synthetic */ class C0ZOX {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[GameLivePlayerLayoutManager.GameMode.values().length];
        try {
            iArr[GameLivePlayerLayoutManager.GameMode.DISPLAY_RATIO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.lay.GameLivePlayerLayoutManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameLivePlayerLayoutManager.GameMode.SCREEN_PORTRAIT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.pl.lay.GameLivePlayerLayoutManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameLivePlayerLayoutManager.GameMode.PORTRAIT_COMPLETE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.pl.lay.GameLivePlayerLayoutManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameLivePlayerLayoutManager.GameMode.LARGE_PORTRAIT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.pl.lay.GameLivePlayerLayoutManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameLivePlayerLayoutManager.GameMode.DISPLAY_RATIO_FOR_FOLD_LARGE.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.pl.lay.GameLivePlayerLayoutManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameLivePlayerLayoutManager.GameMode.LANDSCAPE_BOTTOM_EXTRA.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.li.pl.lay.GameLivePlayerLayoutManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameLivePlayerLayoutManager.GameMode.FOLD_SCREEN_STICKER_DEFAULT.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.li.pl.lay.GameLivePlayerLayoutManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameLivePlayerLayoutManager.GameMode.HORIZONTAL_FLOW.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.a.li.pl.lay.GameLivePlayerLayoutManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[LiveMode.values().length];
        try {
            iArr2[LiveMode.SCREEN_RECORD.ordinal()] = 1;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.a.li.pl.lay.GameLivePlayerLayoutManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[LiveMode.THIRD_PARTY.ordinal()] = 2;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.a.li.pl.lay.GameLivePlayerLayoutManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
