package X;

import android.view.View;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.hybrid.list.ECHybridListItemType;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.hybridproduct.module.ShopSlcProductCardModule;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0NNw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597250NNw extends C0NOI implements InterfaceC597240NNv {
    public static final C597830NQc s = new C597830NQc();
    public final QUIManager r;

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onRelease() throws JSONException {
        super.onRelease();
        this.r.unbind(ShopSlcProductCardModule.class);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onUnbind() throws JSONException {
        super.onUnbind();
        this.r.unbind(ShopSlcProductCardModule.class);
    }

    @Override // X.C0NOI
    public final void l2(Object obj, String itemId) throws JSONException {
        ECHybridListAdapter adapter;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        C597210NNs c597210NNs = C597200NNr.W;
        if (!(obj instanceof C597200NNr)) {
            if (!(obj instanceof C604900NhF)) {
                obj = null;
            }
            C604900NhF c604900NhF = (C604900NhF) obj;
            if (c604900NhF == null) {
                obj = null;
            } else {
                c597210NNs.getClass();
                obj = C597210NNs.LIZ(c604900NhF);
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
                if ((adapter2 != null && adapter2.getItemViewType(i2) == ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD.getType()) || ((adapter = getAdapter()) != null && adapter.getItemViewType(i2) == ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_SINGLE.getType())) {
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
        this.r.bind(ShopSlcProductCardModule.class, storeV2ProductItemVO);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C597250NNw(QUIManager uiManager, View itemView, ECStoreViewModel storeViewModel) {
        super(itemView, storeViewModel);
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        this.r = uiManager;
    }
}
