package X;

import com.bytedance.android.xr.business.preview.AvCallPreviewConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xOr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1821820xOr {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AvCallPreviewConfig.AvPreviewRegion.values().length];
        try {
            iArr[AvCallPreviewConfig.AvPreviewRegion.REGION_ONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.v.XrRegionDetectScaleViewListener$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AvCallPreviewConfig.AvPreviewRegion.REGION_FOUR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.fus.v.XrRegionDetectScaleViewListener$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AvCallPreviewConfig.AvPreviewRegion.REGION_TWO.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.x.fus.v.XrRegionDetectScaleViewListener$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AvCallPreviewConfig.AvPreviewRegion.REGION_THREE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.x.fus.v.XrRegionDetectScaleViewListener$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
