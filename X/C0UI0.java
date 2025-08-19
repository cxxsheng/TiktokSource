package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.video.channel.event.VideoJumpClickFrom;

/* renamed from: X.0UI0, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UI0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoJumpClickFrom.values().length];
        try {
            iArr[VideoJumpClickFrom.CLICK_FROM_SMALL_WINDOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.ev.VideoJumpComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoJumpClickFrom.CLICK_FROM_NORMAL_VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ml.vi.cha1.ev.VideoJumpComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
