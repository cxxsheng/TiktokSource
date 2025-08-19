package X;

import com.bytedance.android.ec.window.base.shopping.paging.WindowLoadStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0NNW, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0NNW {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[WindowLoadStatus.values().length];
        try {
            iArr[WindowLoadStatus.LoadMoreEnd.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.sea.pre.WindowSearchProductFooterItemPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WindowLoadStatus.LoadMoreIn.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.wi.sho1.sea.pre.WindowSearchProductFooterItemPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WindowLoadStatus.LoadMoreError.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.wi.sho1.sea.pre.WindowSearchProductFooterItemPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
