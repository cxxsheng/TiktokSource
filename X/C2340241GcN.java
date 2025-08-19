package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.host.growth.ILifeUserGrowthService;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1GcN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public /* synthetic */ class C2340241GcN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ILifeUserGrowthService.SaaSTraceBizTag.values().length];
        try {
            iArr[ILifeUserGrowthService.SaaSTraceBizTag.POI_DETAIL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.hos.gro3.LifeUserGrowthService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILifeUserGrowthService.SaaSTraceBizTag.PRODUCT_DETAIL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.hos.gro3.LifeUserGrowthService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILifeUserGrowthService.SaaSTraceBizTag.LIVE_SHELF.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lo.hos.gro3.LifeUserGrowthService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILifeUserGrowthService.SaaSTraceBizTag.LIVE_EXPLAIN_CARD.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.lo.hos.gro3.LifeUserGrowthService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILifeUserGrowthService.SaaSTraceBizTag.LIVE_SHARE.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.lo.hos.gro3.LifeUserGrowthService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILifeUserGrowthService.SaaSTraceBizTag.LIVE_COLLECT.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.lo.hos.gro3.LifeUserGrowthService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILifeUserGrowthService.SaaSTraceBizTag.LIVE_AUTO_DRAW.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.lo.hos.gro3.LifeUserGrowthService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILifeUserGrowthService.SaaSTraceBizTag.MALL_DIAMOND.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.lo.hos.gro3.LifeUserGrowthService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILifeUserGrowthService.SaaSTraceBizTag.MALL_FEED.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.lo.hos.gro3.LifeUserGrowthService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILifeUserGrowthService.SaaSTraceBizTag.NEARBY_FEED.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.lo.hos.gro3.LifeUserGrowthService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILifeUserGrowthService.SaaSTraceBizTag.MALL_HOME_PAGE.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.lo.hos.gro3.LifeUserGrowthService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
