package X;

import com.bytedance.android.xr.xrsdk_api.business.IAvCallViewController$AvCallPreviewStyle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xOO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1821530xOO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IAvCallViewController$AvCallPreviewStyle.values().length];
        try {
            iArr[IAvCallViewController$AvCallPreviewStyle.TRADITIONAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.v.XrCallingSceneDispatcher$XrMemberPreviewDelegateHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAvCallViewController$AvCallPreviewStyle.TRANSITION.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.fus.v.XrCallingSceneDispatcher$XrMemberPreviewDelegateHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAvCallViewController$AvCallPreviewStyle.AVERAGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.x.fus.v.XrCallingSceneDispatcher$XrMemberPreviewDelegateHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
