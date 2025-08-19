package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.shopping.store.hybridproduct.module.ShopSlcProductCardModule;
import com.bytedance.android.shopping.store.slicecard.SliceItemType;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597830NQc {
    public static C597250NNw LIZ(Fragment fragment, ViewGroup viewGroup, ECStoreViewModel eCStoreViewModel, LayoutTypes layoutTypes) {
        SlcTemplateViewInfo slcTemplateViewInfoLIZ;
        View view;
        QUIManager qUIManager = new QUIManager();
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        if (layoutTypes == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE) {
            slcTemplateViewInfoLIZ = eCStoreViewModel.sl1().LIZIZ(SliceItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD);
        } else {
            slcTemplateViewInfoLIZ = eCStoreViewModel.sl1().LIZ(SliceItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD);
        }
        if (slcTemplateViewInfoLIZ != null && (view = slcTemplateViewInfoLIZ.getView()) != null) {
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -2));
        }
        ShopSlcProductCardModule shopSlcProductCardModule = new ShopSlcProductCardModule(fragment, frameLayout, eCStoreViewModel, slcTemplateViewInfoLIZ);
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C0NO8.LIZ(qUIManager, shopSlcProductCardModule, context, fragment);
        return new C597250NNw(qUIManager, frameLayout, eCStoreViewModel);
    }
}
