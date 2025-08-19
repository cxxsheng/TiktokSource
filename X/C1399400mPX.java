package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.o.oseekbar.view.SeekBarState;

/* renamed from: X.0mPX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1399400mPX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SeekBarState.State.values().length];
        try {
            iArr[SeekBarState.State.DRAGGING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.inn1.pre.PinchJXLinearSeekBarPresenter$chapterDrawer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SeekBarState.State.ACTIVE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pin.inn1.pre.PinchJXLinearSeekBarPresenter$chapterDrawer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
