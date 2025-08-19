package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.tasks.RunMode;

/* renamed from: X.0ULT, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0ULT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RunMode.values().length];
        try {
            iArr[RunMode.PARALLEL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.tas.TaskEngine$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RunMode.SERIAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.tas.TaskEngine$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
