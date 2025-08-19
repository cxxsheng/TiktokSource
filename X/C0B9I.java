package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.playpage.queuedialog.PlayQueueCellView;

/* renamed from: X.0B9I, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0B9I {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlayQueueCellView.PlayStatus.values().length];
        try {
            iArr[PlayQueueCellView.PlayStatus.PLAYING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.queuedialog.PlayQueueCellView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayQueueCellView.PlayStatus.PAUSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.pla9.queuedialog.PlayQueueCellView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayQueueCellView.PlayStatus.NO_PLAYING.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ds.pla9.queuedialog.PlayQueueCellView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
