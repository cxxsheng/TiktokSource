package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;

/* renamed from: X.0UTq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C777110UTq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SearchAdvanceNetRequestPresenter.ResultType.values().length];
        try {
            iArr[SearchAdvanceNetRequestPresenter.ResultType.GUESS_WORDS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.int7.dy.abi.SearchIntermediateComponentLoadedAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchAdvanceNetRequestPresenter.ResultType.HISTORY_WORD_WITH_LIVE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.int7.dy.abi.SearchIntermediateComponentLoadedAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
