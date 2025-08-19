package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.common.result.LoadStatus;

/* renamed from: X.0glY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1182410glY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LoadStatus.values().length];
        try {
            iArr[LoadStatus.Initialize.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ai.pre.ECAiSearchResultListPresenter$setLoadStatusObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadStatus.InitializeSuccess.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ai.pre.ECAiSearchResultListPresenter$setLoadStatusObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadStatus.InitializeError.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ai.pre.ECAiSearchResultListPresenter$setLoadStatusObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadStatus.InitializeEmpty.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ai.pre.ECAiSearchResultListPresenter$setLoadStatusObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadStatus.LoadMoreIn.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ai.pre.ECAiSearchResultListPresenter$setLoadStatusObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadStatus.LoadMoreError.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.ai.pre.ECAiSearchResultListPresenter$setLoadStatusObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadStatus.LoadMoreEnd.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.ai.pre.ECAiSearchResultListPresenter$setLoadStatusObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadStatus.LoadMoreSuccess.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.ai.pre.ECAiSearchResultListPresenter$setLoadStatusObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadStatus.UserLogin.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.ai.pre.ECAiSearchResultListPresenter$setLoadStatusObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadStatus.RequestFinish.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.ai.pre.ECAiSearchResultListPresenter$setLoadStatusObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
