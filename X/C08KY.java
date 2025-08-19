package X;

import com.bytedance.android.shopping.orderlist.common.utils.InflaterPriority;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.08KY, reason: invalid class name */
/* loaded from: classes45.dex */
public /* synthetic */ class C08KY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InflaterPriority.values().length];
        try {
            iArr[InflaterPriority.ORIGIN_ASYNC_CONTEXT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.com.ut.OrderCommonViewUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InflaterPriority.ASYNC_ORIGIN_CONTEXT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.ord1.com.ut.OrderCommonViewUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InflaterPriority.CONTEXT_ORIGIN_ASYNC.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.sh.ord1.com.ut.OrderCommonViewUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
