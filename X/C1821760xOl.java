package X;

import com.bytedance.android.xr.business.preview.AvCallPreviewConfig;
import com.bytedance.android.xr.xrsdk_api.business.IAvCallViewController$AvCallPreviewStyle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xOl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1821760xOl {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[IAvCallViewController$AvCallPreviewStyle.values().length];
        try {
            iArr[IAvCallViewController$AvCallPreviewStyle.TRADITIONAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.v.SingleMemberDisplayDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAvCallViewController$AvCallPreviewStyle.AVERAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.fus.v.SingleMemberDisplayDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[AvCallPreviewConfig.AvPreviewRegion.values().length];
        try {
            iArr2[AvCallPreviewConfig.AvPreviewRegion.REGION_TWO.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.x.fus.v.SingleMemberDisplayDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[AvCallPreviewConfig.AvPreviewRegion.REGION_THREE.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.x.fus.v.SingleMemberDisplayDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[AvCallPreviewConfig.AvPreviewRegion.REGION_ONE.ordinal()] = 3;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.x.fus.v.SingleMemberDisplayDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[AvCallPreviewConfig.AvPreviewRegion.REGION_FOUR.ordinal()] = 4;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.x.fus.v.SingleMemberDisplayDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
