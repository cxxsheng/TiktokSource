package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.player.seekbar.vm.EPSeekbarTrackEvent;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Wuj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C842580Wuj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EPSeekbarTrackEvent.values().length];
        try {
            iArr[EPSeekbarTrackEvent.START_TOUCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.pl.see.pre.EPFramePreviewPresenter$trackEventInfoObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EPSeekbarTrackEvent.END_TOUCH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.cla.pl.see.pre.EPFramePreviewPresenter$trackEventInfoObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
