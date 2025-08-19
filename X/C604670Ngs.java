package X;

import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Ngs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C604670Ngs {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LayoutTypes.values().length];
        try {
            iArr[LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.pro14.pre.agg.ECShopClassificationProductCardGroupPresenter$behavior$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
