package X;

import android.view.View;
import com.bytedance.android.shopping.store.hybridproduct.module.ECShopRecommendDividerLineModule;
import com.bytedance.android.shopping.store.repository.dto.DividingLineDTO;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NQC, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NQC extends C0NOI {
    public static final C0NQS s = new Object() { // from class: X.0NQS
    };
    public final QUIManager r;

    @Override // X.C0NOI
    public final void l2(Object obj, String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        C597960NQp c597960NQp = C597950NQo.c;
        if (!(obj instanceof C597950NQo)) {
            if (!(obj instanceof DividingLineDTO)) {
                obj = null;
            }
            DividingLineDTO dividingLineDTO = (DividingLineDTO) obj;
            if (dividingLineDTO == null) {
                obj = null;
            } else {
                c597960NQp.getClass();
                obj = C597960NQp.LIZ(dividingLineDTO);
            }
        }
        C597950NQo c597950NQo = (C597950NQo) obj;
        if (c597950NQo == null) {
            return;
        }
        this.r.bind(ECShopRecommendDividerLineModule.class, c597950NQo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NQC(QUIManager uiManager, View itemView, ECStoreViewModel storeViewModel) {
        super(itemView, storeViewModel);
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        this.r = uiManager;
    }
}
