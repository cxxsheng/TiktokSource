package X;

import com.bytedance.android.shopping.orderlist.list.container.OrderListRequestType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0E0v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public /* synthetic */ class C361940E0v {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OrderListRequestType.values().length];
        try {
            iArr[OrderListRequestType.FIRST_REQUEST.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.lis.con.OrderListRefreshHelper$refreshYataUIWhenSuccess$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OrderListRequestType.PRELOAD_REQUEST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.ord1.lis.con.OrderListRefreshHelper$refreshYataUIWhenSuccess$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OrderListRequestType.NORMAL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.sh.ord1.lis.con.OrderListRefreshHelper$refreshYataUIWhenSuccess$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OrderListRequestType.FIRST_SCREEN_ERROR_RETRY_REQUEST.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.sh.ord1.lis.con.OrderListRefreshHelper$refreshYataUIWhenSuccess$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OrderListRequestType.CHANGE_TAB_ERROR_RETRY_REQUEST.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.sh.ord1.lis.con.OrderListRefreshHelper$refreshYataUIWhenSuccess$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OrderListRequestType.CLICK_TAB_REQUEST.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.sh.ord1.lis.con.OrderListRefreshHelper$refreshYataUIWhenSuccess$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OrderListRequestType.SIDE_SLIP_TAB_REQUEST.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.sh.ord1.lis.con.OrderListRefreshHelper$refreshYataUIWhenSuccess$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OrderListRequestType.HEAD_REQUEST.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.a.sh.ord1.lis.con.OrderListRefreshHelper$refreshYataUIWhenSuccess$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OrderListRequestType.FOOT_REQUEST.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.a.sh.ord1.lis.con.OrderListRefreshHelper$refreshYataUIWhenSuccess$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
