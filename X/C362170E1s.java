package X;

import com.bytedance.android.shopping.orderlist.list.widget.headrefresh.OrderListHeadRefreshLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0E1s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public /* synthetic */ class C362170E1s {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OrderListHeadRefreshLayout.MoveState.values().length];
        try {
            iArr[OrderListHeadRefreshLayout.MoveState.V_MOVING_HEAD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.lis.w.headrefresh.OrderListHeadRefreshLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OrderListHeadRefreshLayout.MoveState.V_MOVING_HEAD_UP_OR_CANCEL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.ord1.lis.w.headrefresh.OrderListHeadRefreshLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
