package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.context.RefreshStatus;

/* renamed from: X.0MDb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public /* synthetic */ class C568960MDb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RefreshStatus.values().length];
        try {
            iArr[RefreshStatus.Refreshing.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hub1.f.com3.MiddlePageMonitorComponent$observeRequestEvents$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshStatus.RefreshSuccess.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.hub1.f.com3.MiddlePageMonitorComponent$observeRequestEvents$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
