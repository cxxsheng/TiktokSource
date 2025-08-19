package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.product.presenter.utils.ECProductCardFunctionUtils;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.aggregate.ShopAggregateParam;
import com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel;
import com.bytedance.android.shopping.store.product.presenter.aggregate.ECShopClassificationProductCardGroupPresenter;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0Ngp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604640Ngp implements InterfaceC605310Nhu {
    public final /* synthetic */ ECShopClassificationProductCardGroupPresenter LIZ;
    public final /* synthetic */ Fragment LIZIZ;

    @Override // X.InterfaceC605310Nhu
    public final void LIZ(View tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @Override // X.InterfaceC605310Nhu
    public final void LIZIZ(StoreV2ProductItemVO item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC605310Nhu
    public final void LIZJ(StoreV2ProductItemVO item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC605310Nhu
    public final void LIZLLL(StoreV2ProductItemVO item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC605310Nhu
    public final void LJFF(StoreV2ProductItemVO item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC605310Nhu
    public final void LJIIIZ(StoreV2ProductItemVO item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public final String LJIIJ(StoreV2ProductItemVO item) {
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        StringBuilder sb = StringBuilderCache.get();
        if (this.LIZ.k.LJ() == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE) {
            str = "a1.b56317.c2429.d00357";
        } else {
            str = "a1.b56317.c2429.d3147";
        }
        sb.append(str);
        sb.append("_i");
        sb.append(item.w);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC605310Nhu
    public final void LJ(final StoreV2ProductItemVO item) {
        Pair pair;
        Pair pair2;
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.LIZ.LLJZ().Zk1().isPreview()) {
            return;
        }
        if (!this.LIZ.LLJZ().i.contains(item.a)) {
            Map mapLIZLLL = C604860NhB.LIZLLL(item);
            Pair[] pairArr = new Pair[14];
            pairArr[0] = TuplesKt.to("ecom_entrance_form", "classification");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ.LLJZ().Zk1().getTabLabel());
            sb.append('_');
            sb.append(item.w);
            pairArr[1] = TuplesKt.to("tab_label", StringBuilderCache.release(sb));
            pairArr[2] = TuplesKt.to("temp_id", this.LIZ.LLJZ().Zk1().getTempId());
            pairArr[3] = TuplesKt.to("customer_id", this.LIZ.LLJZ().Zk1().getProductBasicRequestParam().getMaterialId());
            pairArr[4] = TuplesKt.to("page_type", "product_list");
            pairArr[5] = TuplesKt.to("search_params", this.LIZ.LLJZ().Zk1().getSearchParams());
            pairArr[6] = TuplesKt.to("content_source", "shop");
            if (this.LIZ.LLJZ().Zk1().isEcShare()) {
                pair = TuplesKt.to("share_content", this.LIZ.LLJZ().Zk1().getShareContent());
            } else {
                pair = TuplesKt.to("", "");
            }
            pairArr[7] = pair;
            if (this.LIZ.LLJZ().Zk1().isEcShare()) {
                pair2 = TuplesKt.to("share_object", this.LIZ.LLJZ().Zk1().getShareObject());
            } else {
                pair2 = TuplesKt.to("", "");
            }
            pairArr[8] = pair2;
            pairArr[9] = TuplesKt.to("tab_name", this.LIZ.l.getValue());
            pairArr[10] = TuplesKt.to("tab_name_second", this.LIZ.f7275m.getValue());
            LayoutTypes value = this.LIZ.LLJZ().r.getValue();
            if (value != null && C604670Ngs.LIZ[value.ordinal()] == 1) {
                str = "single_product";
            } else {
                str = "double_product";
            }
            pairArr[11] = TuplesKt.to("product_form", str);
            pairArr[12] = TuplesKt.to("bst_group_type", "product");
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder(LJIIJ(item), null);
            btmItemBuilder.withPageFinder(PageFinder.via(this.LIZIZ));
            pairArr[13] = TuplesKt.to("btm_id", btmItemBuilder.obtainEventBtmParams());
            final Map mapPlus = MapsKt__MapsKt.plus(mapLIZLLL, MapsKt__MapsKt.mapOf(pairArr));
            View view = this.LIZ.getView();
            final ECShopClassificationProductCardGroupPresenter eCShopClassificationProductCardGroupPresenter = this.LIZ;
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Ngr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C604700Ngv.LIZLLL(eCShopClassificationProductCardGroupPresenter.getView(), this.LJIIJ(item), item, mapPlus, eCShopClassificationProductCardGroupPresenter.LLJZ());
                }
            });
        }
        this.LIZ.LLJZ().i.add(item.a);
    }

    @Override // X.InterfaceC605310Nhu
    public final void LJIIIIZZ(StoreV2ProductItemVO item) throws JSONException {
        String string;
        String strLJIIIIZZ;
        String str;
        String str2;
        String strLJ;
        int i;
        String str3;
        int i2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strOptString;
        String strLJIIIIZZ2;
        long type;
        Pair pair;
        Pair pair2;
        IAdapterService iAdapterService;
        IVideoFloatWindowAdapter liveWindowService;
        Intrinsics.checkNotNullParameter(item, "item");
        HashMap map = new HashMap();
        String storeSourcePage = this.LIZ.LLJZ().Zk1().getStoreSourcePage();
        if (storeSourcePage == null) {
            storeSourcePage = "store_page";
        }
        map.put("enter_from_merge", storeSourcePage);
        String storeSourceMethod = this.LIZ.LLJZ().Zk1().getStoreSourceMethod();
        if (storeSourceMethod == null) {
            storeSourceMethod = "mini_window";
        }
        map.put("enter_method", storeSourceMethod);
        map.put("data_type", "commerce_data");
        int i3 = ECProductCardFunctionUtils.LIZ;
        ECProductCardFunctionUtils.LIZIZ(item, this.LIZ.getQContext(), map);
        ShopAggregateParam shopAggregateParamZk1 = ((ShopAggregatePageProductViewModel) this.LIZ.getQContext().vmOfFragment(ShopAggregatePageProductViewModel.class)).Zk1();
        JSONObject jSONObjectLJ = C604860NhB.LJ(shopAggregateParamZk1.getSearchParams(), item);
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(LJIIJ(item), null);
        btmItemBuilder.withPageFinder(PageFinder.via(this.LIZIZ));
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        String strLJIIJ = LJIIJ(item);
        PageFinder pageFinderVia = PageFinder.via(this.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("bst_group_type", "product");
        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(strLJIIJ, pageFinderVia, bcmParams);
        if (C337620D5h.LIZJ(item.l) && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            liveWindowService.stopShowFloat();
        }
        C0D5A.LIZ(item.a);
        JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[23];
        jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("product_source_page", shopAggregateParamZk1.getEntranceLocation());
        jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("source_method", String.valueOf(this.LIZ.LLJZ().Zk1().getStoreSourceMethod()));
        Integer followStatus = shopAggregateParamZk1.getFollowStatus();
        if (followStatus == null || (string = followStatus.toString()) == null) {
            string = "";
        }
        jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("follow_status", string);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ.LLJZ().Zk1().getTabLabel());
        sb.append('_');
        sb.append(item.w);
        jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("tab_label", StringBuilderCache.release(sb));
        jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("price_type", String.valueOf(item.h));
        String storeSourcePage2 = shopAggregateParamZk1.getStoreSourcePage();
        if (storeSourcePage2 == null) {
            storeSourcePage2 = "";
        }
        jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("store_source_page", storeSourcePage2);
        String storeSourceMethod2 = shopAggregateParamZk1.getStoreSourceMethod();
        if (storeSourceMethod2 == null) {
            storeSourceMethod2 = "";
        }
        jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("store_source_method", storeSourceMethod2);
        String storeGroupType = shopAggregateParamZk1.getStoreGroupType();
        if (storeGroupType == null) {
            storeGroupType = "";
        }
        jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("store_group_type", storeGroupType);
        jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("pre_product_id", this.LIZ.LLJZ().Zk1().getPreProductId());
        jSONObjectEnvPairArr[9] = JsonDslUtilKt.objto("pre_room_id", this.LIZ.LLJZ().Zk1().getPreRoomId());
        jSONObjectEnvPairArr[10] = JsonDslUtilKt.objto("pre_group_id", this.LIZ.LLJZ().Zk1().getPreGroupId());
        jSONObjectEnvPairArr[11] = JsonDslUtilKt.objto("store_type", "shop");
        String str4 = item.b;
        if (str4 == null || str4.length() <= 0) {
            str4 = item.a;
        }
        jSONObjectEnvPairArr[12] = JsonDslUtilKt.objto("promotion_id", str4);
        C600670NaQ c600670NaQ = item.v;
        if (c600670NaQ != null) {
            strLJIIIIZZ = c600670NaQ.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        jSONObjectEnvPairArr[13] = JsonDslUtilKt.objto("room_id", String.valueOf(strLJIIIIZZ));
        List<ECRitTag> listLIZJ = item.LIZJ();
        String str5 = ProfileManager.VERSION;
        if (listLIZJ == null) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        jSONObjectEnvPairArr[14] = JsonDslUtilKt.objto("is_product_info", str);
        if (!C337620D5h.LIZJ(item.h)) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        jSONObjectEnvPairArr[15] = JsonDslUtilKt.objto("is_price_info", str2);
        if (item.LIZIZ() == null) {
            str5 = "0";
        }
        jSONObjectEnvPairArr[16] = JsonDslUtilKt.objto("is_recommend_info", str5);
        C604960NhL c604960NhL = item.f5328t;
        if (c604960NhL == null) {
            strLJ = "";
        } else {
            strLJ = c604960NhL.LJ();
        }
        jSONObjectEnvPairArr[17] = JsonDslUtilKt.objto("content_form", strLJ);
        jSONObjectEnvPairArr[18] = JsonDslUtilKt.objto("product_ratio", item.LIZ());
        jSONObjectEnvPairArr[19] = JsonDslUtilKt.objto("content_source", "shop");
        jSONObjectEnvPairArr[20] = JsonDslUtilKt.objto("source_method", (String) this.LIZ.l.getValue());
        jSONObjectEnvPairArr[21] = JsonDslUtilKt.objto("source_method_second", (String) this.LIZ.f7275m.getValue());
        LayoutTypes value = this.LIZ.LLJZ().r.getValue();
        if (value == null) {
            i = -1;
        } else {
            i = C604670Ngs.LIZ[value.ordinal()];
        }
        String str6 = "double_product";
        if (i == 1) {
            str3 = "single_product";
        } else {
            str3 = "double_product";
        }
        jSONObjectEnvPairArr[22] = JsonDslUtilKt.objto("product_form", str3);
        JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
        if (shopAggregateParamZk1.isEcShare()) {
            jSONObjectJsonObj.accumulate("share_content", shopAggregateParamZk1.getShareContent());
            jSONObjectJsonObj.accumulate("share_object", shopAggregateParamZk1.getShareObject());
        }
        Map<String, String> map2 = item.o;
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                jSONObjectJsonObj.put(entry.getKey(), entry.getValue());
            }
        }
        if (C337620D5h.LIZJ(item.D)) {
            String strLIZIZ = C605970Niy.LIZIZ(item.D, strCreateJumpSourceBtmToken);
            if (strLIZIZ == null) {
                return;
            }
            C602620NdZ c602620NdZ = C602620NdZ.LIZJ;
            Context context = this.LIZ.getQContext().context();
            String strValueOf = String.valueOf(shopAggregateParamZk1.getFollowStatus());
            Map<String, Object> mapYk1 = this.LIZ.LLJZ().Yk1();
            mapYk1.put("product_id", item.a);
            c602620NdZ.LIZIZ(context, strLIZIZ, strValueOf, jSONObjectJsonObj, mapYk1, null, null, false);
        } else {
            C602620NdZ c602620NdZ2 = C602620NdZ.LIZJ;
            Context context2 = this.LIZ.getQContext().context();
            String str7 = item.b;
            if (str7 == null || str7.length() <= 0) {
                str7 = item.a;
            }
            String pageName = shopAggregateParamZk1.getPageName();
            String str8 = item.l;
            String strLIZJ = this.LIZ.k.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            String strLIZ = this.LIZ.k.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            String str9 = item.a;
            Integer followStatus2 = shopAggregateParamZk1.getFollowStatus();
            String whichAccount = shopAggregateParamZk1.getWhichAccount();
            String str10 = item.b;
            if (str10 == null) {
                str10 = "";
            }
            jSONObjectJsonObj.put("promotion_id", str10);
            jSONObjectJsonObj.put("carrier_source", "store_page");
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj);
            if (jSONObjectLJ != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ);
                i2 = 1;
            } else {
                i2 = 1;
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            JSONObjectEnvPair[] jSONObjectEnvPairArr2 = new JSONObjectEnvPair[i2];
            JSONObject jSONObjectLJIJI = C337620D5h.LJIJI((String) this.LIZ.LLJZ().Zk1().getPassThroughParam("pass_through_api"));
            if (jSONObjectLJIJI == null || (strOptString = jSONObjectLJIJI.optString("ecom_scene_id")) == null) {
                strOptString = "";
            }
            jSONObjectEnvPairArr2[0] = JsonDslUtilKt.objto("ecom_scene_id", strOptString);
            JSONObject jSONObjectJsonObj2 = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr2);
            String str11 = (String) CollectionsKt___CollectionsKt.getOrNull(item.f, 0);
            C600670NaQ c600670NaQ2 = item.v;
            if (c600670NaQ2 != null) {
                strLJIIIIZZ2 = c600670NaQ2.LJIIIIZZ();
            } else {
                strLJIIIIZZ2 = null;
            }
            Long l = item.c;
            if (l != null) {
                type = l.longValue();
            } else {
                type = SourceType.UNKNOWN.getType();
            }
            c602620NdZ2.LIZ(context2, str7, pageName, str8, strLIZJ, strLIZ, str9, followStatus2, "classification", whichAccount, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, jSONObjectJsonObj2, str11, true, null, strLJIIIIZZ2, type, Boolean.FALSE, this.LIZ.LLJZ().Yk1(), null, null, null, null, null, strCreateJumpSourceBtmToken, null);
        }
        Map mapLIZLLL = C604860NhB.LIZLLL(item);
        Pair[] pairArr = new Pair[14];
        pairArr[0] = TuplesKt.to("ecom_entrance_form", "classification");
        pairArr[1] = TuplesKt.to("tab_label", this.LIZ.LLJZ().Zk1().getTabLabel() + '_' + item.w);
        pairArr[2] = TuplesKt.to("temp_id", this.LIZ.LLJZ().Zk1().getTempId());
        pairArr[3] = TuplesKt.to("customer_id", this.LIZ.LLJZ().Zk1().getProductBasicRequestParam().getMaterialId());
        pairArr[4] = TuplesKt.to("page_type", "product_list");
        pairArr[5] = TuplesKt.to("search_params", this.LIZ.LLJZ().Zk1().getSearchParams());
        pairArr[6] = TuplesKt.to("content_source", "shop");
        if (this.LIZ.LLJZ().Zk1().isEcShare()) {
            pair = TuplesKt.to("share_content", this.LIZ.LLJZ().Zk1().getShareContent());
        } else {
            pair = TuplesKt.to("", "");
        }
        pairArr[7] = pair;
        if (this.LIZ.LLJZ().Zk1().isEcShare()) {
            pair2 = TuplesKt.to("share_object", this.LIZ.LLJZ().Zk1().getShareObject());
        } else {
            pair2 = TuplesKt.to("", "");
        }
        pairArr[8] = pair2;
        pairArr[9] = TuplesKt.to("btm_id", btmItemBuilder.obtainEventBtmParams());
        pairArr[10] = TuplesKt.to("tab_name", this.LIZ.l.getValue());
        pairArr[11] = TuplesKt.to("tab_name_second", this.LIZ.f7275m.getValue());
        pairArr[12] = TuplesKt.to("bst_group_type", "product");
        LayoutTypes value2 = this.LIZ.LLJZ().r.getValue();
        if (value2 != null && C604670Ngs.LIZ[value2.ordinal()] == 1) {
            str6 = "single_product";
        }
        pairArr[13] = TuplesKt.to("product_form", str6);
        Map params = MapsKt__MapsKt.plus(mapLIZLLL, MapsKt__MapsKt.mapOf(pairArr));
        View view = this.LIZ.getView();
        String btm = LJIIJ(item);
        ShopAggregatePageProductViewModel reporter = this.LIZ.LLJZ();
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        C605360Nhz reporter2 = C604700Ngv.LIZ(params, reporter);
        Intrinsics.checkNotNullParameter(reporter2, "reporter");
        BstItemBuilder bstItemBuilder = new BstItemBuilder(view);
        bstItemBuilder.setBtm(btm);
        bstItemBuilder.setBtmItemBuilder(btmItemBuilder);
        bstItemBuilder.setEvent("click_product");
        bstItemBuilder.setRuleKey("shopping");
        String str12 = item.b;
        if (str12 == null) {
            str12 = item.a;
        }
        bstItemBuilder.setUniqueKey(str12);
        bstItemBuilder.setReporter(reporter2);
        BstSDK.INSTANCE.clickTrack(bstItemBuilder.build());
        ECLogService eCLogService = ECLogService.INSTANCE;
        eCLogService.tag("SHOP").i("[click classification product]productId:" + item.a);
        eCLogService.tag("SHOP").i("[click classification product]secShopId:" + shopAggregateParamZk1.getSecShopId());
    }

    public C604640Ngp(ECShopClassificationProductCardGroupPresenter eCShopClassificationProductCardGroupPresenter, Fragment fragment) {
        this.LIZ = eCShopClassificationProductCardGroupPresenter;
        this.LIZIZ = fragment;
    }

    @Override // X.InterfaceC605310Nhu
    public final void LJI(StoreV2ProductItemVO item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC605310Nhu
    public final void LJII(C597200NNr c597200NNr, Map map, List list, List list2) {
        C605510NiE.LIZ(c597200NNr, map, list, list2);
    }
}
