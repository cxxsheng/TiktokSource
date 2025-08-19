package X;

import com.bytedance.android.xr.xrsdk_api.business.IAvCallViewController$AvCallPreviewStyle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xP7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1821980xP7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IAvCallViewController$AvCallPreviewStyle.values().length];
        try {
            iArr[IAvCallViewController$AvCallPreviewStyle.AVERAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.v.SingleMemberDisplayDelegate$mCallback$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAvCallViewController$AvCallPreviewStyle.TRADITIONAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.fus.v.SingleMemberDisplayDelegate$mCallback$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
