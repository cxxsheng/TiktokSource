package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data.NearbyTabPopupMenuItemType;

/* renamed from: X.0c6J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C1003080c6J {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NearbyTabPopupMenuItemType.values().length];
        try {
            iArr[NearbyTabPopupMenuItemType.TITLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.com.tabmenu.dat.NearbyTabPopupMenuItemBean$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NearbyTabPopupMenuItemType.FEED_STYLE_BTN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bi.com.tabmenu.dat.NearbyTabPopupMenuItemBean$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NearbyTabPopupMenuItemType.LOCATION_CITY_BTN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bi.com.tabmenu.dat.NearbyTabPopupMenuItemBean$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NearbyTabPopupMenuItemType.COMM_CITY_BTN.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.bi.com.tabmenu.dat.NearbyTabPopupMenuItemBean$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NearbyTabPopupMenuItemType.ALL_CITIES_BTN.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.bi.com.tabmenu.dat.NearbyTabPopupMenuItemBean$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
