package X;

import com.bytedance.android.ec.window.base.shopping.paging.WindowLoadStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0NNY, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0NNY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[WindowLoadStatus.values().length];
        try {
            iArr[WindowLoadStatus.Initialize.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hom.pre.ECWindowDialogStyleRootPresenter$initStatusView$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WindowLoadStatus.InitializeSuccess.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.wi.sho1.hom.pre.ECWindowDialogStyleRootPresenter$initStatusView$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WindowLoadStatus.InitializeError.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.wi.sho1.hom.pre.ECWindowDialogStyleRootPresenter$initStatusView$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
