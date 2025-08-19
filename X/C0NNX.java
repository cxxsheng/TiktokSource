package X;

import com.bytedance.android.ec.window.base.shopping.paging.WindowLoadStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0NNX, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0NNX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[WindowLoadStatus.values().length];
        try {
            iArr[WindowLoadStatus.Initialize.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.sea.pre.WindowSearchStatusPresenter$initOptStatusView$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WindowLoadStatus.InitializeSuccess.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.wi.sho1.sea.pre.WindowSearchStatusPresenter$initOptStatusView$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WindowLoadStatus.InitializeError.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.wi.sho1.sea.pre.WindowSearchStatusPresenter$initOptStatusView$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WindowLoadStatus.InitializeEmpty.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.wi.sho1.sea.pre.WindowSearchStatusPresenter$initOptStatusView$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
