package X;

import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0NMC, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0NMC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LoadStatus.values().length];
        try {
            iArr[LoadStatus.LoadMoreEnd.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.agg.pre.ShopAggregatePageProductFooterItemPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadStatus.LoadMoreIn.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.sto.agg.pre.ShopAggregatePageProductFooterItemPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadStatus.LoadMoreError.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.sh.sto.agg.pre.ShopAggregatePageProductFooterItemPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
