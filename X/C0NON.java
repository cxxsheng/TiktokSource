package X;

import android.view.View;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.hybrid.list.ECHybridListItemType;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.hybridproduct.module.ECShopGuessLikeCardModule;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NON, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NON extends C0NOI implements InterfaceC597240NNv {
    public static final C0NOO s = new C0NOO();
    public final QUIManager r;

    @Override // X.C0NOI
    public final void l2(Object obj, String itemId) {
        ECHybridListAdapter adapter;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        C604890NhE c604890NhE = StoreV2ProductItemVO.R;
        if (!(obj instanceof StoreV2ProductItemVO)) {
            if (!(obj instanceof C604900NhF)) {
                obj = null;
            }
            C604900NhF c604900NhF = (C604900NhF) obj;
            if (c604900NhF == null) {
                obj = null;
            } else {
                c604890NhE.getClass();
                obj = C604890NhE.LIZIZ(c604900NhF);
            }
        }
        StoreV2ProductItemVO storeV2ProductItemVO = (StoreV2ProductItemVO) obj;
        if (storeV2ProductItemVO == null) {
            return;
        }
        storeV2ProductItemVO.w = getAdapterPosition();
        int adapterPosition = getAdapterPosition();
        int i = 0;
        if (adapterPosition >= 0) {
            int i2 = 0;
            i = 0;
            while (true) {
                ECHybridListAdapter adapter2 = getAdapter();
                if ((adapter2 != null && adapter2.getItemViewType(i2) == ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_GUESS_LIKE.getType()) || ((adapter = getAdapter()) != null && adapter.getItemViewType(i2) == ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_GUESS_LIKE_SINGLE.getType())) {
                    i++;
                }
                if (i2 == adapterPosition) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        storeV2ProductItemVO.x = i - 1;
        this.r.bind(ECShopGuessLikeCardModule.class, storeV2ProductItemVO);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NON(QUIManager uiManager, View itemView, ECStoreViewModel storeViewModel) {
        super(itemView, storeViewModel);
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        this.r = uiManager;
    }
}
