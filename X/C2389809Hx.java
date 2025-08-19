package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState;

/* renamed from: X.09Hx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public /* synthetic */ class C2389809Hx {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PageState.values().length];
        try {
            iArr[PageState.Loading.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.dy.pre.PageLoadDynamicUIPresenter$onBind$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PageState.Refresh.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lv.th.dy.pre.PageLoadDynamicUIPresenter$onBind$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PageState.Empty.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.lv.th.dy.pre.PageLoadDynamicUIPresenter$onBind$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PageState.Error.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.lv.th.dy.pre.PageLoadDynamicUIPresenter$onBind$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
