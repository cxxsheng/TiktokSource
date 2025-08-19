package X;

import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0NR0, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0NR0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LayoutTypes.values().length];
        try {
            iArr[LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hyb4.pre.ECShopHorizonSortBarPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.sto.hyb4.pre.ECShopHorizonSortBarPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LayoutTypes.RECYCLER_VIEW_ITEM_CLOTHES_PREVIEW.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.sh.sto.hyb4.pre.ECShopHorizonSortBarPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
