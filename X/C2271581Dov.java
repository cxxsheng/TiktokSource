package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.visionsearch.model.data.Status;

/* renamed from: X.1Dov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public /* synthetic */ class C2271581Dov {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Status.values().length];
        try {
            iArr[Status.Failed.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vis6.mo.rep3.PageFragmentRepo$loadMoreData$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Status.Success.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vis6.mo.rep3.PageFragmentRepo$loadMoreData$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
