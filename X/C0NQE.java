package X;

import android.view.View;
import com.bytedance.android.shopping.store.hybridproduct.module.ECShopEmptyModuleNew;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NQE, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NQE extends C0NOI {
    public static final C0NQP s = new Object() { // from class: X.0NQP
    };
    public final QUIManager r;

    @Override // X.C0NOI
    public final void l2(Object obj, String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        C2347321Gnn c2347321Gnn = C2347341Gnp.l;
        if (!(obj instanceof C2347341Gnp)) {
            if (!(obj instanceof C2347331Gno)) {
                obj = null;
            }
            C2347331Gno c2347331Gno = (C2347331Gno) obj;
            if (c2347331Gno == null) {
                obj = null;
            } else {
                c2347321Gnn.getClass();
                obj = C2347321Gnn.LIZ(c2347331Gno);
            }
        }
        C2347341Gnp c2347341Gnp = (C2347341Gnp) obj;
        if (c2347341Gnp == null) {
            return;
        }
        this.r.bind(ECShopEmptyModuleNew.class, c2347341Gnp);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NQE(QUIManager uiManager, View itemView, ECStoreViewModel storeViewModel) {
        super(itemView, storeViewModel);
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        this.r = uiManager;
    }
}
