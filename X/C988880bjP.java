package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond;

/* renamed from: X.0bjP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C988880bjP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NearbyC2Diamond.DiamondEnterMethod.values().length];
        try {
            iArr[NearbyC2Diamond.DiamondEnterMethod.REFRESH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.dia.c2.NearbyC2Diamond$mDiamondShownStateObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NearbyC2Diamond.DiamondEnterMethod.TAB_SWITCH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bi.dia.c2.NearbyC2Diamond$mDiamondShownStateObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NearbyC2Diamond.DiamondEnterMethod.UNKNOWN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bi.dia.c2.NearbyC2Diamond$mDiamondShownStateObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
