package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.widget.divider.DividerViewModel;

/* renamed from: X.07L3, reason: invalid class name */
/* loaded from: classes34.dex */
public /* synthetic */ class C07L3 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DividerViewModel.Orientation.values().length];
        LIZ = iArr;
        try {
            iArr[DividerViewModel.Orientation.VERTICAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.w.DividerView$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[DividerViewModel.Orientation.HORIZONTAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ba.w.DividerView$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
