package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.constant.RefreshState;

/* renamed from: X.0O17, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0O17 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RefreshState.values().length];
        try {
            iArr[RefreshState.PullDownToRefresh.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.pa.v.RefreshLoadingView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshState.PullDownCanceled.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ml.vi.pa.v.RefreshLoadingView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
