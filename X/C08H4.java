package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.monitor.FrequencyType;

/* renamed from: X.08H4, reason: invalid class name */
/* loaded from: classes45.dex */
public /* synthetic */ class C08H4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FrequencyType.values().length];
        try {
            iArr[FrequencyType.AT_LEAST_ONCE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mon.CommentDetector$DetectorHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
