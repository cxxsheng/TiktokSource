package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchPageStatus;

/* renamed from: X.0Gdz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C424520Gdz {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InspireSearchPageStatus.values().length];
        try {
            iArr[InspireSearchPageStatus.SEARCH_MIDDLE_PAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.ins1.sea.InspireSearchScene$initObservers$6$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InspireSearchPageStatus.SEARCH_LOADING_PAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.rec1.ins1.sea.InspireSearchScene$initObservers$6$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InspireSearchPageStatus.SEARCH_RESULT_PAGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.ga.rec1.ins1.sea.InspireSearchScene$initObservers$6$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
