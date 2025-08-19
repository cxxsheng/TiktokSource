package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;

/* renamed from: X.0Tx1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public /* synthetic */ class C767560Tx1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InfiniWindowsPreviewApi.LoopMode.values().length];
        try {
            iArr[InfiniWindowsPreviewApi.LoopMode.BEATS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.mu.bea6.InfiniSlidesSoftMusicBeatStrategy$previewApiLoopModeChangedObserve$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniWindowsPreviewApi.LoopMode.VIEWPAGER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.mu.bea6.InfiniSlidesSoftMusicBeatStrategy$previewApiLoopModeChangedObserve$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
