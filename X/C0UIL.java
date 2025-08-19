package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.utils.task.LiveExternalState;

/* renamed from: X.0UIL, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UIL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveExternalState.values().length];
        try {
            iArr[LiveExternalState.IDLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.ta.LiveExternalTaskManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
