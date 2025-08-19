package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.bst.api.BaseBstModel;
import com.bytedance.android.bst.api.BstBindBuilder;
import com.bytedance.android.bst.api.BstBindItem;
import com.bytedance.android.bst.api.BstEventInterceptor;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.bst.api.p004const.EventType;
import com.bytedance.android.bst.models.ShoppingModel;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DFV, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DFV {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZIZ(Map map) {
        String string;
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String string2 = entry.getKey().toString();
            Object value = entry.getValue();
            if (value != null) {
                string = value.toString();
            } else {
                string = null;
            }
            if (C337620D5h.LIZJ(string2) && string != null && C337620D5h.LIZJ(string)) {
                linkedHashMap.put(string2, string);
            }
        }
        return linkedHashMap;
    }

    public static void LIZ(final View view, final C0DE8 c0de8, BtmModel btmModel) {
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        int i;
        String productId;
        AnchorV3Param anchorV3ParamAl1;
        Promotion promotionLJFF2;
        PromotionProductStruct promotionInfo2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btmModel, "btmModel");
        if (C0DCR.LIZIZ()) {
            String btm = btmModel.getBtm();
            if (c0de8 != null && (promotionLJFF2 = c0de8.LJFF()) != null && (promotionInfo2 = promotionLJFF2.getPromotionInfo()) != null) {
                BstItemBuilder bstItemBuilder = new BstItemBuilder(view);
                bstItemBuilder.setEvent("show_product");
                bstItemBuilder.setRuleKey("like_shopping");
                bstItemBuilder.setUniqueKey(promotionInfo2);
                bstItemBuilder.setBtm(btm);
                bstItemBuilder.setReporter(new IBstReporter() { // from class: X.0DFX
                    @Override // com.bytedance.android.bst.api.IBstReporter
                    public final void report(String eventName, Map<Object, ? extends Object> params) {
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        Intrinsics.checkNotNullParameter(params, "params");
                        FeedProductEventTracker.LJJIIZI(FeedProductEventTracker.LIZ, view.getContext(), c0de8, null, false, C0DFV.LIZIZ(params), 8);
                    }
                });
                BstSDK.INSTANCE.autoShowTrack(bstItemBuilder.build());
                return;
            }
            return;
        }
        if (BstSDK.getABPageControl().isBstBindEnable("video_product_list")) {
            String btm2 = btmModel.getBtm();
            if (c0de8 == null || (promotionLJFF = c0de8.LJFF()) == null || (promotionInfo = promotionLJFF.getPromotionInfo()) == null) {
                return;
            }
            ProductFeedViewModel productFeedViewModel = c0de8.LJIJ;
            if (productFeedViewModel != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null && anchorV3ParamAl1.isLuban()) {
                i = 1;
            } else {
                i = 0;
            }
            PromotionProductBaseStruct baseInfo = promotionInfo.getBaseInfo();
            if (baseInfo == null || (productId = baseInfo.getProductId()) == null) {
                productId = "";
            }
            ShoppingModel shoppingModel = new ShoppingModel(productId, i, UGCMonitor.TYPE_VIDEO, 1);
            HashMap<String, Object> extraInfo = shoppingModel.getExtraInfo();
            FeedProductEventTracker.LIZ.getClass();
            extraInfo.putAll(FeedProductEventTracker.LJ(promotionInfo, c0de8, null, false, null).m260getParams());
            BstBindBuilder bstBindBuilder = new BstBindBuilder();
            bstBindBuilder.setView(view);
            bstBindBuilder.setBtm(btm2);
            bstBindBuilder.setModel(shoppingModel);
            bstBindBuilder.setUniqueKey(promotionInfo);
            bstBindBuilder.addForbidAutoEvent(EventType.INSTANCE.getCLICK());
            if (!BstSDK.getABPageControl().isOriginReportEnable("video_product_list")) {
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder("", Boolean.FALSE);
                btmItemBuilder.withView(view);
                bstBindBuilder.withBtmBindBuilder(btmItemBuilder);
            }
            bstBindBuilder.addBstEventInterceptor(new BstEventInterceptor() { // from class: X.0DFW
                @Override // com.bytedance.android.bst.api.BstEventInterceptor
                public final boolean onExposure(View view2, BaseBstModel model, boolean z, Map<Object, Object> params) {
                    FragmentActivity fragmentActivity;
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(model, "model");
                    Intrinsics.checkNotNullParameter(params, "params");
                    Context context = view2.getContext();
                    Object obj = null;
                    if (context != null) {
                        C332270Cta.LIZ.getClass();
                        Activity activityLIZ = C332270Cta.LIZ(context);
                        if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                            Object obj2 = ((C0DGR) ViewModelProviders.of(fragmentActivity).get(C0DGR.class)).a;
                            if (obj2 instanceof C0D94) {
                                obj = obj2;
                            }
                            C0D94 c0d94 = (C0D94) obj;
                            if (c0d94 != null) {
                                params.putAll(c0d94.LIZ);
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
            });
            BstBindItem bstBindItemBuild = bstBindBuilder.build();
            if (bstBindItemBuild == null) {
                return;
            }
            BstSDK.bindView(bstBindItemBuild);
            return;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder(btmModel.getBtm(), Boolean.FALSE);
        btmItemBuilder2.withPageFinder(btmModel.getPageFinder());
        FeedProductEventTracker.LJJIIZI(FeedProductEventTracker.LIZ, view.getContext(), c0de8, btmSDK.createBtmId(btmItemBuilder2.build()), true, null, 16);
    }
}
