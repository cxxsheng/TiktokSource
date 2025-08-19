package X;

import com.bytedance.android.ui.ec.widget.loading.ECPullRefreshView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.08mZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public /* synthetic */ class C2260008mZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ECPullRefreshView.RefreshState.values().length];
        try {
            iArr[ECPullRefreshView.RefreshState.PULL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ui.e.w.loa5.ECPullRefreshView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ECPullRefreshView.RefreshState.REFRESHING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.ui.e.w.loa5.ECPullRefreshView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
