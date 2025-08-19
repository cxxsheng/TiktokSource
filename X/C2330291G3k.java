package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.videoshop.log.VideoTraceState;

/* renamed from: X.1G3k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public /* synthetic */ class C2330291G3k {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoTraceState.values().length];
        LIZ = iArr;
        try {
            iArr[VideoTraceState.CONTROLLER_PLAY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.videoshop.log.VideoTracer$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[VideoTraceState.CONTROLLER_ON_RENDER_START.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.videoshop.log.VideoTracer$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
