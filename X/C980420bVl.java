package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond;

/* renamed from: X.0bVl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C980420bVl {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NearbyC2Diamond.DiamondRefreshType.values().length];
        try {
            iArr[NearbyC2Diamond.DiamondRefreshType.MANUALLY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.dia.mo.DiamondLifeCycleParams$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NearbyC2Diamond.DiamondRefreshType.AUTO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.aw.groupon.bi.dia.mo.DiamondLifeCycleParams$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
