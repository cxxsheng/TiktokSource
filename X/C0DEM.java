package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.bst.api.p004const.EventType;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.adapter.ProductFeedAdapter;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment;
import com.bytedance.android.shopping.feed.utils.ProductFeedActionHelper;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DEM, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DEM {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C0DE8 c0de8, String str, String btm, String inflowMainCardLocation, final View view, Map map) {
        ProductFeedViewModel productFeedViewModel;
        Fragment fragment;
        Context context;
        Fragment fragment2;
        ProductFeedContentFragment productFeedContentFragment;
        ProductFeedAdapter productFeedAdapter;
        String str2;
        String productId;
        Object objCreateFailure;
        PromotionProductStruct promotionInfo;
        FragmentActivity fragmentActivity;
        String string;
        String entranceInfo;
        PromotionProductStruct promotionInfo2;
        PromotionProductBaseStruct baseInfo;
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(inflowMainCardLocation, "inflowMainCardLocation");
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null && (fragment = productFeedViewModel.g) != null && (context = fragment.getContext()) != null) {
            final ProductFeedViewModel productFeedViewModel2 = c0de8.LJIJ;
            if (productFeedViewModel2 != null) {
                fragment2 = productFeedViewModel2.g;
            } else {
                fragment2 = null;
            }
            if (!(fragment2 instanceof ProductFeedContentFragment) || (productFeedContentFragment = (ProductFeedContentFragment) fragment2) == null || view == null || (productFeedAdapter = productFeedContentFragment.f7116m) == null || productFeedViewModel2 == null) {
                return;
            }
            if (map != null) {
                str2 = (String) map.get("search_id");
            } else {
                str2 = null;
            }
            Promotion promotionLJFF = c0de8.LJFF();
            if (promotionLJFF != null && (promotionInfo2 = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo2.getBaseInfo()) != null) {
                productId = baseInfo.getProductId();
            } else {
                productId = null;
            }
            productFeedViewModel2.V = productId;
            try {
                Gson gson = new Gson();
                AnchorV3Param anchorV3ParamAl1 = productFeedViewModel2.al1();
                if (anchorV3ParamAl1 != null) {
                    entranceInfo = anchorV3ParamAl1.getEntranceInfo();
                } else {
                    entranceInfo = null;
                }
                objCreateFailure = (JsonObject) gson.fromJson(entranceInfo, JsonObject.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.pho7.fin4", "clcar", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JsonObject jsonObject = (JsonObject) objCreateFailure;
            if (jsonObject != null) {
                jsonObject.addProperty("display_rank", String.valueOf(c0de8.LJIL));
                jsonObject.addProperty("inflow_main_card_location", inflowMainCardLocation);
                jsonObject.addProperty("search_id", str2);
            }
            for (Map.Entry entry : ((LinkedHashMap) c0de8.LJJIII).entrySet()) {
                if (jsonObject != null) {
                    jsonObject.addProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            C332270Cta.LIZ.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                Object obj = ((C0DGR) ViewModelProviders.of(fragmentActivity).get(C0DGR.class)).a;
                if (!(obj instanceof C0D94)) {
                    obj = null;
                }
                C0D94 c0d94 = (C0D94) obj;
                if (c0d94 != null) {
                    if (jsonObject != null) {
                        string = jsonObject.toString();
                    } else {
                        string = null;
                    }
                    c0d94.LIZJ("entrance_info", string, "");
                }
            }
            BtmModel btmModel = new BtmModel();
            btmModel.setBtm(btm);
            PageFinder pageFinderVia = PageFinder.via((Fragment) productFeedContentFragment);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            btmModel.setPageFinder(pageFinderVia);
            Promotion promotionLJFF2 = c0de8.LJFF();
            if (promotionLJFF2 != null) {
                promotionInfo = promotionLJFF2.getPromotionInfo();
            } else {
                promotionInfo = null;
            }
            final String inflowProductCardMode = productFeedAdapter.LLLLL();
            final String strValueOf = String.valueOf(c0de8.LJIL);
            final Map<String, String> map2 = c0de8.LJJIII;
            Intrinsics.checkNotNullParameter(inflowProductCardMode, "inflowProductCardMode");
            final String str3 = str;
            if (!C0DCR.LIZIZ() && inflowMainCardLocation.length() == 0) {
                if (BstSDK.getABPageControl().isBstBindEnable("video_product_list")) {
                    btmModel.getBtm();
                    FeedProductEventTracker.LIZ.getClass();
                    str3 = str3;
                    C340730DHg c340730DHgLIZIZ = FeedProductEventTracker.LIZIZ(productFeedViewModel2, promotionInfo, null, str3, true, inflowProductCardMode, null, strValueOf, false, map2, null);
                    if (c340730DHgLIZIZ != null) {
                        C0D93.LIZ(c340730DHgLIZIZ, view.getContext(), null);
                        BstSDK.sendEvent(view, EventType.INSTANCE.getCLICK(), c340730DHgLIZIZ.m260getParams(), true);
                    }
                } else {
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder(btmModel.getBtm(), Boolean.FALSE);
                    btmItemBuilder.withPageFinder(btmModel.getPageFinder());
                    FeedProductEventTracker.LJIILJJIL(FeedProductEventTracker.LIZ, productFeedViewModel2, view.getContext(), promotionInfo, null, str3, true, inflowProductCardMode, btmSDK.createBtmId(btmItemBuilder.build()), strValueOf, true, map2, null, 2048);
                }
            } else {
                String btm2 = btmModel.getBtm();
                BstItemBuilder bstItemBuilder = new BstItemBuilder(view);
                bstItemBuilder.setEvent("click_product");
                bstItemBuilder.setRuleKey("like_shopping");
                bstItemBuilder.setUniqueKey(promotionInfo);
                bstItemBuilder.setBtm(btm2);
                final PromotionProductStruct promotionProductStruct = promotionInfo;
                bstItemBuilder.setReporter(new IBstReporter() { // from class: X.0DEV
                    public final /* synthetic */ String LIZLLL = null;
                    public final /* synthetic */ boolean LJFF = true;

                    @Override // com.bytedance.android.bst.api.IBstReporter
                    public final void report(String eventName, Map<Object, ? extends Object> params) {
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        Intrinsics.checkNotNullParameter(params, "params");
                        FeedProductEventTracker.LJIILJJIL(FeedProductEventTracker.LIZ, productFeedViewModel2, view.getContext(), promotionProductStruct, this.LIZLLL, str3, this.LJFF, inflowProductCardMode, null, strValueOf, false, map2, C0DFV.LIZIZ(params), 512);
                    }
                });
                BstSDK.INSTANCE.clickTrack(bstItemBuilder.build());
            }
            ProductFeedActionHelper.LJII(view, c0de8, "click", str3, inflowMainCardLocation, str2, 16);
        }
    }
}
