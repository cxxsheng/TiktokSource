package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.enterprise.servicerating.LoadType;

/* renamed from: X.0G9V, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0G9V {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LoadType.values().length];
        try {
            iArr[LoadType.REFRESH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.ser8.ServiceRatingViewModel$ExceptionHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadType.LOAD_MORE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.en.ser8.ServiceRatingViewModel$ExceptionHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
