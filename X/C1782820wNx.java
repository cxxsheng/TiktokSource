package X;

import com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wNx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1782820wNx {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[IRegulusApiService.FeatureDimension.values().length];
        try {
            iArr[IRegulusApiService.FeatureDimension.SDK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bu.regulus.abi.RegulusFeatureManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IRegulusApiService.FeatureDimension.MP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.bu.regulus.abi.RegulusFeatureManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IRegulusApiService.FeatureDimension.PAGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.ap.m.bu.regulus.abi.RegulusFeatureManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[IRegulusApiService.RegulusFeature.values().length];
        try {
            iArr2[IRegulusApiService.RegulusFeature.SECURITY_DATA.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.bd.ap.m.bu.regulus.abi.RegulusFeatureManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[IRegulusApiService.RegulusFeature.SECURITY_BACKEND_FEATURES.ordinal()] = 2;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.bd.ap.m.bu.regulus.abi.RegulusFeatureManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[IRegulusApiService.RegulusFeature.SECURITY_SCENE_LIST.ordinal()] = 3;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.bd.ap.m.bu.regulus.abi.RegulusFeatureManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[IRegulusApiService.RegulusFeature.TT_SET_CLIPBOARD_DATA.ordinal()] = 4;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.bd.ap.m.bu.regulus.abi.RegulusFeatureManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[IRegulusApiService.RegulusFeature.MP_CATEGORY.ordinal()] = 5;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.bd.ap.m.bu.regulus.abi.RegulusFeatureManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[IRegulusApiService.RegulusFeature.PAGE_TEXT.ordinal()] = 6;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.bd.ap.m.bu.regulus.abi.RegulusFeatureManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[IRegulusApiService.RegulusFeature.CHAPTER_TITLE.ordinal()] = 7;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.bd.ap.m.bu.regulus.abi.RegulusFeatureManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[IRegulusApiService.RegulusFeature.CHAPTER_CONTENT.ordinal()] = 8;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.bd.ap.m.bu.regulus.abi.RegulusFeatureManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
