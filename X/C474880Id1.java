package X;

import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Id1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public /* synthetic */ class C474880Id1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeatureCenterService.Timing.values().length];
        try {
            iArr[FeatureCenterService.Timing.AFTER_LCP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bu.sma12.FeatureCenterServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeatureCenterService.Timing.BEFORE_LEAVE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.bu.sma12.FeatureCenterServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
