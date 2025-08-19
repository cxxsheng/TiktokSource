package X;

import com.bytedance.android.shopping.orderlist.search.container.OrderSearchRequestType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0E0i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public /* synthetic */ class C361810E0i {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OrderSearchRequestType.values().length];
        try {
            iArr[OrderSearchRequestType.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.sea.con.OrderSearchResultRefreshHelper$refreshYataUIWhenSuccess$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OrderSearchRequestType.FIRST_REQUEST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.ord1.sea.con.OrderSearchResultRefreshHelper$refreshYataUIWhenSuccess$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OrderSearchRequestType.FIRST_SCREEN_ERROR_RETRY_REQUEST.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.sh.ord1.sea.con.OrderSearchResultRefreshHelper$refreshYataUIWhenSuccess$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OrderSearchRequestType.FOOT_REQUEST.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.sh.ord1.sea.con.OrderSearchResultRefreshHelper$refreshYataUIWhenSuccess$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
