package X;

import Y.ACListenerS14S0400000_21;
import Y.ACListenerS29S1100000_2;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.BiddingInformationContainer;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.ComparePriceEntranceContainer;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.HangingWordsContainerLayout;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.IconRecommendLayout;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.SearchHangingWordContainer;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.CommodityAdLabel;
import com.ss.android.ugc.aweme.discover.model.CommoditySearchWordRegion;
import com.ss.android.ugc.aweme.discover.model.CommonInfo;
import com.ss.android.ugc.aweme.discover.model.Coupon;
import com.ss.android.ugc.aweme.discover.model.IconRecommendendArea;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.ShoppingCart;
import com.ss.android.ugc.aweme.feed.model.search.SearchCommodityTagInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.widget.BidPriceContainer;
import com.ss.android.ugc.aweme.widget.CustomEllipsisTextView;
import com.ss.android.ugc.aweme.widget.NewerPriceContainer;
import com.ss.android.ugc.aweme.widget.RecommendPriceContainer;
import com.ss.android.ugc.aweme.widget.SearchCouponContainer;
import com.ss.android.ugc.aweme.widget.commercialize.SearchAdCouponContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YMF, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YMF {
    public final ViewGroup LIZ;
    public final RecommendListener LIZIZ;
    public final Integer LIZJ;
    public final Function0<Unit> LIZLLL;
    public final CustomEllipsisTextView LJ;
    public final C876510YJy LJFF;
    public final NewerPriceContainer LJI;
    public final BidPriceContainer LJII;
    public final ViewGroup LJIIIIZZ;
    public final SearchCouponContainer LJIIIZ;
    public final SearchAdCouponContainer LJIIJ;
    public final ViewGroup LJIIJJI;
    public final SearchCouponContainer LJIIL;
    public final SearchAdCouponContainer LJIILIIL;
    public final SmartImageView LJIILJJIL;
    public final ViewGroup LJIILL;
    public final ViewGroup LJIILLIIL;
    public final C0YMG LJIIZILJ;
    public final ViewGroup LJIJ;
    public final IconRecommendLayout LJIJI;
    public final RecommendPriceContainer LJIJJ;
    public final C0YMJ LJIJJLI;
    public final Lazy LJIL;
    public final Lazy LJJ;
    public final Lazy LJJI;
    public ItemMobParam LJJIFFI;
    public String LJJII;

    public final void LIZ(SearchAggregateCommodity searchAggregateCommodity, ItemMobParam itemMobParam, boolean z, Integer num) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ConstraintLayout.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        ConstraintLayout.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams5;
        SearchCouponContainer searchCouponContainer;
        ViewGroup.MarginLayoutParams marginLayoutParams6;
        Commodity commodity;
        float fLIZ;
        ProductRecommendInfo recommendInfo;
        ProductRecommendInfo recommendInfo2;
        ConstraintLayout.LayoutParams layoutParams3;
        ConstraintLayout.LayoutParams layoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams7;
        ConstraintLayout.LayoutParams layoutParams5;
        ViewGroup.MarginLayoutParams marginLayoutParams8;
        ViewGroup.MarginLayoutParams marginLayoutParams9;
        ConstraintLayout.LayoutParams layoutParams6;
        ViewGroup.MarginLayoutParams marginLayoutParams10;
        ViewGroup.MarginLayoutParams marginLayoutParams11;
        HangingWordsContainerLayout hangingWordsContainerLayoutLIZIZ;
        HangingWordsContainerLayout hangingWordsContainerLayoutLIZIZ2;
        ConstraintLayout.LayoutParams layoutParams7;
        ProductRecommendInfo recommendInfo3;
        CommonInfo commonInfo;
        ViewGroup.MarginLayoutParams marginLayoutParams12;
        ShoppingCart shoppingCart;
        Commodity commodity2;
        Commodity commodity3;
        Commodity commodity4;
        ProductRecommendInfo recommendInfo4;
        ProductRecommendInfo recommendInfo5;
        CommoditySearchWordRegion searchWordRegion;
        CommodityAdLabel adLabel;
        Integer textSize;
        CommodityAdLabel adLabel2;
        Integer textSize2;
        CommodityAdLabel adLabel3;
        Integer textSize3;
        CommodityAdLabel adLabel4;
        Integer textSize4;
        ViewGroup.MarginLayoutParams marginLayoutParams13;
        ConstraintLayout.LayoutParams layoutParams8;
        ViewGroup.MarginLayoutParams marginLayoutParams14;
        ProductRecommendInfo recommendInfo6;
        IconRecommendendArea iconRecommendendArea;
        C877050YMa c877050YMa;
        List<SearchCommodityTagInfo> tagInfos;
        Integer titleLines;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        this.LJJIFFI = itemMobParam;
        this.LJJII = C0YNF.LJIIIIZZ(searchAggregateCommodity);
        searchAggregateCommodity.getStyleType();
        Integer num2 = this.LIZJ;
        int iLIZ = 0;
        if (num2 != null) {
            int iIntValue = num2.intValue();
            CustomEllipsisTextView customEllipsisTextView = this.LJ;
            Context context = customEllipsisTextView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            customEllipsisTextView.setTextColor(C1184560gp1.LIZIZ(context, R.color.TextPrimary, iIntValue, false));
        }
        Commodity commodity5 = searchAggregateCommodity.getCommodity();
        String name = commodity5 != null ? commodity5.getName() : null;
        this.LJ.setText(name);
        this.LJ.setDisableEllipsis(true);
        Commodity commodity6 = searchAggregateCommodity.getCommodity();
        if ((commodity6 == null || (titleLines = commodity6.getTitleLines()) == null || titleLines.intValue() != 1) ? false : true) {
            this.LJ.setMaxLines(1);
            if (Build.VERSION.SDK_INT <= 29) {
                this.LJ.setEnableBreakWord(true);
            }
            CustomEllipsisTextView customEllipsisTextView2 = this.LJ;
            int iSp2px = (int) UIUtils.sp2px(customEllipsisTextView2.getContext(), 20.0f);
            ViewGroup.LayoutParams layoutParams9 = customEllipsisTextView2.getLayoutParams();
            layoutParams9.height = iSp2px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(customEllipsisTextView2, layoutParams9);
        } else {
            this.LJ.setMaxLines(2);
            CustomEllipsisTextView customEllipsisTextView3 = this.LJ;
            ViewGroup.LayoutParams layoutParams10 = customEllipsisTextView3.getLayoutParams();
            layoutParams10.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(customEllipsisTextView3, layoutParams10);
        }
        Commodity commodity7 = searchAggregateCommodity.getCommodity();
        if (commodity7 != null && (tagInfos = commodity7.getTagInfos()) != null && !tagInfos.isEmpty()) {
            float fLIZ2 = 0 - C938603ev.LIZ(24);
            if (fLIZ2 <= 0.0f) {
                fLIZ2 = C0YN2.LJI(this.LJ).LIZ;
            }
            ArrayList arrayList = new ArrayList();
            for (SearchCommodityTagInfo searchCommodityTagInfo : tagInfos) {
                UrlModel urlModel = new UrlModel();
                urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(searchCommodityTagInfo.getIcon()));
                arrayList.add(urlModel);
            }
            C834990WiU.LIZIZ(arrayList, name, 14.0f, fLIZ2, this.LJ);
        }
        ViewGroup viewGroup = this.LJIJ;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        Commodity commodity8 = searchAggregateCommodity.getCommodity();
        if (commodity8 != null && Intrinsics.areEqual(commodity8.getNeedConfigUnifiedPadding(), Boolean.TRUE) && (c877050YMa = this.LJIJJLI.LIZLLL) != null) {
            c877050YMa.LJ = true;
        }
        C0YMJ c0ymj = this.LJIJJLI;
        Commodity commodity9 = searchAggregateCommodity.getCommodity();
        c0ymj.LIZ(commodity9 != null ? commodity9.getRecommendInfo() : null, this.LJJIFFI, searchAggregateCommodity.getVersion());
        Commodity commodity10 = searchAggregateCommodity.getCommodity();
        Coupon recommendPrice = commodity10 != null ? commodity10.getRecommendPrice() : null;
        if (recommendPrice != null) {
            this.LJIJJ.setVisibility(0);
            this.LJIJJ.LIZ(recommendPrice);
        } else {
            this.LJIJJ.setVisibility(8);
        }
        Commodity commodity11 = searchAggregateCommodity.getCommodity();
        if (commodity11 != null && (recommendInfo6 = commodity11.getRecommendInfo()) != null && (iconRecommendendArea = recommendInfo6.getIconRecommendendArea()) != null) {
            this.LJIJI.setVisibility(0);
            this.LJIJI.setUiMode(this.LIZJ);
            this.LJIJI.LIZ(iconRecommendendArea);
            String schema = iconRecommendendArea.getSchema();
            if (schema != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIJI, new ACListenerS29S1100000_2(this, schema, 16));
                this.LIZIZ.onIconRecommendAreaShopShow();
            }
        } else {
            this.LJIJI.setVisibility(8);
        }
        boolean zLIZ = C0YK4.LIZ(searchAggregateCommodity);
        if (!zLIZ) {
            if (!C0YK4.LIZJ(searchAggregateCommodity)) {
                if (C0YK4.LIZIZ(searchAggregateCommodity)) {
                    BidPriceContainer bidPriceContainer = this.LJII;
                    DuxTextView duxTextView = bidPriceContainer.d;
                    if (duxTextView != null) {
                        duxTextView.setTextSize(12.0f);
                    }
                    DuxTextView duxTextView2 = bidPriceContainer.e;
                    if (duxTextView2 != null) {
                        duxTextView2.setTextSize(11.0f);
                    }
                    this.LJII.LIZ(searchAggregateCommodity, this.LIZJ);
                    ViewGroup.LayoutParams layoutParams11 = this.LJII.getLayoutParams();
                    if ((layoutParams11 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams11) != null) {
                        Commodity commodity12 = searchAggregateCommodity.getCommodity();
                        marginLayoutParams3.topMargin = (commodity12 == null || commodity12.getRecommendInfo() == null) ? 0 : (int) C938603ev.LIZ(8);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJII, marginLayoutParams3);
                    }
                    this.LJFF.LJ();
                    this.LJI.setVisibility(8);
                    ViewGroup.LayoutParams layoutParams12 = this.LJIIIIZZ.getLayoutParams();
                    if ((layoutParams12 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams12) != null) {
                        layoutParams.topToBottom = R.id.by8;
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) C938603ev.LIZ(8);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIIIIZZ, layoutParams);
                    }
                    ViewGroup viewGroup2 = this.LJIIJJI;
                    ViewGroup.LayoutParams layoutParams13 = viewGroup2 != null ? viewGroup2.getLayoutParams() : null;
                    if ((layoutParams13 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams13) != null) {
                        marginLayoutParams2.topMargin = (int) C938603ev.LIZ(0);
                        ViewGroup viewGroup3 = this.LJIIJJI;
                        if (viewGroup3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, marginLayoutParams2);
                        }
                    }
                } else {
                    this.LJFF.LIZ(searchAggregateCommodity, this.LJJIFFI);
                    this.LJI.setVisibility(8);
                    this.LJII.setVisibility(8);
                    ViewGroup viewGroup4 = this.LJIIJJI;
                    ViewGroup.LayoutParams layoutParams14 = viewGroup4 != null ? viewGroup4.getLayoutParams() : null;
                    if ((layoutParams14 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams14) != null) {
                        marginLayoutParams.topMargin = (int) C938603ev.LIZ(0);
                        ViewGroup viewGroup5 = this.LJIIJJI;
                        if (viewGroup5 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup5, marginLayoutParams);
                        }
                    }
                }
            } else {
                this.LJI.LIZ(searchAggregateCommodity, false, false);
                NewerPriceContainer newerPriceContainer = this.LJI;
                ViewGroup.LayoutParams layoutParams15 = newerPriceContainer != null ? newerPriceContainer.getLayoutParams() : null;
                if ((layoutParams15 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams15) != null) {
                    Commodity commodity13 = searchAggregateCommodity.getCommodity();
                    marginLayoutParams5.topMargin = (commodity13 == null || commodity13.getRecommendInfo() == null) ? 0 : (int) C938603ev.LIZ(8);
                }
                this.LJFF.LJ();
                this.LJII.setVisibility(8);
                ViewGroup viewGroup6 = this.LJIIIIZZ;
                ViewGroup.LayoutParams layoutParams16 = viewGroup6 != null ? viewGroup6.getLayoutParams() : null;
                if ((layoutParams16 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams16) != null) {
                    layoutParams2.topToBottom = R.id.r_d_res_0x7f0a785b;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) C938603ev.LIZ(6);
                    ViewGroup viewGroup7 = this.LJIIIIZZ;
                    if (viewGroup7 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup7, layoutParams2);
                    }
                }
                ViewGroup viewGroup8 = this.LJIIJJI;
                ViewGroup.LayoutParams layoutParams17 = viewGroup8 != null ? viewGroup8.getLayoutParams() : null;
                if ((layoutParams17 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams17) != null) {
                    marginLayoutParams4.topMargin = (int) C938603ev.LIZ(0);
                    ViewGroup viewGroup9 = this.LJIIJJI;
                    if (viewGroup9 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup9, marginLayoutParams4);
                    }
                }
            }
        } else {
            this.LJI.LIZ(searchAggregateCommodity, false, true);
            NewerPriceContainer newerPriceContainer2 = this.LJI;
            ViewGroup.LayoutParams layoutParams18 = newerPriceContainer2 != null ? newerPriceContainer2.getLayoutParams() : null;
            if ((layoutParams18 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams14 = (ViewGroup.MarginLayoutParams) layoutParams18) != null) {
                Commodity commodity14 = searchAggregateCommodity.getCommodity();
                marginLayoutParams14.topMargin = (commodity14 == null || commodity14.getRecommendInfo() == null) ? 0 : (int) C938603ev.LIZ(8);
            }
            this.LJFF.LJ();
            this.LJII.setVisibility(8);
            ViewGroup viewGroup10 = this.LJIIIIZZ;
            ViewGroup.LayoutParams layoutParams19 = viewGroup10 != null ? viewGroup10.getLayoutParams() : null;
            if ((layoutParams19 instanceof ConstraintLayout.LayoutParams) && (layoutParams8 = (ConstraintLayout.LayoutParams) layoutParams19) != null) {
                layoutParams8.topToBottom = R.id.r_d_res_0x7f0a785b;
                ((ViewGroup.MarginLayoutParams) layoutParams8).topMargin = (int) C938603ev.LIZ(0);
                ViewGroup viewGroup11 = this.LJIIIIZZ;
                if (viewGroup11 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup11, layoutParams8);
                }
            }
            ViewGroup viewGroup12 = this.LJIIJJI;
            ViewGroup.LayoutParams layoutParams20 = viewGroup12 != null ? viewGroup12.getLayoutParams() : null;
            if ((layoutParams20 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams13 = (ViewGroup.MarginLayoutParams) layoutParams20) != null) {
                marginLayoutParams13.topMargin = (int) C938603ev.LIZ(6);
                ViewGroup viewGroup13 = this.LJIIJJI;
                if (viewGroup13 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup13, marginLayoutParams13);
                }
            }
        }
        Commodity commodity15 = searchAggregateCommodity.getCommodity();
        if ((commodity15 != null ? commodity15.getAdLabel() : null) == null) {
            Commodity commodity16 = searchAggregateCommodity.getCommodity();
            if (commodity16 != null && commodity16.getRights() != null) {
                if (zLIZ) {
                    this.LJIIIZ.setVisibility(8);
                    this.LJIIL.setVisibility(0);
                    searchCouponContainer = this.LJIIL;
                } else {
                    this.LJIIIZ.setVisibility(0);
                    this.LJIIL.setVisibility(8);
                    searchCouponContainer = this.LJIIIZ;
                }
                Commodity commodity17 = searchAggregateCommodity.getCommodity();
                if (commodity17 != null && Intrinsics.areEqual(commodity17.getNeedConfigUnifiedPadding(), Boolean.TRUE)) {
                    searchCouponContainer.g = true;
                    searchCouponContainer.j = Boolean.TRUE;
                }
                Commodity commodity18 = searchAggregateCommodity.getCommodity();
                searchCouponContainer.setCoupons(commodity18 != null ? commodity18.getRights() : null);
                this.LJIIIIZZ.setVisibility(0);
                this.LJIIJ.setVisibility(8);
                this.LJIILIIL.setVisibility(8);
            } else {
                this.LJIIIIZZ.setVisibility(8);
            }
        } else {
            if (zLIZ) {
                this.LJIIJ.setVisibility(8);
                this.LJIILIIL.setVisibility(0);
            } else {
                this.LJIIJ.setVisibility(0);
                this.LJIILIIL.setVisibility(8);
            }
            int iIntValue2 = 10;
            if (C0YK4.LIZ(searchAggregateCommodity)) {
                SearchAdCouponContainer searchAdCouponContainer = this.LJIILIIL;
                Commodity commodity19 = searchAggregateCommodity.getCommodity();
                searchAdCouponContainer.setCouponTextSize(C938603ev.LIZ((commodity19 == null || (adLabel4 = commodity19.getAdLabel()) == null || (textSize4 = adLabel4.getTextSize()) == null) ? 10 : textSize4.intValue()));
                SearchAdCouponContainer searchAdCouponContainer2 = this.LJIILIIL;
                Commodity commodity20 = searchAggregateCommodity.getCommodity();
                if (commodity20 != null && (adLabel3 = commodity20.getAdLabel()) != null && (textSize3 = adLabel3.getTextSize()) != null) {
                    iIntValue2 = textSize3.intValue();
                }
                searchAdCouponContainer2.setCouponLineHeight((int) C938603ev.LIZ(iIntValue2 + 4));
            } else {
                SearchAdCouponContainer searchAdCouponContainer3 = this.LJIIJ;
                Commodity commodity21 = searchAggregateCommodity.getCommodity();
                searchAdCouponContainer3.setCouponTextSize(C938603ev.LIZ((commodity21 == null || (adLabel2 = commodity21.getAdLabel()) == null || (textSize2 = adLabel2.getTextSize()) == null) ? 10 : textSize2.intValue()));
                SearchAdCouponContainer searchAdCouponContainer4 = this.LJIIJ;
                Commodity commodity22 = searchAggregateCommodity.getCommodity();
                if (commodity22 != null && (adLabel = commodity22.getAdLabel()) != null && (textSize = adLabel.getTextSize()) != null) {
                    iIntValue2 = textSize.intValue();
                }
                searchAdCouponContainer4.setCouponLineHeight((int) C938603ev.LIZ(iIntValue2 + 4));
            }
            SearchAdCouponContainer searchAdCouponContainer5 = zLIZ ? this.LJIILIIL : this.LJIIJ;
            Commodity commodity23 = searchAggregateCommodity.getCommodity();
            if (commodity23 != null && Intrinsics.areEqual(commodity23.getNeedConfigUnifiedPadding(), Boolean.TRUE)) {
                searchAdCouponContainer5.setCouponsVerPadding(0);
                searchAdCouponContainer5.j = Boolean.TRUE;
            }
            Commodity commodity24 = searchAggregateCommodity.getCommodity();
            searchAdCouponContainer5.o = commodity24 != null ? commodity24.getAdLabel() : null;
            searchAdCouponContainer5.n = z;
            Commodity commodity25 = searchAggregateCommodity.getCommodity();
            searchAdCouponContainer5.setCoupons(commodity25 != null ? commodity25.getRights() : null);
            this.LJIIIIZZ.setVisibility(0);
            searchAdCouponContainer5.setVisibility(0);
            this.LJIIIZ.setVisibility(8);
            this.LJIIL.setVisibility(8);
        }
        Commodity commodity26 = searchAggregateCommodity.getCommodity();
        if (commodity26 == null || (shoppingCart = commodity26.getShoppingCart()) == null || (((commodity2 = searchAggregateCommodity.getCommodity()) != null && (searchWordRegion = commodity2.getSearchWordRegion()) != null && searchWordRegion.getSearchWordList() != null) || (((commodity3 = searchAggregateCommodity.getCommodity()) != null && (recommendInfo5 = commodity3.getRecommendInfo()) != null && recommendInfo5.getComparePriceInfo() != null) || (commodity4 = searchAggregateCommodity.getCommodity()) == null || (recommendInfo4 = commodity4.getRecommendInfo()) == null || recommendInfo4.getShopInfo() == null))) {
            this.LJIILJJIL.setVisibility(8);
        } else {
            SmartImageView smartImageView = this.LJIILJJIL;
            smartImageView.setVisibility(0);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsJVMKt.listOf(shoppingCart.getIconUrl())));
            lightenImageRequestBuilderLoad.callerId("SearchCommodityBottomContent");
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS14S0400000_21(this, searchAggregateCommodity, shoppingCart, smartImageView, 1));
        }
        Commodity commodity27 = searchAggregateCommodity.getCommodity();
        if (commodity27 != null && Intrinsics.areEqual(commodity27.getNeedConfigUnifiedPadding(), Boolean.TRUE)) {
            this.LJIIZILJ.LJFF = Float.valueOf(11.0f);
        }
        C0YMG c0ymg = this.LJIIZILJ;
        Commodity commodity28 = searchAggregateCommodity.getCommodity();
        c0ymg.LIZ(commodity28 != null ? commodity28.getRecommendInfo() : null, itemMobParam, searchAggregateCommodity.getVersion());
        Commodity commodity29 = searchAggregateCommodity.getCommodity();
        if (commodity29 != null && Intrinsics.areEqual(commodity29.getNeedConfigUnifiedPadding(), Boolean.TRUE)) {
            ((SearchHangingWordContainer) this.LJIL.getValue()).LIZIZ().setWordVerMargin(2);
        }
        ((SearchHangingWordContainer) this.LJIL.getValue()).LIZ(searchAggregateCommodity, num);
        ((BiddingInformationContainer) this.LJJ.getValue()).LIZ(searchAggregateCommodity);
        ((ComparePriceEntranceContainer) this.LJJI.getValue()).LIZ(searchAggregateCommodity, false);
        Commodity commodity30 = searchAggregateCommodity.getCommodity();
        if (commodity30 != null && Intrinsics.areEqual(commodity30.getNeedConfigUnifiedPadding(), Boolean.TRUE)) {
            ViewGroup.LayoutParams layoutParams21 = this.LJ.getLayoutParams();
            if ((layoutParams21 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams12 = (ViewGroup.MarginLayoutParams) layoutParams21) != null) {
                marginLayoutParams12.topMargin = (int) C938603ev.LIZ(4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJ, marginLayoutParams12);
            }
            ViewGroup viewGroup14 = this.LJIJ;
            ViewGroup.LayoutParams layoutParams22 = viewGroup14 != null ? viewGroup14.getLayoutParams() : null;
            if ((layoutParams22 instanceof ConstraintLayout.LayoutParams) && (layoutParams7 = (ConstraintLayout.LayoutParams) layoutParams22) != null) {
                Commodity commodity31 = searchAggregateCommodity.getCommodity();
                if (IMExtensionsKt.isNonNullOrEmpty((commodity31 == null || (recommendInfo3 = commodity31.getRecommendInfo()) == null || (commonInfo = recommendInfo3.getCommonInfo()) == null) ? null : commonInfo.getSchema())) {
                    ((ViewGroup.MarginLayoutParams) layoutParams7).topMargin = (int) C938603ev.LIZ(4);
                    ((ViewGroup.MarginLayoutParams) layoutParams7).bottomMargin = (int) C938603ev.LIZ(6);
                } else {
                    ((ViewGroup.MarginLayoutParams) layoutParams7).topMargin = (int) C938603ev.LIZ(4);
                    ((ViewGroup.MarginLayoutParams) layoutParams7).bottomMargin = (int) C938603ev.LIZ(4);
                }
                layoutParams7.topToBottom = C0YK4.LIZ(searchAggregateCommodity) ? R.id.wd : R.id.ej2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIJ, layoutParams7);
            }
            RecommendPriceContainer recommendPriceContainer = this.LJIJJ;
            ViewGroup.LayoutParams layoutParams23 = recommendPriceContainer != null ? recommendPriceContainer.getLayoutParams() : null;
            ConstraintLayout.LayoutParams layoutParams24 = layoutParams23 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams23 : null;
            int i = R.id.r_7_res_0x7f0a78f5;
            if (layoutParams24 != null) {
                layoutParams24.topToBottom = R.id.r_7_res_0x7f0a78f5;
                layoutParams24.bottomToTop = R.id.e_4_res_0x7f0a263d;
                ((ViewGroup.MarginLayoutParams) layoutParams24).topMargin = (int) C938603ev.LIZ(3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIJJ, layoutParams24);
            }
            SearchHangingWordContainer searchHangingWordContainer = (SearchHangingWordContainer) this.LJIL.getValue();
            ViewGroup.LayoutParams layoutParams25 = (searchHangingWordContainer == null || (hangingWordsContainerLayoutLIZIZ2 = searchHangingWordContainer.LIZIZ()) == null) ? null : hangingWordsContainerLayoutLIZIZ2.getLayoutParams();
            if ((layoutParams25 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams11 = (ViewGroup.MarginLayoutParams) layoutParams25) != null) {
                marginLayoutParams11.topMargin = (int) C938603ev.LIZ(4);
                SearchHangingWordContainer searchHangingWordContainer2 = (SearchHangingWordContainer) this.LJIL.getValue();
                if (searchHangingWordContainer2 != null && (hangingWordsContainerLayoutLIZIZ = searchHangingWordContainer2.LIZIZ()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hangingWordsContainerLayoutLIZIZ, marginLayoutParams11);
                }
            }
            if (C0YK4.LIZ(searchAggregateCommodity)) {
                ViewGroup.LayoutParams layoutParams26 = this.LJI.getLayoutParams();
                if ((layoutParams26 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams10 = (ViewGroup.MarginLayoutParams) layoutParams26) != null) {
                    marginLayoutParams10.topMargin = (int) C938603ev.LIZ(4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJI, marginLayoutParams10);
                }
                this.LJI.setPriceAndSalesGap((int) C938603ev.LIZ(6));
                ViewGroup.LayoutParams layoutParams27 = this.LJIIIIZZ.getLayoutParams();
                if ((layoutParams27 instanceof ConstraintLayout.LayoutParams) && (layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams27) != null) {
                    layoutParams6.topToBottom = R.id.r_d_res_0x7f0a785b;
                    ((ViewGroup.MarginLayoutParams) layoutParams6).topMargin = (int) C938603ev.LIZ(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIIIIZZ, layoutParams6);
                }
                ViewGroup.LayoutParams layoutParams28 = this.LJIIJJI.getLayoutParams();
                if ((layoutParams28 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams9 = (ViewGroup.MarginLayoutParams) layoutParams28) != null) {
                    marginLayoutParams9.topMargin = (int) C938603ev.LIZ(4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIIJJI, marginLayoutParams9);
                    return;
                }
                return;
            }
            if (C0YK4.LIZJ(searchAggregateCommodity)) {
                ViewGroup.LayoutParams layoutParams29 = this.LJI.getLayoutParams();
                if ((layoutParams29 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams8 = (ViewGroup.MarginLayoutParams) layoutParams29) != null) {
                    marginLayoutParams8.topMargin = (int) C938603ev.LIZ(4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJI, marginLayoutParams8);
                }
                this.LJI.setPriceAndSalesGap((int) C938603ev.LIZ(6));
                ViewGroup.LayoutParams layoutParams30 = this.LJIIIIZZ.getLayoutParams();
                if ((layoutParams30 instanceof ConstraintLayout.LayoutParams) && (layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams30) != null) {
                    layoutParams5.topToBottom = R.id.r_d_res_0x7f0a785b;
                    ((ViewGroup.MarginLayoutParams) layoutParams5).topMargin = (int) C938603ev.LIZ(4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIIIIZZ, layoutParams5);
                    return;
                }
                return;
            }
            if (C0YK4.LIZIZ(searchAggregateCommodity)) {
                BidPriceContainer bidPriceContainer2 = this.LJII;
                DuxTextView duxTextView3 = bidPriceContainer2.d;
                if (duxTextView3 != null) {
                    duxTextView3.setTextSize(10.0f);
                }
                DuxTextView duxTextView4 = bidPriceContainer2.e;
                if (duxTextView4 != null) {
                    duxTextView4.setTextSize(10.0f);
                }
                ViewGroup.LayoutParams layoutParams31 = this.LJII.getLayoutParams();
                if ((layoutParams31 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams7 = (ViewGroup.MarginLayoutParams) layoutParams31) != null) {
                    Commodity commodity32 = searchAggregateCommodity.getCommodity();
                    if (commodity32 != null && commodity32.getRecommendInfo() != null) {
                        iLIZ = (int) C938603ev.LIZ(4);
                    }
                    marginLayoutParams7.topMargin = iLIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJII, marginLayoutParams7);
                }
                ViewGroup.LayoutParams layoutParams32 = this.LJIIIIZZ.getLayoutParams();
                if ((layoutParams32 instanceof ConstraintLayout.LayoutParams) && (layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams32) != null) {
                    layoutParams4.topToBottom = R.id.by8;
                    ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = (int) C938603ev.LIZ(4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIIIIZZ, layoutParams4);
                    return;
                }
                return;
            }
            Commodity commodity33 = searchAggregateCommodity.getCommodity();
            boolean z2 = (commodity33 == null || commodity33.getRecommendPrice() == null) ? false : true;
            ViewGroup.LayoutParams layoutParams33 = this.LJIIIIZZ.getLayoutParams();
            if ((layoutParams33 instanceof ConstraintLayout.LayoutParams) && (layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams33) != null) {
                if (z2) {
                    i = R.id.vl__res_0x7f0a8dbb;
                }
                layoutParams3.topToBottom = i;
                ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = z2 ? 0 : (int) C938603ev.LIZ(3);
                ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = (int) C938603ev.LIZ(4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIIIIZZ, layoutParams3);
            }
            ViewGroup viewGroup15 = this.LJIILLIIL;
            ViewGroup.LayoutParams layoutParams34 = viewGroup15 != null ? viewGroup15.getLayoutParams() : null;
            if ((layoutParams34 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams34) != null) {
                Commodity commodity34 = searchAggregateCommodity.getCommodity();
                if ((commodity34 != null && (recommendInfo2 = commodity34.getRecommendInfo()) != null && recommendInfo2.getCommonInfo() != null) || ((commodity = searchAggregateCommodity.getCommodity()) != null && (recommendInfo = commodity.getRecommendInfo()) != null && recommendInfo.getIconRecommendendArea() != null)) {
                    fLIZ = C938603ev.LIZ(3);
                } else {
                    fLIZ = C938603ev.LIZ(0);
                }
                marginLayoutParams6.topMargin = (int) fLIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIILLIIL, marginLayoutParams6);
            }
        }
    }

    public C0YMF(ViewGroup bottomContainer, CommodityContentRecommendListener listener, Integer num, Function0 function0) {
        Intrinsics.checkNotNullParameter(bottomContainer, "bottomContainer");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = bottomContainer;
        this.LIZIZ = listener;
        this.LIZJ = num;
        this.LIZLLL = function0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id.ej2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        CustomEllipsisTextView customEllipsisTextView = (CustomEllipsisTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJ = customEllipsisTextView;
        C876510YJy c876510YJy = new C876510YJy(bottomContainer, num);
        Typeface DEFAULT = Typeface.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
        c876510YJy.LJII.setExtraTypeFace(DEFAULT);
        this.LJFF = c876510YJy;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id.r_d_res_0x7f0a785b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJI = (NewerPriceContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id.by8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJII = (BidPriceContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id.e_4_res_0x7f0a263d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIIIIZZ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id.v___res_0x7f0a9203);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        SearchCouponContainer searchCouponContainer = (SearchCouponContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.LJIIIZ = searchCouponContainer;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id._2f_res_0x7f0a04c6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        SearchAdCouponContainer searchAdCouponContainer = (SearchAdCouponContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.LJIIJ = searchAdCouponContainer;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id.wd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJIIJJI = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id.wy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        SearchCouponContainer searchCouponContainer2 = (SearchCouponContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.LJIIL = searchCouponContainer2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id.vq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        SearchAdCouponContainer searchAdCouponContainer2 = (SearchAdCouponContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.LJIILIIL = searchAdCouponContainer2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id.bw2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.LJIILJJIL = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        ViewGroup recommendContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id.vk__res_0x7f0a8d90);
        this.LJIILL = recommendContainer;
        this.LJIILLIIL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id.r_7_res_0x7f0a78f5);
        Intrinsics.checkNotNullExpressionValue(recommendContainer, "recommendContainer");
        this.LJIIZILJ = new C0YMG(recommendContainer, listener, num);
        ViewGroup recommendContainerNew = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id.vk__res_0x7f0a8d91);
        this.LJIJ = recommendContainerNew;
        this.LJIJI = (IconRecommendLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id.k1e);
        this.LJIJJ = (RecommendPriceContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id.vl__res_0x7f0a8dbb);
        Intrinsics.checkNotNullExpressionValue(recommendContainerNew, "recommendContainerNew");
        this.LJIJJLI = new C0YMJ(recommendContainerNew, listener, num);
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 244));
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 242));
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 243));
        searchCouponContainer.setCouponTextSize(UnitUtils.sp2px(10.0d));
        searchCouponContainer.setCouponLineHeight(UnitUtils.sp2px(14.0d));
        searchCouponContainer2.setCouponTextSize(UnitUtils.sp2px(10.0d));
        searchCouponContainer2.setCouponLineHeight(UnitUtils.sp2px(14.0d));
        searchCouponContainer.setListener(new C0YMY() { // from class: X.0YMK
            @Override // X.C0YMY
            public final void LIZ(List<String> list, List<String> list2) {
                this.LIZ.LIZIZ.LJIIJ(list);
                this.LIZ.LIZIZ.LJII(list2);
            }
        });
        searchAdCouponContainer.setListener(new C0YMY() { // from class: X.0YML
            @Override // X.C0YMY
            public final void LIZ(List<String> list, List<String> list2) {
                this.LIZ.LIZIZ.LJIIJ(list);
                this.LIZ.LIZIZ.LJII(list2);
            }
        });
        searchCouponContainer2.setListener(new C0YMY() { // from class: X.0YMM
            @Override // X.C0YMY
            public final void LIZ(List<String> list, List<String> list2) {
                this.LIZ.LIZIZ.LJIIJ(list);
                this.LIZ.LIZIZ.LJII(list2);
            }
        });
        searchAdCouponContainer2.setListener(new C0YMY() { // from class: X.0YMN
            @Override // X.C0YMY
            public final void LIZ(List<String> list, List<String> list2) {
                this.LIZ.LIZIZ.LJIIJ(list);
                this.LIZ.LIZIZ.LJII(list2);
            }
        });
        ((ConstraintHelper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomContainer, R.id.umc)).setReferencedIds(new int[]{R.id.ej2, R.id.k1e});
        TextViewCompat.setLineHeight(customEllipsisTextView, UnitUtils.sp2px(19.6d));
        BstSDK.LIZ(recommendContainer);
        BstSDK.LIZ(recommendContainerNew);
    }
}
