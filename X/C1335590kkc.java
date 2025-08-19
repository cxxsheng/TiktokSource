package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailPlayState;

/* renamed from: X.0kkc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1335590kkc {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TrendsDetailPlayState.values().length];
        try {
            iArr[TrendsDetailPlayState.PREPARED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.pre.TrendsDetailHeadPresenter$initMusicPlayerViewModel$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrendsDetailPlayState.START.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.tre.pre.TrendsDetailHeadPresenter$initMusicPlayerViewModel$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrendsDetailPlayState.STOP.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.tre.pre.TrendsDetailHeadPresenter$initMusicPlayerViewModel$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
