package X;

import Y.ACListenerS14S0400000_21;
import Y.ACListenerS29S1100000_2;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.BiddingInformationContainer;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.ComparePriceEntranceContainer;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.IconRecommendLayout;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.SearchHangingWordContainer;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.CommodityAdLabel;
import com.ss.android.ugc.aweme.discover.model.CommoditySearchWordRegion;
import com.ss.android.ugc.aweme.discover.model.CommonText;
import com.ss.android.ugc.aweme.discover.model.Coupon;
import com.ss.android.ugc.aweme.discover.model.IconRecommendendArea;
import com.ss.android.ugc.aweme.discover.model.PriceStrengthenInfo;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.ShopInfo;
import com.ss.android.ugc.aweme.discover.model.ShoppingCart;
import com.ss.android.ugc.aweme.feed.model.search.SearchCommodityTagInfo;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.widget.BidPriceContainer;
import com.ss.android.ugc.aweme.widget.CustomEllipsisTextView;
import com.ss.android.ugc.aweme.widget.NewerPriceContainer;
import com.ss.android.ugc.aweme.widget.PriceStrengthenContainer;
import com.ss.android.ugc.aweme.widget.PriceWithExtraInfoTextView;
import com.ss.android.ugc.aweme.widget.RecommendPriceContainer;
import com.ss.android.ugc.aweme.widget.SearchCouponContainer;
import com.ss.android.ugc.aweme.widget.commercialize.SearchAdCouponContainer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0YME, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YME {
    public static final /* synthetic */ int LJJIIZI = 0;
    public final ViewGroup LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final RecommendListener LIZLLL;
    public final Integer LJ;
    public final Function0<Unit> LJFF;
    public final CustomEllipsisTextView LJI;
    public final SearchCouponContainer LJII;
    public final SearchCouponContainer LJIIIIZZ;
    public final RecommendPriceContainer LJIIIZ;
    public final SearchAdCouponContainer LJIIJ;
    public final SearchAdCouponContainer LJIIJJI;
    public final SmartImageView LJIIL;
    public final NewerPriceContainer LJIILIIL;
    public final BidPriceContainer LJIILJJIL;
    public final PriceStrengthenContainer LJIILL;
    public final FrameLayout LJIILLIIL;
    public final FrameLayout LJIIZILJ;
    public final View LJIJ;
    public final IconRecommendLayout LJIJI;
    public final C876510YJy LJIJJ;
    public final ViewGroup LJIJJLI;
    public final C0YMJ LJIL;
    public final C0YMH LJJ;
    public final Lazy LJJI;
    public final Lazy LJJIFFI;
    public final Lazy LJJII;
    public ItemMobParam LJJIII;
    public String LJJIIJ;
    public int LJJIIJZLJL;
    public int LJJIIZ;

    public void LIZ(final SearchAggregateCommodity searchAggregateCommodity, ItemMobParam itemMobParam, boolean z, Integer num) throws NumberFormatException {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        RelativeLayout.LayoutParams layoutParams3;
        RelativeLayout.LayoutParams layoutParams4;
        RelativeLayout.LayoutParams layoutParams5;
        RelativeLayout.LayoutParams layoutParams6;
        CommonText priceSuffix;
        CommonText pricePrefix;
        int iIntValue;
        RelativeLayout.LayoutParams layoutParams7;
        RelativeLayout.LayoutParams layoutParams8;
        List<Coupon> rights;
        String text;
        Integer numValueOf;
        PriceStrengthenInfo priceStrengthInfo;
        PriceStrengthenInfo priceStrengthInfo2;
        PriceStrengthenInfo priceStrengthInfo3;
        ViewGroup.LayoutParams layoutParams9;
        Integer height;
        Integer width;
        PriceStrengthenInfo priceStrengthInfo4;
        ViewGroup.LayoutParams layoutParams10;
        Integer height2;
        Integer width2;
        PriceStrengthenInfo priceStrengthInfo5;
        ViewGroup.LayoutParams layoutParams11;
        Integer height3;
        SearchCouponContainer searchCouponContainer;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ShoppingCart shoppingCart;
        Commodity commodity;
        Commodity commodity2;
        Commodity commodity3;
        ProductRecommendInfo recommendInfo;
        ProductRecommendInfo singleRecommendInfo;
        CommoditySearchWordRegion searchWordRegion;
        Coupon recommendPrice;
        List<Coupon> rights2;
        SearchAdCouponContainer searchAdCouponContainer;
        CommodityAdLabel adLabel;
        Integer textSize;
        CommodityAdLabel adLabel2;
        Integer textSize2;
        CommodityAdLabel adLabel3;
        Integer textSize3;
        CommodityAdLabel adLabel4;
        Integer textSize4;
        RelativeLayout.LayoutParams layoutParams12;
        RelativeLayout.LayoutParams layoutParams13;
        ProductRecommendInfo singleRecommendInfo2;
        List<SearchCommodityTagInfo> tagInfos;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        this.LJJIII = itemMobParam;
        this.LJJIIJ = C0YNF.LJIIIIZZ(searchAggregateCommodity);
        if (searchAggregateCommodity.getStyleType() == 1) {
            C876510YJy c876510YJy = this.LJIJJ;
            Commodity commodity4 = searchAggregateCommodity.getCommodity();
            c876510YJy.LIZJ = (commodity4 == null || !Intrinsics.areEqual(commodity4.getNeedConfigUnifiedPadding(), Boolean.TRUE)) ? 12.0f : 10.0f;
            Commodity commodity5 = searchAggregateCommodity.getCommodity();
            c876510YJy.LIZLLL = (commodity5 == null || !Intrinsics.areEqual(commodity5.getNeedConfigUnifiedPadding(), Boolean.TRUE)) ? 20.0f : 18.0f;
            c876510YJy.LJ = 12.0f;
            Commodity commodity6 = searchAggregateCommodity.getCommodity();
            c876510YJy.LJFF = (commodity6 == null || !Intrinsics.areEqual(commodity6.getNeedConfigUnifiedPadding(), Boolean.TRUE)) ? 12.0f : 10.0f;
            Typeface DEFAULT = Typeface.DEFAULT;
            Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
            c876510YJy.LJII.setExtraTypeFace(DEFAULT);
            Commodity commodity7 = searchAggregateCommodity.getCommodity();
            c876510YJy.LJI = (int) ((commodity7 == null || !Intrinsics.areEqual(commodity7.getNeedConfigUnifiedPadding(), Boolean.TRUE)) ? C938603ev.LIZ(4) : C938603ev.LIZ(2));
            Commodity commodity8 = searchAggregateCommodity.getCommodity();
            if (commodity8 != null && Intrinsics.areEqual(commodity8.getNeedConfigUnifiedPadding(), Boolean.TRUE)) {
                this.LJI.setTextSize(2, 14.0f);
                TextViewCompat.setLineHeight(this.LJI, UnitUtils.sp2px(16.0d));
            } else {
                this.LJI.setTextSize(2, 15.0f);
                TextViewCompat.setLineHeight(this.LJI, UnitUtils.sp2px(19.6d));
            }
            this.LJJIIJZLJL = (int) C938603ev.LIZ(1);
        }
        Commodity commodity9 = searchAggregateCommodity.getCommodity();
        String name = commodity9 != null ? commodity9.getName() : null;
        Integer num2 = this.LJ;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            CustomEllipsisTextView customEllipsisTextView = this.LJI;
            Context context = customEllipsisTextView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            customEllipsisTextView.setTextColor(C1184560gp1.LIZIZ(context, R.color.TextPrimary, iIntValue2, false));
        }
        this.LJI.setText(name);
        this.LJI.setDisableEllipsis(true);
        this.LJI.setEnableBreakWord(false);
        Commodity commodity10 = searchAggregateCommodity.getCommodity();
        if (commodity10 != null && (tagInfos = commodity10.getTagInfos()) != null && !tagInfos.isEmpty()) {
            float fLIZ = 0 - C938603ev.LIZ(24);
            if (fLIZ <= 0.0f) {
                fLIZ = C0YN2.LJI(this.LJI).LIZ;
            }
            ArrayList arrayList = new ArrayList();
            for (SearchCommodityTagInfo searchCommodityTagInfo : tagInfos) {
                UrlModel urlModel = new UrlModel();
                urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(searchCommodityTagInfo.getIcon()));
                arrayList.add(urlModel);
            }
            C834990WiU.LIZIZ(arrayList, name, 14.0f, fLIZ, this.LJI);
        }
        Commodity commodity11 = searchAggregateCommodity.getCommodity();
        IconRecommendendArea iconRecommendendArea = (commodity11 == null || (singleRecommendInfo2 = commodity11.getSingleRecommendInfo()) == null) ? null : singleRecommendInfo2.getIconRecommendendArea();
        int i = 8;
        if (iconRecommendendArea != null) {
            this.LJIJI.setVisibility(0);
            this.LJIJI.setUiMode(this.LJ);
            this.LJIJI.LIZ(iconRecommendendArea);
            String schema = iconRecommendendArea.getSchema();
            if (schema != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIJI, new ACListenerS29S1100000_2(this, schema, 15));
                this.LIZLLL.onIconRecommendAreaShopShow();
            }
        } else {
            this.LJIJI.setVisibility(8);
        }
        boolean zLIZ = C0YK4.LIZ(searchAggregateCommodity);
        if (!zLIZ) {
            Commodity commodity12 = searchAggregateCommodity.getCommodity();
            if (!C0YK4.LIZLLL(commodity12 != null ? commodity12.getSinglePriceAreaType() : null)) {
                if (!C0YK4.LIZJ(searchAggregateCommodity)) {
                    if (C0YK4.LIZIZ(searchAggregateCommodity)) {
                        BidPriceContainer bidPriceContainer = this.LJIILJJIL;
                        DuxTextView duxTextView = bidPriceContainer.d;
                        if (duxTextView != null) {
                            duxTextView.setTextSize(12.0f);
                        }
                        DuxTextView duxTextView2 = bidPriceContainer.e;
                        if (duxTextView2 != null) {
                            duxTextView2.setTextSize(11.0f);
                        }
                        this.LJIILJJIL.LIZ(searchAggregateCommodity, this.LJ);
                        ViewGroup.LayoutParams layoutParams14 = this.LJIILLIIL.getLayoutParams();
                        if ((layoutParams14 instanceof RelativeLayout.LayoutParams) && (layoutParams4 = (RelativeLayout.LayoutParams) layoutParams14) != null) {
                            layoutParams4.addRule(3, R.id.by8);
                            layoutParams4.topMargin = (int) C938603ev.LIZ(4);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIILLIIL, layoutParams4);
                        }
                        FrameLayout frameLayout = this.LJIIZILJ;
                        ViewGroup.LayoutParams layoutParams15 = frameLayout != null ? frameLayout.getLayoutParams() : null;
                        if ((layoutParams15 instanceof RelativeLayout.LayoutParams) && (layoutParams3 = (RelativeLayout.LayoutParams) layoutParams15) != null) {
                            layoutParams3.topMargin = (int) C938603ev.LIZ(0);
                            FrameLayout frameLayout2 = this.LJIIZILJ;
                            if (frameLayout2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams3);
                            }
                        }
                        this.LJIJJ.LJ();
                        i = 8;
                        this.LJIILIIL.setVisibility(8);
                        PriceStrengthenContainer priceStrengthenContainer = this.LJIILL;
                        if (priceStrengthenContainer != null) {
                            priceStrengthenContainer.setVisibility(8);
                        }
                    } else {
                        this.LJIJJ.LIZ(searchAggregateCommodity, this.LJJIII);
                        Commodity commodity13 = searchAggregateCommodity.getCommodity();
                        boolean z2 = (commodity13 == null || commodity13.getRecommendPrice() == null) ? false : true;
                        ViewGroup.LayoutParams layoutParams16 = this.LJIILLIIL.getLayoutParams();
                        if ((layoutParams16 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams16) != null) {
                            layoutParams2.addRule(3, z2 ? R.id.vl__res_0x7f0a8dbb : R.id.wt7);
                            layoutParams2.topMargin = z2 ? 0 : (int) C938603ev.LIZ(2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIILLIIL, layoutParams2);
                        }
                        FrameLayout frameLayout3 = this.LJIIZILJ;
                        ViewGroup.LayoutParams layoutParams17 = frameLayout3 != null ? frameLayout3.getLayoutParams() : null;
                        if ((layoutParams17 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams17) != null) {
                            layoutParams.topMargin = (int) C938603ev.LIZ(0);
                            FrameLayout frameLayout4 = this.LJIIZILJ;
                            if (frameLayout4 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout4, layoutParams);
                            }
                        }
                        i = 8;
                        this.LJIILIIL.setVisibility(8);
                        this.LJIILJJIL.setVisibility(8);
                        PriceStrengthenContainer priceStrengthenContainer2 = this.LJIILL;
                        if (priceStrengthenContainer2 != null) {
                            priceStrengthenContainer2.setVisibility(8);
                        }
                    }
                } else {
                    this.LJIILIIL.LIZ(searchAggregateCommodity, true, false);
                    FrameLayout frameLayout5 = this.LJIILLIIL;
                    ViewGroup.LayoutParams layoutParams18 = frameLayout5 != null ? frameLayout5.getLayoutParams() : null;
                    if ((layoutParams18 instanceof RelativeLayout.LayoutParams) && (layoutParams6 = (RelativeLayout.LayoutParams) layoutParams18) != null) {
                        layoutParams6.addRule(3, R.id.r_d_res_0x7f0a785b);
                        layoutParams6.topMargin = (int) C938603ev.LIZ(4);
                        FrameLayout frameLayout6 = this.LJIILLIIL;
                        if (frameLayout6 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout6, layoutParams6);
                        }
                    }
                    FrameLayout frameLayout7 = this.LJIIZILJ;
                    ViewGroup.LayoutParams layoutParams19 = frameLayout7 != null ? frameLayout7.getLayoutParams() : null;
                    if ((layoutParams19 instanceof RelativeLayout.LayoutParams) && (layoutParams5 = (RelativeLayout.LayoutParams) layoutParams19) != null) {
                        layoutParams5.topMargin = (int) C938603ev.LIZ(0);
                        FrameLayout frameLayout8 = this.LJIIZILJ;
                        if (frameLayout8 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout8, layoutParams5);
                        }
                    }
                    this.LJIJJ.LJ();
                    i = 8;
                    this.LJIILJJIL.setVisibility(8);
                    PriceStrengthenContainer priceStrengthenContainer3 = this.LJIILL;
                    if (priceStrengthenContainer3 != null) {
                        priceStrengthenContainer3.setVisibility(8);
                    }
                }
            } else {
                PriceStrengthenContainer priceStrengthenContainer4 = this.LJIILL;
                priceStrengthenContainer4.getClass();
                priceStrengthenContainer4.setVisibility(0);
                Commodity commodity14 = searchAggregateCommodity.getCommodity();
                if (commodity14 != null) {
                    priceStrengthenContainer4.LIZIZ(priceStrengthenContainer4.c, commodity14.getSales());
                }
                Commodity commodity15 = searchAggregateCommodity.getCommodity();
                if (commodity15 != null && (priceStrengthInfo5 = commodity15.getPriceStrengthInfo()) != null) {
                    PriceStrengthenContainer.LIZ(priceStrengthenContainer4.d, priceStrengthInfo5.getPriceTrendBg());
                    SmartImageView smartImageView = priceStrengthenContainer4.d;
                    if (smartImageView != null && (layoutParams11 = smartImageView.getLayoutParams()) != null) {
                        UrlModel priceTrendBg = priceStrengthInfo5.getPriceTrendBg();
                        layoutParams11.height = DimensUtilKt.LIZ(Integer.valueOf((priceTrendBg == null || (height3 = priceTrendBg.getHeight()) == null) ? 0 : height3.intValue()));
                        SmartImageView smartImageView2 = priceStrengthenContainer4.d;
                        if (smartImageView2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams11);
                        }
                    }
                }
                Commodity commodity16 = searchAggregateCommodity.getCommodity();
                if (commodity16 != null && (priceStrengthInfo4 = commodity16.getPriceStrengthInfo()) != null) {
                    PriceStrengthenContainer.LIZ(priceStrengthenContainer4.e, priceStrengthInfo4.getPriceGrabIcon());
                    SmartImageView smartImageView3 = priceStrengthenContainer4.e;
                    if (smartImageView3 != null && (layoutParams10 = smartImageView3.getLayoutParams()) != null) {
                        UrlModel priceGrabIcon = priceStrengthInfo4.getPriceGrabIcon();
                        layoutParams10.width = DimensUtilKt.LIZ(Integer.valueOf((priceGrabIcon == null || (width2 = priceGrabIcon.getWidth()) == null) ? 0 : width2.intValue()));
                        UrlModel priceGrabIcon2 = priceStrengthInfo4.getPriceGrabIcon();
                        layoutParams10.height = DimensUtilKt.LIZ(Integer.valueOf((priceGrabIcon2 == null || (height2 = priceGrabIcon2.getHeight()) == null) ? 0 : height2.intValue()));
                        SmartImageView smartImageView4 = priceStrengthenContainer4.e;
                        if (smartImageView4 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView4, layoutParams10);
                        }
                    }
                }
                Commodity commodity17 = searchAggregateCommodity.getCommodity();
                if (commodity17 != null && (priceStrengthInfo3 = commodity17.getPriceStrengthInfo()) != null) {
                    PriceStrengthenContainer.LIZ(priceStrengthenContainer4.f, priceStrengthInfo3.getPriceTag());
                    SmartImageView smartImageView5 = priceStrengthenContainer4.f;
                    if (smartImageView5 != null && (layoutParams9 = smartImageView5.getLayoutParams()) != null) {
                        UrlModel priceTag = priceStrengthInfo3.getPriceTag();
                        layoutParams9.width = DimensUtilKt.LIZ(Integer.valueOf((priceTag == null || (width = priceTag.getWidth()) == null) ? 0 : width.intValue()));
                        UrlModel priceTag2 = priceStrengthInfo3.getPriceTag();
                        layoutParams9.height = DimensUtilKt.LIZ(Integer.valueOf((priceTag2 == null || (height = priceTag2.getHeight()) == null) ? 0 : height.intValue()));
                        SmartImageView smartImageView6 = priceStrengthenContainer4.f;
                        if (smartImageView6 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView6, layoutParams9);
                        }
                    }
                }
                Commodity commodity18 = searchAggregateCommodity.getCommodity();
                if (commodity18 != null && (priceStrengthInfo2 = commodity18.getPriceStrengthInfo()) != null) {
                    priceStrengthenContainer4.LIZIZ(priceStrengthenContainer4.g, priceStrengthInfo2.getPriceUnderline());
                }
                float fontScale = priceStrengthenContainer4.getFontScale();
                PriceWithExtraInfoTextView priceWithExtraInfoTextView = priceStrengthenContainer4.h;
                if (priceWithExtraInfoTextView != null) {
                    float f = 10.0f / fontScale;
                    priceWithExtraInfoTextView.LJIIIIZZ(f, f);
                }
                PriceWithExtraInfoTextView priceWithExtraInfoTextView2 = priceStrengthenContainer4.h;
                if (priceWithExtraInfoTextView2 != null) {
                    priceWithExtraInfoTextView2.LJIIIZ(DimensUtilKt.LIZ(2), DimensUtilKt.LIZ(2));
                }
                Commodity commodity19 = searchAggregateCommodity.getCommodity();
                CommonText strongPrice = commodity19 != null ? commodity19.getStrongPrice() : null;
                Commodity commodity20 = searchAggregateCommodity.getCommodity();
                if (commodity20 != null && (priceStrengthInfo = commodity20.getPriceStrengthInfo()) != null) {
                    pricePrefix = priceStrengthInfo.getPricePrefix();
                    priceSuffix = priceStrengthInfo.getPriceSuffix();
                } else {
                    priceSuffix = null;
                    pricePrefix = null;
                }
                if (strongPrice != null && (text = strongPrice.getText()) != null) {
                    try {
                        numValueOf = Integer.valueOf(text);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.pri18", "gpri1", "java/lang/Exception", ProfileManager.VERSION);
                        numValueOf = 0;
                    }
                    Intrinsics.checkNotNull(numValueOf);
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                int iLIZJ = PriceStrengthenContainer.LIZJ(priceStrengthenContainer4.b, strongPrice != null ? strongPrice.getTextColor() : null);
                PriceWithExtraInfoTextView priceWithExtraInfoTextView3 = priceStrengthenContainer4.h;
                if (priceWithExtraInfoTextView3 != null) {
                    priceWithExtraInfoTextView3.setPricePadding(0);
                }
                PriceWithExtraInfoTextView priceWithExtraInfoTextView4 = priceStrengthenContainer4.h;
                if (priceWithExtraInfoTextView4 != null) {
                    float f2 = 16.0f / fontScale;
                    priceWithExtraInfoTextView4.LIZLLL(f2, 20.0f / fontScale, f2, iIntValue, iLIZJ);
                }
                int iLIZJ2 = PriceStrengthenContainer.LIZJ(priceStrengthenContainer4.b, pricePrefix != null ? pricePrefix.getTextColor() : null);
                int iLIZJ3 = PriceStrengthenContainer.LIZJ(priceStrengthenContainer4.b, priceSuffix != null ? priceSuffix.getTextColor() : null);
                PriceWithExtraInfoTextView priceWithExtraInfoTextView5 = priceStrengthenContainer4.h;
                if (priceWithExtraInfoTextView5 != null) {
                    priceWithExtraInfoTextView5.LJII(iLIZJ2, iLIZJ3);
                }
                PriceWithExtraInfoTextView priceWithExtraInfoTextView6 = priceStrengthenContainer4.h;
                if (priceWithExtraInfoTextView6 != null) {
                    Typeface DEFAULT2 = Typeface.DEFAULT;
                    Intrinsics.checkNotNullExpressionValue(DEFAULT2, "DEFAULT");
                    priceWithExtraInfoTextView6.setExtraTypeFace(DEFAULT2);
                }
                PriceWithExtraInfoTextView priceWithExtraInfoTextView7 = priceStrengthenContainer4.h;
                if (priceWithExtraInfoTextView7 != null) {
                    priceWithExtraInfoTextView7.LJI(pricePrefix != null ? pricePrefix.getText() : null, priceSuffix != null ? priceSuffix.getText() : null);
                }
                FrameLayout frameLayout9 = this.LJIILLIIL;
                ViewGroup.LayoutParams layoutParams20 = frameLayout9 != null ? frameLayout9.getLayoutParams() : null;
                if ((layoutParams20 instanceof RelativeLayout.LayoutParams) && (layoutParams8 = (RelativeLayout.LayoutParams) layoutParams20) != null) {
                    layoutParams8.addRule(3, R.id.ej2);
                    Commodity commodity21 = searchAggregateCommodity.getCommodity();
                    layoutParams8.topMargin = ((commodity21 == null || (rights = commodity21.getRights()) == null) ? null : Boolean.valueOf(rights.isEmpty() ^ true)) == Boolean.TRUE ? (int) C938603ev.LIZ(8) : 0;
                    FrameLayout frameLayout10 = this.LJIILLIIL;
                    if (frameLayout10 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout10, layoutParams8);
                    }
                }
                FrameLayout frameLayout11 = this.LJIIZILJ;
                ViewGroup.LayoutParams layoutParams21 = frameLayout11 != null ? frameLayout11.getLayoutParams() : null;
                if ((layoutParams21 instanceof RelativeLayout.LayoutParams) && (layoutParams7 = (RelativeLayout.LayoutParams) layoutParams21) != null) {
                    layoutParams7.topMargin = (int) C938603ev.LIZ(0);
                    FrameLayout frameLayout12 = this.LJIIZILJ;
                    if (frameLayout12 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout12, layoutParams7);
                    }
                }
                this.LJIJJ.LJ();
                i = 8;
                this.LJIILIIL.setVisibility(8);
                BidPriceContainer bidPriceContainer2 = this.LJIILJJIL;
                if (bidPriceContainer2 != null) {
                    bidPriceContainer2.setVisibility(8);
                }
            }
        } else {
            this.LJIILIIL.LIZ(searchAggregateCommodity, true, true);
            FrameLayout frameLayout13 = this.LJIILLIIL;
            ViewGroup.LayoutParams layoutParams22 = frameLayout13 != null ? frameLayout13.getLayoutParams() : null;
            if ((layoutParams22 instanceof RelativeLayout.LayoutParams) && (layoutParams13 = (RelativeLayout.LayoutParams) layoutParams22) != null) {
                layoutParams13.addRule(3, R.id.r_d_res_0x7f0a785b);
                layoutParams13.topMargin = (int) C938603ev.LIZ(0);
                FrameLayout frameLayout14 = this.LJIILLIIL;
                if (frameLayout14 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout14, layoutParams13);
                }
            }
            FrameLayout frameLayout15 = this.LJIIZILJ;
            ViewGroup.LayoutParams layoutParams23 = frameLayout15 != null ? frameLayout15.getLayoutParams() : null;
            if ((layoutParams23 instanceof RelativeLayout.LayoutParams) && (layoutParams12 = (RelativeLayout.LayoutParams) layoutParams23) != null) {
                layoutParams12.topMargin = (int) C938603ev.LIZ(6);
                FrameLayout frameLayout16 = this.LJIIZILJ;
                if (frameLayout16 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout16, layoutParams12);
                }
            }
            this.LJIJJ.LJ();
            this.LJIILJJIL.setVisibility(8);
            PriceStrengthenContainer priceStrengthenContainer5 = this.LJIILL;
            if (priceStrengthenContainer5 != null) {
                priceStrengthenContainer5.setVisibility(8);
            }
        }
        Commodity commodity22 = searchAggregateCommodity.getCommodity();
        if (commodity22 == null || commodity22.getAdLabel() == null) {
            if (zLIZ) {
                this.LJII.setVisibility(i);
                this.LJIIIIZZ.setVisibility(0);
                searchCouponContainer = this.LJIIIIZZ;
            } else {
                this.LJII.setVisibility(0);
                this.LJIIIIZZ.setVisibility(i);
                searchCouponContainer = this.LJII;
            }
            Commodity commodity23 = searchAggregateCommodity.getCommodity();
            if (commodity23 != null && Intrinsics.areEqual(commodity23.getNeedConfigUnifiedPadding(), Boolean.TRUE)) {
                searchCouponContainer.g = true;
                searchCouponContainer.j = Boolean.TRUE;
            }
            Commodity commodity24 = searchAggregateCommodity.getCommodity();
            searchCouponContainer.setCoupons(commodity24 != null ? commodity24.getRights() : null);
            this.LJIIJJI.setVisibility(8);
            this.LJIIJ.setVisibility(8);
        } else {
            if (zLIZ) {
                this.LJIIJJI.setVisibility(i);
                this.LJIIJ.setVisibility(0);
                searchAdCouponContainer = this.LJIIJ;
            } else {
                this.LJIIJJI.setVisibility(0);
                this.LJIIJ.setVisibility(i);
                searchAdCouponContainer = this.LJIIJJI;
            }
            int iIntValue3 = 10;
            if (C0YK4.LIZ(searchAggregateCommodity)) {
                SearchAdCouponContainer searchAdCouponContainer2 = this.LJIIJ;
                Commodity commodity25 = searchAggregateCommodity.getCommodity();
                searchAdCouponContainer2.setCouponTextSize(C938603ev.LIZ((commodity25 == null || (adLabel4 = commodity25.getAdLabel()) == null || (textSize4 = adLabel4.getTextSize()) == null) ? 10 : textSize4.intValue()));
                SearchAdCouponContainer searchAdCouponContainer3 = this.LJIIJ;
                Commodity commodity26 = searchAggregateCommodity.getCommodity();
                if (commodity26 != null && (adLabel3 = commodity26.getAdLabel()) != null && (textSize3 = adLabel3.getTextSize()) != null) {
                    iIntValue3 = textSize3.intValue();
                }
                searchAdCouponContainer3.setCouponLineHeight((int) C938603ev.LIZ(iIntValue3 + 4));
            } else {
                SearchAdCouponContainer searchAdCouponContainer4 = this.LJIIJJI;
                Commodity commodity27 = searchAggregateCommodity.getCommodity();
                searchAdCouponContainer4.setCouponTextSize(C938603ev.LIZ((commodity27 == null || (adLabel2 = commodity27.getAdLabel()) == null || (textSize2 = adLabel2.getTextSize()) == null) ? 10 : textSize2.intValue()));
                SearchAdCouponContainer searchAdCouponContainer5 = this.LJIIJJI;
                Commodity commodity28 = searchAggregateCommodity.getCommodity();
                if (commodity28 != null && (adLabel = commodity28.getAdLabel()) != null && (textSize = adLabel.getTextSize()) != null) {
                    iIntValue3 = textSize.intValue();
                }
                searchAdCouponContainer5.setCouponLineHeight((int) C938603ev.LIZ(iIntValue3 + 4));
            }
            Commodity commodity29 = searchAggregateCommodity.getCommodity();
            if (commodity29 != null && Intrinsics.areEqual(commodity29.getNeedConfigUnifiedPadding(), Boolean.TRUE)) {
                searchAdCouponContainer.setCouponsVerPadding(0);
                searchAdCouponContainer.j = Boolean.TRUE;
            }
            Commodity commodity30 = searchAggregateCommodity.getCommodity();
            searchAdCouponContainer.o = commodity30 != null ? commodity30.getAdLabel() : null;
            searchAdCouponContainer.n = z;
            Commodity commodity31 = searchAggregateCommodity.getCommodity();
            searchAdCouponContainer.setCoupons(commodity31 != null ? commodity31.getRights() : null);
            searchAdCouponContainer.setVisibility(0);
            this.LJII.setVisibility(8);
            this.LJIIIIZZ.setVisibility(8);
        }
        Commodity commodity32 = searchAggregateCommodity.getCommodity();
        if (commodity32 == null || (rights2 = commodity32.getRights()) == null || rights2.isEmpty()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.x_h_res_0x7f0a9e39);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            ViewGroup.LayoutParams layoutParams24 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams24 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams24) != null) {
                marginLayoutParams.setMargins(0, 4, 0, 0);
            }
        }
        C0YMJ c0ymj = this.LJIL;
        Commodity commodity33 = searchAggregateCommodity.getCommodity();
        c0ymj.LIZ(commodity33 != null ? commodity33.getSingleRecommendInfo() : null, this.LJJIII, searchAggregateCommodity.getVersion());
        Commodity commodity34 = searchAggregateCommodity.getCommodity();
        if (commodity34 != null && (recommendPrice = commodity34.getRecommendPrice()) != null) {
            this.LJIIIZ.setVisibility(0);
            this.LJIIIZ.LIZ(recommendPrice);
        } else {
            this.LJIIIZ.setVisibility(8);
        }
        Commodity commodity35 = searchAggregateCommodity.getCommodity();
        if (commodity35 == null || (shoppingCart = commodity35.getShoppingCart()) == null || (((commodity = searchAggregateCommodity.getCommodity()) != null && (searchWordRegion = commodity.getSearchWordRegion()) != null && searchWordRegion.getSearchWordList() != null) || (((commodity2 = searchAggregateCommodity.getCommodity()) != null && (singleRecommendInfo = commodity2.getSingleRecommendInfo()) != null && singleRecommendInfo.getComparePriceInfo() != null) || (commodity3 = searchAggregateCommodity.getCommodity()) == null || (recommendInfo = commodity3.getRecommendInfo()) == null || recommendInfo.getShopInfo() == null))) {
            ViewGroup.LayoutParams layoutParams25 = this.LJIIL.getLayoutParams();
            layoutParams25.width = (int) C938603ev.LIZ(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIIL, layoutParams25);
        } else {
            SmartImageView smartImageView7 = this.LJIIL;
            ViewGroup.LayoutParams layoutParams26 = smartImageView7.getLayoutParams();
            layoutParams26.width = (int) C938603ev.LIZ(25);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView7, layoutParams26);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsJVMKt.listOf(shoppingCart.getIconUrl())));
            lightenImageRequestBuilderLoad.callerId("SearchCommoditySingleRi");
            lightenImageRequestBuilderLoad.into(smartImageView7);
            lightenImageRequestBuilderLoad.display();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView7, new ACListenerS14S0400000_21(this, searchAggregateCommodity, shoppingCart, smartImageView7, 0));
        }
        C0YMH c0ymh = this.LJJ;
        Commodity commodity36 = searchAggregateCommodity.getCommodity();
        ShopInfo singleShopInfo = commodity36 != null ? commodity36.getSingleShopInfo() : null;
        int version = searchAggregateCommodity.getVersion();
        Commodity commodity37 = searchAggregateCommodity.getCommodity();
        Float fValueOf = (commodity37 == null || !Intrinsics.areEqual(commodity37.getNeedConfigUnifiedPadding(), Boolean.TRUE)) ? null : Float.valueOf(11.0f);
        c0ymh.LIZ().setVisibility(8);
        if (singleShopInfo != null) {
            if (((ArrayList) c0ymh.LJ).isEmpty()) {
                if (version < 3) {
                    ((ArrayList) c0ymh.LJ).add(new C877070YMc(c0ymh.LIZ, c0ymh.LIZIZ, true));
                } else {
                    ((ArrayList) c0ymh.LJ).add(new C877090YMe(c0ymh.LIZ(), c0ymh.LIZIZ, c0ymh.LIZJ, fValueOf));
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c0ymh.LIZ());
            c0ymh.LIZ().setVisibility(0);
            ProductRecommendInfo productRecommendInfo = new ProductRecommendInfo();
            productRecommendInfo.setShopInfo(singleShopInfo);
            Iterator it = ((ArrayList) c0ymh.LJ).iterator();
            while (true) {
                if (it.hasNext()) {
                    C0YK6 c0yk6 = (C0YK6) it.next();
                    if (c0yk6.LIZ(productRecommendInfo)) {
                        c0yk6.LIZIZ(productRecommendInfo, version);
                        c0ymh.LIZ().addView(c0yk6.getContainerView());
                        break;
                    }
                } else {
                    c0ymh.LIZ().setVisibility(8);
                    break;
                }
            }
        }
        Commodity commodity38 = searchAggregateCommodity.getCommodity();
        if (commodity38 != null && Intrinsics.areEqual(commodity38.getNeedConfigUnifiedPadding(), Boolean.TRUE)) {
            LIZLLL().LIZIZ().setWordVerMargin(2);
        }
        LIZLLL().LIZ(searchAggregateCommodity, num);
        LIZIZ().LIZ(searchAggregateCommodity);
        LIZJ().LIZ(searchAggregateCommodity, true);
        TimonTransmit.android_view_View_post(this.LIZ, new Runnable() { // from class: X.0YMD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer singlePriceAreaType;
                PriceStrengthenContainer priceStrengthenContainer6;
                ViewGroup.LayoutParams layoutParams27;
                Commodity commodity39;
                View view = this.a.LJIJ;
                ViewGroup.LayoutParams layoutParams28 = view.getLayoutParams();
                C0YME c0yme = this.a;
                SearchAggregateCommodity searchAggregateCommodity2 = searchAggregateCommodity;
                int iLJFF = c0yme.LJFF(searchAggregateCommodity2);
                layoutParams28.height = iLJFF;
                if (searchAggregateCommodity2 != null && (commodity39 = searchAggregateCommodity2.getCommodity()) != null) {
                    singlePriceAreaType = commodity39.getSinglePriceAreaType();
                } else {
                    singlePriceAreaType = null;
                }
                if (C0YK4.LIZLLL(singlePriceAreaType) && (priceStrengthenContainer6 = c0yme.LJIILL) != null && (layoutParams27 = priceStrengthenContainer6.getLayoutParams()) != null) {
                    layoutParams27.height = iLJFF - ((int) C938603ev.LIZ(8));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams28);
            }
        });
    }

    static {
        C938603ev.LIZ(4);
    }

    public final BiddingInformationContainer LIZIZ() {
        return (BiddingInformationContainer) this.LJJIFFI.getValue();
    }

    public final ComparePriceEntranceContainer LIZJ() {
        return (ComparePriceEntranceContainer) this.LJJII.getValue();
    }

    public final SearchHangingWordContainer LIZLLL() {
        return (SearchHangingWordContainer) this.LJJI.getValue();
    }

    public final int LJ(int i) {
        Paint.FontMetricsInt fontMetricsInt = this.LJI.getPaint().getFontMetricsInt();
        Intrinsics.checkNotNullExpressionValue(fontMetricsInt, "getFontMetricsInt(...)");
        int i2 = (fontMetricsInt.bottom - fontMetricsInt.top) * i;
        int iSp2px = (int) UIUtils.sp2px(this.LJI.getContext(), 19.0f);
        int iSp2px2 = (int) UIUtils.sp2px(this.LJI.getContext(), 37.0f);
        if (i == 1) {
            if (i2 < iSp2px) {
                return iSp2px;
            }
        } else if (i == 2 && i2 < iSp2px2) {
            return iSp2px2;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02c0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x033b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int LJFF(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r18) {
        /*
            Method dump skipped, instructions count: 828
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YME.LJFF(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity):int");
    }

    public C0YME(ViewGroup rightContainer, View parent, SmartImageView coverView, final CommodityContentRecommendListener listener, final boolean z, final Integer num, Function0 function0) {
        Intrinsics.checkNotNullParameter(rightContainer, "rightContainer");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(coverView, "coverView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = rightContainer;
        this.LIZIZ = parent;
        this.LIZJ = coverView;
        this.LIZLLL = listener;
        this.LJ = num;
        this.LJFF = function0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rightContainer, R.id.ej2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        CustomEllipsisTextView customEllipsisTextView = (CustomEllipsisTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJI = customEllipsisTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rightContainer, R.id.v___res_0x7f0a9203);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        SearchCouponContainer searchCouponContainer = (SearchCouponContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJII = searchCouponContainer;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rightContainer, R.id.wy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        SearchCouponContainer searchCouponContainer2 = (SearchCouponContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJIIIIZZ = searchCouponContainer2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rightContainer, R.id.vl__res_0x7f0a8dbb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIIIZ = (RecommendPriceContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rightContainer, R.id.vq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        SearchAdCouponContainer searchAdCouponContainer = (SearchAdCouponContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.LJIIJ = searchAdCouponContainer;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rightContainer, R.id._2f_res_0x7f0a04c6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        SearchAdCouponContainer searchAdCouponContainer2 = (SearchAdCouponContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.LJIIJJI = searchAdCouponContainer2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rightContainer, R.id.bw2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJIIL = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rightContainer, R.id.r_d_res_0x7f0a785b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.LJIILIIL = (NewerPriceContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rightContainer, R.id.by8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.LJIILJJIL = (BidPriceContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rightContainer, R.id.umu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.LJIILL = (PriceStrengthenContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rightContainer, R.id.e_4_res_0x7f0a263d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.LJIILLIIL = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rightContainer, R.id.wd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.LJIIZILJ = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rightContainer, R.id.udf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.LJIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        this.LJIJI = (IconRecommendLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rightContainer, R.id.k1e);
        this.LJIJJ = new C876510YJy(rightContainer, null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rightContainer, R.id.vlw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        final ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        this.LJIJJLI = viewGroup;
        new C0YK5(viewGroup, listener, z, num) { // from class: X.0YMI
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewGroup, listener);
                Intrinsics.checkNotNullParameter(viewGroup, "recommendContainer");
                Intrinsics.checkNotNullParameter(listener, "listener");
                if (z) {
                    ((ArrayList) this.LIZJ).add(new C0YNO(viewGroup, listener, false, num));
                    ((ArrayList) this.LIZJ).add(new C877110YMg(viewGroup));
                    ((ArrayList) this.LIZJ).add(new C290210BIy(viewGroup, listener, num));
                    ((ArrayList) this.LIZJ).add(new C0YNQ(viewGroup, num));
                    return;
                }
                ((ArrayList) this.LIZJ).add(new C877110YMg(viewGroup));
                ((ArrayList) this.LIZJ).add(new C290210BIy(viewGroup, listener, num));
                ((ArrayList) this.LIZJ).add(new C0YNQ(viewGroup, num));
                ((ArrayList) this.LIZJ).add(new C0YNO(viewGroup, listener, false, num));
            }
        };
        this.LJIL = new C0YMJ(viewGroup, listener, num);
        this.LJJ = new C0YMH(rightContainer, listener, num);
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 247));
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 245));
        this.LJJII = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 246));
        searchCouponContainer.setCouponTextSize(UnitUtils.sp2px(10.0d));
        searchCouponContainer.setCouponLineHeight(UnitUtils.sp2px(14.0d));
        searchCouponContainer2.setCouponTextSize(UnitUtils.sp2px(10.0d));
        searchCouponContainer2.setCouponLineHeight(UnitUtils.sp2px(14.0d));
        TextViewCompat.setLineHeight(customEllipsisTextView, UnitUtils.sp2px(19.6d));
        searchCouponContainer.setListener(new C0YMY() { // from class: X.0YMO
            @Override // X.C0YMY
            public final void LIZ(List<String> list, List<String> list2) {
                this.LIZ.LIZLLL.LJII(list2);
            }
        });
        searchAdCouponContainer2.setListener(new C0YMY() { // from class: X.0YMP
            @Override // X.C0YMY
            public final void LIZ(List<String> list, List<String> list2) {
                this.LIZ.LIZLLL.LJII(list2);
            }
        });
        searchCouponContainer2.setListener(new C0YMY() { // from class: X.0YMQ
            @Override // X.C0YMY
            public final void LIZ(List<String> list, List<String> list2) {
                this.LIZ.LIZLLL.LJII(list2);
            }
        });
        searchAdCouponContainer.setListener(new C0YMY() { // from class: X.0YMR
            @Override // X.C0YMY
            public final void LIZ(List<String> list, List<String> list2) {
                this.LIZ.LIZLLL.LJII(list2);
            }
        });
    }
}
