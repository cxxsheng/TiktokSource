package X;

import com.bytedance.android.shopping.orderlist.list.container.OrderListRequestType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0E0z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public /* synthetic */ class C361980E0z {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OrderListRequestType.values().length];
        try {
            iArr[OrderListRequestType.FIRST_REQUEST.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.com.mon.ske.OrderCommonSkeletonMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OrderListRequestType.CLICK_TAB_REQUEST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.ord1.com.mon.ske.OrderCommonSkeletonMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OrderListRequestType.SIDE_SLIP_TAB_REQUEST.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.sh.ord1.com.mon.ske.OrderCommonSkeletonMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
