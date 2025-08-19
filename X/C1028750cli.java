package X;

import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.livesdk.end.CommonLiveEndData;
import com.bytedance.android.livesdk.end.EndingPageShopCardInfo;
import com.bytedance.android.livesdk.end.LiveEndPageData;
import com.bytedance.android.livesdk.end.ProductItem;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.view.DraweeView;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.widget.PriceView;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cli, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1028750cli implements InterfaceC1028730clg<EndingPageShopCardInfo> {
    public static final /* synthetic */ int LIZJ = 0;
    public final EndingPageShopCardInfo LIZ;
    public final Context LIZIZ = AppContextManager.INSTANCE.getApplicationContext();

    public C1028750cli(EndingPageShopCardInfo endingPageShopCardInfo) {
        this.LIZ = endingPageShopCardInfo;
    }

    @Override // X.InterfaceC1028730clg
    public final LiveEndPageData LIZ(CommonLiveEndData commonLiveEndData) throws JSONException {
        Object objCreateFailure;
        String strLIZLLL;
        int iLJ;
        int iLIZ;
        List<Integer> listEmptyList;
        List<String> listEmptyList2;
        String shopSchema;
        JSONObject jSONObject;
        String liveGuideStoreParam;
        String shopSchema2;
        String enterFromMerge;
        String enterMethod;
        List<ProductItem> productItemList;
        String str;
        String name;
        List<ProductItem> productItemList2;
        Object obj;
        LiveEndPageData liveEndPageData = new LiveEndPageData();
        try {
            String str2 = C595330NGm.LIZ;
            Gson gson = new Gson();
            try {
                obj = ExperimentEntityUtiilKt.setting("live_end_page_shop_card_setting", String.class, "", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.liv84.se.sho39", "gsto1carcon", "java/lang/Exception", ProfileManager.VERSION);
                obj = "";
            }
            objCreateFailure = (C1028760clj) gson.fromJson((String) obj, new TypeToken<C1028760clj>() { // from class: X.0clh
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.liv84.se.sho39", "gdefpagd", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C1028760clj c1028760clj = (C1028760clj) objCreateFailure;
        if (c1028760clj != null) {
            strLIZLLL = c1028760clj.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        liveEndPageData.setTopView(strLIZLLL);
        if (c1028760clj != null) {
            iLJ = c1028760clj.LJ();
        } else {
            iLJ = 0;
        }
        liveEndPageData.setWidth(iLJ);
        if (c1028760clj != null) {
            iLIZ = c1028760clj.LIZ();
        } else {
            iLIZ = 0;
        }
        liveEndPageData.setHeight(iLIZ);
        if (c1028760clj == null || (listEmptyList = c1028760clj.LIZJ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        liveEndPageData.setMargins(listEmptyList);
        if (c1028760clj == null || (listEmptyList2 = c1028760clj.LIZIZ()) == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        liveEndPageData.setHideViews(listEmptyList2);
        View viewInflate = LayoutInflater.from(this.LIZIZ).inflate(R.layout.__res_0x7f0d0783, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j26), new ACListenerS43S0100000_6(this, 427));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uud), new ACListenerS43S0100000_6(this, 428));
        Intrinsics.checkNotNull(viewInflate);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uud);
        float f = 3;
        float screenWidth = ((ScreenUtil.INSTANCE.getScreenWidth() - (C047S.LIZ(12) * 4)) - (C047S.LIZ(7) * 2)) / f;
        float f2 = (170 * screenWidth) / 104;
        EndingPageShopCardInfo endingPageShopCardInfo = this.LIZ;
        if (endingPageShopCardInfo != null && (productItemList = endingPageShopCardInfo.getProductItemList()) != null) {
            int i = 0;
            for (Object obj2 : productItemList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ProductItem productItem = (ProductItem) obj2;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) screenWidth, (int) f2);
                if (i == 1) {
                    layoutParams.leftMargin = C047S.LIZ(7);
                    EndingPageShopCardInfo endingPageShopCardInfo2 = this.LIZ;
                    if (endingPageShopCardInfo2 != null && (productItemList2 = endingPageShopCardInfo2.getProductItemList()) != null && productItemList2.size() > 2) {
                        layoutParams.rightMargin = C047S.LIZ(7);
                    }
                }
                View viewInflate2 = LayoutInflater.from(this.LIZIZ).inflate(R.layout.__res_0x7f0d0784, (ViewGroup) null);
                DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.ut7);
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                List<String> imageList = productItem.getImageList();
                if (imageList != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) imageList);
                } else {
                    str = null;
                }
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                draweeView.setController(abstractDraweeControllerBuild);
                draweeView.getLayoutParams().height = (int) (((ScreenUtil.INSTANCE.getScreenWidth() - (C047S.LIZ(12) * 4)) - (C047S.LIZ(7) * 2)) / f);
                if (C1027390cjW.LIZ(productItem.getShortTitle())) {
                    name = productItem.getShortTitle();
                } else {
                    name = productItem.getName();
                }
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.uuj)).setText(name);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.uut)).setText(productItem.getRecommendTag());
                ((PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.qm2)).updatePrice(new ALambdaS908S0100000_24(productItem, 360));
                PriceView priceView = (PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.uup);
                if (productItem.getOriginalPrice() == productItem.getPrice()) {
                    priceView.setVisibility(8);
                } else {
                    priceView.updatePrice(new ALambdaS908S0100000_24(productItem, 361));
                }
                Intrinsics.checkNotNullExpressionValue(viewInflate2, "apply(...)");
                viewGroup.addView(viewInflate2, layoutParams);
                i = i2;
            }
        }
        viewGroup.requestLayout();
        EndingPageShopCardInfo endingPageShopCardInfo3 = this.LIZ;
        if (endingPageShopCardInfo3 != null) {
            shopSchema = endingPageShopCardInfo3.getShopSchema();
        } else {
            shopSchema = null;
        }
        String queryParameter = Uri.parse(shopSchema).buildUpon().build().getQueryParameter("entrance_info");
        try {
            if (queryParameter == null) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(queryParameter);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.liv84.se.sho39", "insc", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        EndingPageShopCardInfo endingPageShopCardInfo4 = this.LIZ;
        if (endingPageShopCardInfo4 == null || (liveGuideStoreParam = endingPageShopCardInfo4.getLiveGuideStoreParam()) == null) {
            liveGuideStoreParam = null;
        }
        jSONObject.put("live_guide_store", liveGuideStoreParam);
        EndingPageShopCardInfo endingPageShopCardInfo5 = this.LIZ;
        if (endingPageShopCardInfo5 == null || (shopSchema2 = endingPageShopCardInfo5.getShopSchema()) == null) {
            shopSchema2 = "";
        }
        C604702Hi c604702Hi = new C604702Hi(shopSchema2);
        c604702Hi.LIZ("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        EndingPageShopCardInfo endingPageShopCardInfo6 = this.LIZ;
        if (endingPageShopCardInfo6 != null) {
            enterFromMerge = endingPageShopCardInfo6.getEnterFromMerge();
        } else {
            enterFromMerge = null;
        }
        c604702Hi.LIZ("store_source_page", enterFromMerge);
        EndingPageShopCardInfo endingPageShopCardInfo7 = this.LIZ;
        if (endingPageShopCardInfo7 != null) {
            enterMethod = endingPageShopCardInfo7.getEnterMethod();
        } else {
            enterMethod = null;
        }
        c604702Hi.LIZ("store_source_method", enterMethod);
        c604702Hi.LIZ("store_group_type", "live");
        EndingPageShopCardInfo endingPageShopCardInfo8 = this.LIZ;
        if (endingPageShopCardInfo8 != null) {
            endingPageShopCardInfo8.setShopSchema(c604702Hi.LIZIZ());
        }
        LIZJ(viewInflate, false);
        liveEndPageData.setContent(viewInflate);
        return liveEndPageData;
    }

    public final void LIZJ(final View view, boolean z) {
        final String str;
        String shopSchema;
        if (z) {
            str = "click_store_entrance";
        } else {
            str = "show_store_entrance";
        }
        EndingPageShopCardInfo endingPageShopCardInfo = this.LIZ;
        if (endingPageShopCardInfo != null) {
            shopSchema = endingPageShopCardInfo.getShopSchema();
        } else {
            shopSchema = null;
        }
        final Uri uri = Uri.parse(shopSchema);
        new C0O4A(str) { // from class: X.0clc
            @Override // X.C0O4A
            public final void LJ() {
                String anchorId;
                String shopId;
                LIZIZ("store_type", "shop");
                LIZIZ("entrance_location", "live_finish_page");
                EndingPageShopCardInfo endingPageShopCardInfo2 = this.LIZ;
                if (endingPageShopCardInfo2 != null) {
                    anchorId = endingPageShopCardInfo2.getAnchorId();
                } else {
                    anchorId = null;
                }
                LIZIZ("author_id", anchorId);
                EndingPageShopCardInfo endingPageShopCardInfo3 = this.LIZ;
                if (endingPageShopCardInfo3 != null) {
                    shopId = endingPageShopCardInfo3.getShopId();
                } else {
                    shopId = null;
                }
                LIZIZ("shop_id", shopId);
                LIZIZ("store_source_page", uri.getQueryParameter("store_source_page"));
                LIZIZ("store_source_method", uri.getQueryParameter("store_source_method"));
                LIZIZ("store_group_type", uri.getQueryParameter("store_group_type"));
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1128.b178569.c86321.d0261231", null);
                btmItemBuilder.withPageFinder(PageFinder.via(view));
                LIZIZ("btm_id", btmItemBuilder.obtainEventBtmParams());
            }
        }.LJI();
    }

    public final String LIZIZ(View view, String str) {
        if (str == null) {
            return str;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("a1128.b178569.c86321.d0261231", pageFinderVia, null);
        C604702Hi c604702Hi = new C604702Hi(str);
        c604702Hi.LIZ("source_btm_token", strCreateJumpSourceBtmToken);
        return c604702Hi.LIZIZ();
    }
}
