package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.teen.smartscan.NoResultStage;

/* renamed from: X.0RM5, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0RM5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NoResultStage.values().length];
        try {
            iArr[NoResultStage.BEFORE_LAST_TIME.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.sma34.TeenSmartScanScene$initObserver$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NoResultStage.LAST_TIME.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.te.sma34.TeenSmartScanScene$initObserver$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
