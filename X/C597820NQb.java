package X;

import android.view.View;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.hybrid.list.ECHybridListItemType;
import com.bytedance.android.ec.store.repository.vo.ShopSlcProductItemV2;
import com.bytedance.android.shopping.store.hybridproduct.module.ShopSlcProductCardModuleV2;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.0NQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597820NQb extends C0NOI implements InterfaceC597240NNv {
    public static final C597840NQd v = new C597840NQd();
    public final QUIManager r;
    public final ECStoreViewModel s;

    /* renamed from: t, reason: collision with root package name */
    public int f1842t;
    public int u;

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onRelease() throws JSONException {
        super.onRelease();
        this.r.unbind(ShopSlcProductCardModuleV2.class);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onUnbind() throws JSONException {
        super.onUnbind();
        this.r.unbind(ShopSlcProductCardModuleV2.class);
    }

    @Override // X.C0NOI
    public final void l2(Object obj, String itemId) {
        ECHybridListAdapter adapter;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        ECShopABSettings.LIZ.getClass();
        if (ECShopABSettings.LJIIL() != 4 && ECShopABSettings.LJIIL() != 100) {
            C604720Ngx c604720Ngx = ShopSlcProductItemV2.v;
            if (!(obj instanceof ShopSlcProductItemV2)) {
                if (!(obj instanceof String)) {
                    obj = null;
                }
                String str = (String) obj;
                if (str == null) {
                    obj = null;
                } else {
                    c604720Ngx.getClass();
                    obj = C604720Ngx.LIZ(str, null);
                }
            }
            ShopSlcProductItemV2 shopSlcProductItemV2 = (ShopSlcProductItemV2) obj;
            if (shopSlcProductItemV2 == null) {
                return;
            }
            shopSlcProductItemV2.g = getAdapterPosition();
            int adapterPosition = getAdapterPosition();
            int i = 0;
            if (adapterPosition >= 0) {
                int i2 = 0;
                i = 0;
                while (true) {
                    ECHybridListAdapter adapter2 = getAdapter();
                    if ((adapter2 != null && adapter2.getItemViewType(i2) == ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_NEW.getType()) || ((adapter = getAdapter()) != null && adapter.getItemViewType(i2) == ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_SINGLE_NEW.getType())) {
                        i++;
                    }
                    if (i2 == adapterPosition) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            shopSlcProductItemV2.h = i - 1;
            this.r.bind(ShopSlcProductCardModuleV2.class, shopSlcProductItemV2);
            return;
        }
        C604720Ngx c604720Ngx2 = ShopSlcProductItemV2.v;
        if (!(obj instanceof ShopSlcProductItemV2)) {
            if (!(obj instanceof String)) {
                obj = null;
            }
            String str2 = (String) obj;
            if (str2 == null) {
                obj = null;
            } else {
                c604720Ngx2.getClass();
                obj = C604720Ngx.LIZ(str2, null);
            }
        }
        ShopSlcProductItemV2 shopSlcProductItemV22 = (ShopSlcProductItemV2) obj;
        if (shopSlcProductItemV22 == null) {
            return;
        }
        shopSlcProductItemV22.g = getAdapterPosition();
        this.u++;
        this.f1842t++;
        ALambdaS898S0100000_14 aLambdaS898S0100000_14 = new ALambdaS898S0100000_14(this, 321);
        if (this.s.R && this.u > 1) {
            TimonTransmit.android_view_View_post(this.itemView, new RunnableC597850NQe(this, aLambdaS898S0100000_14, shopSlcProductItemV22));
        } else {
            aLambdaS898S0100000_14.invoke(shopSlcProductItemV22);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C597820NQb(QUIManager uiManager, View itemView, ECStoreViewModel storeViewModel) {
        super(itemView, storeViewModel);
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        this.r = uiManager;
        this.s = storeViewModel;
    }
}
