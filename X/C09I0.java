package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState;

/* renamed from: X.09I0, reason: invalid class name */
/* loaded from: classes45.dex */
public /* synthetic */ class C09I0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PageState.values().length];
        try {
            iArr[PageState.Success.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.dy.pre.TheaterDynamicPageListLoadPresenter$onBind$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PageState.Error.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lv.th.dy.pre.TheaterDynamicPageListLoadPresenter$onBind$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PageState.Empty.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.lv.th.dy.pre.TheaterDynamicPageListLoadPresenter$onBind$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
