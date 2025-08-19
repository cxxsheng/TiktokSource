package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.context.RefreshStatus;

/* renamed from: X.0MDZ, reason: invalid class name */
/* loaded from: classes6.dex */
public /* synthetic */ class C0MDZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RefreshStatus.values().length];
        try {
            iArr[RefreshStatus.RefreshSuccess.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.han.f.c2.pre.PageReportPresenter$observeStatus$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshStatus.RefreshFailed.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.han.f.c2.pre.PageReportPresenter$observeStatus$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
