package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.common.TEDefine$TEPublicFilter;
import com.ss.android.vesdk.gesture.VEGesture;

/* renamed from: X.0vqw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1762350vqw {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[TEDefine$TEPublicFilter.values().length];
        LIZIZ = iArr;
        try {
            iArr[TEDefine$TEPublicFilter.VideoAnimation.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TEDefine$TEPublicFilter.VideoCanvas.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TEDefine$TEPublicFilter.VideoCrop.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TEDefine$TEPublicFilter.Transform.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TEDefine$TEPublicFilter.AmazingEffect.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TEDefine$TEPublicFilter.EmojiSticker.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TEDefine$TEPublicFilter.InfoSticker.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TEDefine$TEPublicFilter.TextSticker.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TEDefine$TEPublicFilter.BrushSticker.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TEDefine$TEPublicFilter.StickerTemplate.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TEDefine$TEPublicFilter.StickerAnimation.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TEDefine$TEPublicFilter.BefEffect.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TEDefine$TEPublicFilter.AudioSpeed.ordinal()] = 13;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TEDefine$TEPublicFilter.AudioVolume.ordinal()] = 14;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TEDefine$TEPublicFilter.Makeup.ordinal()] = 15;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TEDefine$TEPublicFilter.Stream.ordinal()] = 16;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TEDefine$TEPublicFilter.VideoBlur.ordinal()] = 17;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TEDefine$TEPublicFilter.ScriptSticker.ordinal()] = 18;
        } catch (NoSuchFieldError e18) {
            CatcherTrace.reportThrowable(e18, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        int[] iArr2 = new int[VEGesture.EventType.values().length];
        LIZ = iArr2;
        try {
            iArr2[VEGesture.EventType.TOUCH.ordinal()] = 1;
        } catch (NoSuchFieldError e19) {
            CatcherTrace.reportThrowable(e19, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[VEGesture.EventType.TOUCH_LONG.ordinal()] = 2;
        } catch (NoSuchFieldError e20) {
            CatcherTrace.reportThrowable(e20, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[VEGesture.EventType.DB_CLICK.ordinal()] = 3;
        } catch (NoSuchFieldError e21) {
            CatcherTrace.reportThrowable(e21, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[VEGesture.EventType.TOUCH_DOWN.ordinal()] = 4;
        } catch (NoSuchFieldError e22) {
            CatcherTrace.reportThrowable(e22, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[VEGesture.EventType.TOUCH_UP.ordinal()] = 5;
        } catch (NoSuchFieldError e23) {
            CatcherTrace.reportThrowable(e23, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[VEGesture.EventType.PAN.ordinal()] = 6;
        } catch (NoSuchFieldError e24) {
            CatcherTrace.reportThrowable(e24, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[VEGesture.EventType.SCALE.ordinal()] = 7;
        } catch (NoSuchFieldError e25) {
            CatcherTrace.reportThrowable(e25, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[VEGesture.EventType.ROTATE.ordinal()] = 8;
        } catch (NoSuchFieldError e26) {
            CatcherTrace.reportThrowable(e26, "c.s.a.ve.uti.TEBundleFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
