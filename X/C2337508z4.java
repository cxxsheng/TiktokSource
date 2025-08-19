package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.longvideo.presenter.LongVideoGesturePresenter;

/* renamed from: X.08z4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public /* synthetic */ class C2337508z4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LongVideoGesturePresenter.ScrollMode.values().length];
        try {
            iArr[LongVideoGesturePresenter.ScrollMode.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon10.pre.LongVideoGesturePresenter$listener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongVideoGesturePresenter.ScrollMode.SELECT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lon10.pre.LongVideoGesturePresenter$listener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
