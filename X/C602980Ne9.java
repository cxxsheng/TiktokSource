package X;

import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.api.StoreBaseParam;
import com.bytedance.android.shopping.store.home.api.StoreV2Param;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ne9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C602980Ne9 {
    public final C613820Nvd LIZ;
    public final StoreBaseParam LIZIZ;
    public final boolean LIZJ;

    public C602980Ne9(ECShopHybridProductViewModel viewModel, ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        this.LIZ = viewModel;
        this.LIZIZ = storeParam;
        this.LIZJ = storeParam.isV3Store();
    }

    public final void LIZIZ(StoreV2ProductItemVO storeV2ProductItemVO, String str, BtmItemBuilder btmItemBuilder) {
        String str2;
        String str3;
        String str4;
        if (this.LIZIZ.isPreview()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        if (this.LIZIZ.isV3Store()) {
            str3 = "shop";
        } else {
            str3 = "window";
        }
        C613820Nvd c613820Nvd = this.LIZ;
        Map<String, String> map = storeV2ProductItemVO.o;
        Pair<String, String>[] pairArr = new Pair[18];
        pairArr[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
        pairArr[1] = TuplesKt.to("author_id", this.LIZIZ.getStoreAccountParam().getUserId());
        if (this.LIZJ) {
            str4 = "low_quality_store_recommend_mall";
        } else {
            str4 = "low_quality_window_recommend_mall";
        }
        pairArr[2] = TuplesKt.to("entrance_location", str4);
        pairArr[3] = TuplesKt.to("store_source_page", "store_page");
        pairArr[4] = TuplesKt.to("page_name", "store_page");
        pairArr[5] = TuplesKt.to("store_source_method", this.LIZIZ.getStoreSourceMethod());
        pairArr[6] = TuplesKt.to("store_group_type", this.LIZIZ.getStoreGroupType());
        pairArr[7] = TuplesKt.to("store_type", str3);
        pairArr[8] = TuplesKt.to("ecom_entrance_form", "featured");
        pairArr[9] = TuplesKt.to("product_id", storeV2ProductItemVO.a);
        String str5 = storeV2ProductItemVO.b;
        String string = null;
        if (str5 == null || str5.length() <= 0) {
            str5 = storeV2ProductItemVO.a;
        }
        pairArr[10] = TuplesKt.to("commodity_id", str5);
        Long l = storeV2ProductItemVO.c;
        if (l != null) {
            string = l.toString();
        }
        pairArr[11] = TuplesKt.to("commodity_type", string);
        pairArr[12] = TuplesKt.to("temp_id", this.LIZIZ.getTempId());
        pairArr[13] = TuplesKt.to("is_enter_preview", str2);
        pairArr[14] = TuplesKt.to("search_params", this.LIZIZ.getSearchParams());
        Intrinsics.checkNotNullParameter(btmItemBuilder, "btmItemBuilder");
        pairArr[15] = TuplesKt.to("btm_id", btmItemBuilder.obtainEventBtmParams());
        pairArr[16] = TuplesKt.to("btm_index", String.valueOf(storeV2ProductItemVO.w + 1));
        pairArr[17] = TuplesKt.to("bst_group_type", "product");
        c613820Nvd.doEventAction(str, map, pairArr);
    }

    public final void LIZ(String str, boolean z, String str2, BtmItemBuilder btmItemBuilder) {
        String str3;
        String shopId;
        String userId;
        Pair<String, String> pair;
        C613820Nvd c613820Nvd = this.LIZ;
        Pair<String, String>[] pairArr = new Pair[6];
        if (this.LIZJ) {
            str3 = "low_quality_store_recommend_mall";
        } else {
            str3 = "low_quality_window_recommend_mall";
        }
        pairArr[0] = TuplesKt.to("enter_from", str3);
        StoreBaseParam storeBaseParam = this.LIZIZ;
        if (!(storeBaseParam instanceof ECStoreParam) || (shopId = ((ECStoreParam) storeBaseParam).getShopId()) == null) {
            shopId = "";
        }
        pairArr[1] = TuplesKt.to("enter_from_shop_id", shopId);
        StoreBaseParam storeBaseParam2 = this.LIZIZ;
        if (storeBaseParam2 instanceof StoreV2Param) {
            userId = ((StoreV2Param) storeBaseParam2).getAuthorId();
        } else {
            userId = storeBaseParam2.getStoreAccountParam().getUserId();
            if (userId == null) {
                userId = "";
            }
        }
        pairArr[2] = TuplesKt.to("enter_from_author_id", userId);
        pairArr[3] = TuplesKt.to("bind_page", "101");
        if (z) {
            pair = TuplesKt.to("click_area", str2);
        } else {
            pair = TuplesKt.to("", "");
        }
        pairArr[4] = pair;
        Intrinsics.checkNotNullParameter(btmItemBuilder, "btmItemBuilder");
        pairArr[5] = TuplesKt.to("btm_id", btmItemBuilder.obtainEventBtmParams());
        c613820Nvd.doEventAction(str, pairArr);
    }
}
