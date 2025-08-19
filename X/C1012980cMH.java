package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM;

/* renamed from: X.0cMH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C1012980cMH {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NearbyFeedCardVM.ResumePauseReason.values().length];
        try {
            iArr[NearbyFeedCardVM.ResumePauseReason.RESUME_BY_SELECT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.nea.car.PoiDetailCardWithLynxModulePresenter$observeVM$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NearbyFeedCardVM.ResumePauseReason.RESUME_BY_OTHERS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.nea.car.PoiDetailCardWithLynxModulePresenter$observeVM$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NearbyFeedCardVM.ResumePauseReason.PAUSE_BY_UNSELECT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.p.nea.car.PoiDetailCardWithLynxModulePresenter$observeVM$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NearbyFeedCardVM.ResumePauseReason.PAUSE_BY_OTHERS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.p.nea.car.PoiDetailCardWithLynxModulePresenter$observeVM$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
