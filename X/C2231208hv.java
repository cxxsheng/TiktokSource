package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.o.oseekbar.viewmodel.OSeekbarTrackEvent;

/* renamed from: X.08hv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public /* synthetic */ class C2231208hv {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OSeekbarTrackEvent.values().length];
        try {
            iArr[OSeekbarTrackEvent.START_TOUCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon11.highlights.OSeekBarHighlightTitlePresenter$trackingTouchObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OSeekbarTrackEvent.END_TOUCH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lon11.highlights.OSeekBarHighlightTitlePresenter$trackingTouchObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
