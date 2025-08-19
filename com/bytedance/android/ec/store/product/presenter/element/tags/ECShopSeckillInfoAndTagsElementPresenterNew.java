package com.bytedance.android.ec.store.product.presenter.element.tags;

import X.C0NMO;
import X.C357840Dtj;
import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.product.presenter.baseinf.EventTags;
import com.bytedance.android.ec.store.repository.vo.ECTagContainerDTO;
import com.bytedance.android.ec.store.repository.vo.ECTagListDTO;
import com.bytedance.android.ec.store.repository.vo.ProductCardType;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.view.ECTagListView;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopSeckillInfoAndTagsElementPresenterNew extends ECShopSeckillInfoAndTagsElementPresenter {
    public final Map<String, View.OnLayoutChangeListener> h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopSeckillInfoAndTagsElementPresenterNew(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.h = new LinkedHashMap();
    }

    @Override // com.bytedance.android.ec.store.product.presenter.element.tags.ECShopSeckillInfoAndTagsElementPresenter, X.AbstractC605140Nhd
    public final void LLJL(StoreV2ProductItemVO storeV2ProductItemVO) {
        boolean z;
        ECTagListDTO eCTagListDTO;
        ECTagListDTO eCTagListDTO2;
        ECTagListDTO eCTagListDTO3;
        if (storeV2ProductItemVO != null) {
            ECTagListView eCTagListView = (ECTagListView) getQuery().find(R.id.y7x).view();
            ECTagListView eCTagListView2 = (ECTagListView) C0NMO.LIZ(getQuery().find(R.id.y7p));
            View viewLIZ = C0NMO.LIZ(getQuery().find(R.id.y7y));
            View viewLIZ2 = C0NMO.LIZ(getQuery().find(R.id.store_product_card_extra_info_area));
            Map<String, ECTagListDTO> map = storeV2ProductItemVO.f5325J;
            ECTagListDTO eCTagListDTO4 = null;
            if (map != null) {
                eCTagListDTO4 = map.get("shop_entrance");
            }
            if (eCTagListDTO4 != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                Map<String, ECTagListDTO> map2 = storeV2ProductItemVO.f5325J;
                if (map2 != null && (eCTagListDTO3 = map2.get("product_tags")) != null) {
                    eCTagListView.setVisibility(0);
                    if (eCTagListView2 != null) {
                        eCTagListView2.setVisibility(8);
                    }
                    if (viewLIZ != null) {
                        viewLIZ.setVisibility(8);
                    }
                    if (viewLIZ2 != null) {
                        viewLIZ2.setVisibility(8);
                    }
                    LLJLLL("product_tags", eCTagListDTO3, eCTagListView, storeV2ProductItemVO);
                    return;
                }
                eCTagListView.setVisibility(8);
                LLJLILLLLZIIL(storeV2ProductItemVO);
                return;
            }
            Map<String, ECTagListDTO> map3 = storeV2ProductItemVO.f5325J;
            if (map3 != null && (eCTagListDTO2 = map3.get("product_tags")) != null) {
                if (eCTagListView2 != null) {
                    eCTagListView2.setVisibility(0);
                }
                if (viewLIZ != null) {
                    viewLIZ.setVisibility(8);
                }
                if (viewLIZ2 != null) {
                    viewLIZ2.setVisibility(8);
                }
                if (eCTagListView2 != null) {
                    LLJLLL("product_tags", eCTagListDTO2, eCTagListView2, storeV2ProductItemVO);
                }
            } else if (eCTagListView2 != null) {
                eCTagListView2.setVisibility(8);
                LLJLILLLLZIIL(storeV2ProductItemVO);
            }
            Map<String, ECTagListDTO> map4 = storeV2ProductItemVO.f5325J;
            if (map4 != null && (eCTagListDTO = map4.get("shop_entrance")) != null) {
                if (eCTagListView == null) {
                    return;
                }
                eCTagListView.setVisibility(0);
                LLJLLL("shop_entrance", eCTagListDTO, eCTagListView, storeV2ProductItemVO);
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            if (eCTagListView == null) {
                return;
            }
            eCTagListView.setVisibility(8);
        }
    }

    public final void LLJLLL(final String str, ECTagListDTO eCTagListDTO, final ECTagListView eCTagListView, final StoreV2ProductItemVO storeV2ProductItemVO) {
        Integer numValueOf;
        String str2;
        Integer numSingleFormWidth;
        LayoutTypes layoutTypesLJ = this.a.LJ();
        LayoutTypes layoutTypes = LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE;
        if (layoutTypesLJ == layoutTypes && eCTagListDTO.singleFormWidth() != null && (numSingleFormWidth = eCTagListDTO.singleFormWidth()) != null) {
            numValueOf = Integer.valueOf(C357840Dtj.LIZ(numSingleFormWidth));
        } else {
            numValueOf = null;
        }
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("page_name", "store_page");
        pairArr[1] = TuplesKt.to("ecom_group_type", "product");
        pairArr[2] = TuplesKt.to("ecom_entrance_form", "products");
        if (this.a.LJ() == layoutTypes) {
            str2 = "single_product";
        } else {
            str2 = "double_product";
        }
        pairArr[3] = TuplesKt.to("product_form", str2);
        eCTagListView.LIZ(eCTagListDTO, numValueOf, MapsKt__MapsKt.mutableMapOf(pairArr), new ALambdaS539S0200000_14(this, storeV2ProductItemVO, 15), this.a.LJIIJ(), null);
        eCTagListView.setTagShowEventName("product_tag_show");
        if (storeV2ProductItemVO.P == ProductCardType.CROSS_SHOP_GOTO_DETAIL) {
            Rect rect = new Rect();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(eCTagListView, new int[]{0, 0});
            rect.set(0, -50, eCTagListView.getWidth(), eCTagListView.getHeight() + 50);
            TouchDelegate touchDelegate = new TouchDelegate(rect, eCTagListView);
            if (ViewCompat.getParentForAccessibility(eCTagListView) instanceof View) {
                Object parentForAccessibility = ViewCompat.getParentForAccessibility(eCTagListView);
                Intrinsics.checkNotNull(parentForAccessibility, "null cannot be cast to non-null type android.view.View");
                ((View) parentForAccessibility).setTouchDelegate(touchDelegate);
            }
        }
        View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: X.0Nhk
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                eCTagListView.removeOnLayoutChangeListener((View.OnLayoutChangeListener) ((LinkedHashMap) this.a.h).get(str));
                List<ECTagContainerDTO> visibleTagList = eCTagListView.getVisibleTagList();
                this.a.c.LIZ(storeV2ProductItemVO, CollectionsKt__CollectionsKt.emptyList(), new LinkedHashMap(), C605180Nhh.LIZIZ(visibleTagList), C605180Nhh.LIZ(visibleTagList), EventTags.SECKILL_INFO);
            }
        };
        eCTagListView.addOnLayoutChangeListener(onLayoutChangeListener);
        this.h.put(str, onLayoutChangeListener);
    }
}
