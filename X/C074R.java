package X;

import com.bytedance.android.livesdk.chatroom.vs_base.session.video.ReplayVideoMetrics;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.074R, reason: invalid class name */
/* loaded from: classes34.dex */
public /* synthetic */ class C074R {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ReplayVideoMetrics.Behavior.values().length];
        try {
            iArr[ReplayVideoMetrics.Behavior.BACKGROUND.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_.ses.vi.ReplayVideoMetrics$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ReplayVideoMetrics.Behavior.RESET.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.vs_.ses.vi.ReplayVideoMetrics$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
