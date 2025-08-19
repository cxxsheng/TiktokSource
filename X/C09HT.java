package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState;

/* renamed from: X.09HT, reason: invalid class name */
/* loaded from: classes45.dex */
public /* synthetic */ class C09HT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PageState.values().length];
        try {
            iArr[PageState.Success.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.pre.TheaterTitlePresenter$onBind$5$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
