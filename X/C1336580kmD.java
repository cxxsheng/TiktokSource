package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.music.viewmodel.MusicDetailCollectBubbleDismissEvent;

/* renamed from: X.0kmD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1336580kmD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MusicDetailCollectBubbleDismissEvent.values().length];
        try {
            iArr[MusicDetailCollectBubbleDismissEvent.Uncollected.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.v2.pre.MusicDetailTitlePresenter$bindTitleCollect$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicDetailCollectBubbleDismissEvent.Scroll.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mu.v2.pre.MusicDetailTitlePresenter$bindTitleCollect$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicDetailCollectBubbleDismissEvent.Pause.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.mu.v2.pre.MusicDetailTitlePresenter$bindTitleCollect$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
