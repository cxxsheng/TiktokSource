package X;

import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0NTy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C598830NTy {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[WindowLayoutTypes.values().length];
        try {
            iArr[WindowLayoutTypes.RECYCLER_VIEW_ITEM_SINGLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.sea.rec8.hol.WindowRecommendedResultHolder$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
