package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.notification.general.view.rips.state.LoadingState;

/* renamed from: X.15AG, reason: invalid class name */
/* loaded from: classes37.dex */
public /* synthetic */ class C15AG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LoadingState.values().length];
        try {
            iArr[LoadingState.ShowLoadMoreLoading.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.gen.v.ri.GeneralNoticeContentUI$observeFields$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadingState.ShowLoadMoreError.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.no.gen.v.ri.GeneralNoticeContentUI$observeFields$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadingState.ShowLoadError.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.no.gen.v.ri.GeneralNoticeContentUI$observeFields$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadingState.NET_ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.no.gen.v.ri.GeneralNoticeContentUI$observeFields$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadingState.LOAD_EMPTY.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.no.gen.v.ri.GeneralNoticeContentUI$observeFields$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadingState.RESET.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.no.gen.v.ri.GeneralNoticeContentUI$observeFields$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
