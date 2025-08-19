package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0bO0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C975610bO0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RefreshType.values().length];
        try {
            iArr[RefreshType.INIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.REFRESH_FULL_AND_DUAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.UNDERTAKE_AUTO_REFRESH.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.RETRY.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.JSB_TRIGGER_FEED_RESOURCE_SETTING.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.PERSONAL_RECOMMEND_CHANGE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.PULL_DOWN.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.CLICK_BOTTOM_NAV.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.COLLECT.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.POI_ARRIVE.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.CLICK_POI_BUBBLE.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.JSB_TRIGGER_SETTING.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.DIAMOND_UPDATE.ordinal()] = 13;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.LOAD_MORE.ordinal()] = 14;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.CROSS_ENTRANCE_REFRESH_FULLY.ordinal()] = 15;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.CROSS_ENTRANCE_REFRESH_PARTLY.ordinal()] = 16;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.JSB_TRIGGER_FEED.ordinal()] = 17;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.CLICK_FEED_TAB.ordinal()] = 18;
        } catch (NoSuchFieldError e18) {
            CatcherTrace.reportThrowable(e18, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.FEED_CACHE_AFTER.ordinal()] = 19;
        } catch (NoSuchFieldError e19) {
            CatcherTrace.reportThrowable(e19, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.TRIGGER_RESOURCE.ordinal()] = 20;
        } catch (NoSuchFieldError e20) {
            CatcherTrace.reportThrowable(e20, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.JSB_TRIGGER_RESOURCE.ordinal()] = 21;
        } catch (NoSuchFieldError e21) {
            CatcherTrace.reportThrowable(e21, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.JSB_TRIGGER_FEED_SETTING.ordinal()] = 22;
        } catch (NoSuchFieldError e22) {
            CatcherTrace.reportThrowable(e22, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.JSB_TRIGGER_FEED_RESOURCE.ordinal()] = 23;
        } catch (NoSuchFieldError e23) {
            CatcherTrace.reportThrowable(e23, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.JSB_TRIGGER_RESOURCE_SETTING.ordinal()] = 24;
        } catch (NoSuchFieldError e24) {
            CatcherTrace.reportThrowable(e24, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.COUPON_GET_SUCCESS.ordinal()] = 25;
        } catch (NoSuchFieldError e25) {
            CatcherTrace.reportThrowable(e25, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.ORDER_MSG.ordinal()] = 26;
        } catch (NoSuchFieldError e26) {
            CatcherTrace.reportThrowable(e26, "c.b.lo.aw.groupon.con.im.com7.NearbyC2RefreshComponent$refreshConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
