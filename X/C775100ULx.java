package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tc.api.video.IVideoPlayer$PlayStatus;

/* renamed from: X.0ULx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C775100ULx {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IVideoPlayer$PlayStatus.values().length];
        try {
            iArr[IVideoPlayer$PlayStatus.PAUSED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.tc.vi.SimplePlayManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IVideoPlayer$PlayStatus.PLAYING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.tc.vi.SimplePlayManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
