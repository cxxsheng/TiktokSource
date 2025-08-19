package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteNetworkState;

/* renamed from: X.0FWO, reason: invalid class name */
/* loaded from: classes54.dex */
public /* synthetic */ class C0FWO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RecentDeleteNetworkState.values().length];
        try {
            iArr[RecentDeleteNetworkState.Loading.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.recentdelete.ada.RecentDeleteBoxAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RecentDeleteNetworkState.Error.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.ext.recentdelete.ada.RecentDeleteBoxAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RecentDeleteNetworkState.NoMore.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.ext.recentdelete.ada.RecentDeleteBoxAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
