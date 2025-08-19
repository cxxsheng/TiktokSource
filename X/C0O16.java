package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.constant.RefreshState;

/* renamed from: X.0O16, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0O16 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RefreshState.values().length];
        try {
            iArr[RefreshState.PullDownCanceled.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.pla14.v.vie.PlaybackRefreshHeader$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshState.RefreshFinish.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mix1.pla14.v.vie.PlaybackRefreshHeader$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshState.ReleaseToRefresh.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.mix1.pla14.v.vie.PlaybackRefreshHeader$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
