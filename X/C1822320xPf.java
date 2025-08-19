package X;

import com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$VideoWindowPreviewRegion;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xPf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1822320xPf {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoWindowPreviewConfig$VideoWindowPreviewRegion.values().length];
        try {
            iArr[VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_ONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.flo1.XrFloatingWindowView$mainHandler$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_FOUR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.flo1.XrFloatingWindowView$mainHandler$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
