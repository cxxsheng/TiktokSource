package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.entities.VEPreviewSettings;

/* renamed from: X.0vqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1762210vqi {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;
    public static final /* synthetic */ int[] LIZLLL;

    static {
        int[] iArr = new int[VEDisplaySettings.VEDisplayFitMode.values().length];
        try {
            iArr[VEDisplaySettings.VEDisplayFitMode.SCALE_MODE_CENTER_CROP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.cam5.cam1.rec1.SettingsUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VEDisplaySettings.VEDisplayFitMode.SCALE_MODE_CENTER_INSIDE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cre.cam5.cam1.rec1.SettingsUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VEDisplaySettings.VEDisplayFitMode.SCALE_MODE_FIT_FULL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.cre.cam5.cam1.rec1.SettingsUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VEDisplaySettings.VEDisplayFitMode.SCALE_MODE_USER_DEF.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.cre.cam5.cam1.rec1.SettingsUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[VEDisplaySettings.VEDisPlayEffect.values().length];
        try {
            iArr2[VEDisplaySettings.VEDisPlayEffect.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.cre.cam5.cam1.rec1.SettingsUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[VEDisplaySettings.VEDisPlayEffect.GAUSSIAN_BLUR.ordinal()] = 2;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.cre.cam5.cam1.rec1.SettingsUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
        int[] iArr3 = new int[VEPreviewSettings.VEPreviewFitMode.values().length];
        try {
            iArr3[VEPreviewSettings.VEPreviewFitMode.SCALE_MODE_CENTER_CROP.ordinal()] = 1;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.cre.cam5.cam1.rec1.SettingsUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[VEPreviewSettings.VEPreviewFitMode.SCALE_MODE_CENTER_INSIDE.ordinal()] = 2;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.cre.cam5.cam1.rec1.SettingsUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[VEPreviewSettings.VEPreviewFitMode.SCALE_MODE_FIT_FULL.ordinal()] = 3;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.cre.cam5.cam1.rec1.SettingsUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[VEPreviewSettings.VEPreviewFitMode.SCALE_MODE_USER_DEF.ordinal()] = 4;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.cre.cam5.cam1.rec1.SettingsUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZJ = iArr3;
        int[] iArr4 = new int[VEPreviewSettings.VEPreviewEffect.values().length];
        try {
            iArr4[VEPreviewSettings.VEPreviewEffect.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.cre.cam5.cam1.rec1.SettingsUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[VEPreviewSettings.VEPreviewEffect.GAUSSIAN_BLUR.ordinal()] = 2;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.b.cre.cam5.cam1.rec1.SettingsUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZLLL = iArr4;
    }
}
