package X;

import android.view.View;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.hybridproduct.module.ECShopSortBarAndFilterModule;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NQB, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NQB extends C0NOI {

    /* renamed from: t, reason: collision with root package name */
    public static final C0NQ9 f1840t = new Object() { // from class: X.0NQ9
    };
    public final QUIManager r;
    public final ECShopHybridProductViewModel s;

    @Override // X.C0NOI
    public final void l2(Object obj, String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        C597990NQs c597990NQs = C598000NQt.e;
        if (!(obj instanceof C598000NQt)) {
            if (!(obj instanceof C598010NQu)) {
                obj = null;
            }
            C598010NQu c598010NQu = (C598010NQu) obj;
            if (c598010NQu == null) {
                obj = null;
            } else {
                c597990NQs.getClass();
                obj = C597990NQs.LIZ(c598010NQu);
            }
        }
        C598000NQt c598000NQt = (C598000NQt) obj;
        if (c598000NQt == null) {
            return;
        }
        List<C0NR2> list = c598000NQt.b;
        if (list != null) {
            C602430NdG<C598020NQv> c602430NdG = this.s.A;
            C598020NQv c598020NQv = new C598020NQv();
            c598020NQv.a = list;
            c602430NdG.setValue(c598020NQv);
        }
        this.s.y.setValue(c598000NQt);
        this.s.z.setValue(c598000NQt.a);
        this.r.bind(ECShopSortBarAndFilterModule.class, c598000NQt);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NQB(QUIManager uiManager, View itemView, ECShopHybridProductViewModel viewModel, ECStoreViewModel storeViewModel) {
        super(itemView, storeViewModel);
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        this.r = uiManager;
        this.s = viewModel;
    }
}
