package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.payment.perf.lynx.LoadType;

/* renamed from: X.0UJS, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UJS {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LoadType.values().length];
        try {
            iArr[LoadType.LOAD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.per1.ly.LynxViewPreloadManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadType.REUSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pay.per1.ly.LynxViewPreloadManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
