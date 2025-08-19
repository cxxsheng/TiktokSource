package X;

import Y.ACListenerS1S0201000_2;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.search.ISearchAdGraphicsCommodityDelegate;
import com.ss.android.ugc.aweme.commercialize.service.ILocalTestService;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener;
import com.ss.android.ugc.aweme.discover.model.CardBorder;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.FreeChargeInfoStruct;
import com.ss.android.ugc.aweme.discover.model.GradientColor;
import com.ss.android.ugc.aweme.discover.model.InformationBackgroundColor;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.ShoppingCart;
import com.ss.android.ugc.aweme.discover.model.ThemeGradientColor;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS113S0201000_21;
import kotlin.jvm.internal.ALambdaS150S1200000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YK7, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YK7 extends BaseSearchProductOnlyViewHolder {
    public static final /* synthetic */ int V0 = 0;
    public final TransmitHandler H0;
    public final RunnableC884790Ygc L0;
    public final C0Z0T P0;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> R;
    public final InterfaceC876570YKe S;
    public final Fragment T;
    public final boolean U;
    public final boolean V;
    public final Integer W;

    /* renamed from: X, reason: collision with root package name */
    public final View f2582X;

    /* renamed from: Y, reason: collision with root package name */
    public final C0YMF f2583Y;
    public final FrameLayout Z;

    static {
        new C0YL2();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder
    public final boolean S2() {
        return this.V;
    }

    /* JADX WARN: Removed duplicated region for block: B:229:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04bf A[Catch: Exception -> 0x04ce, TRY_LEAVE, TryCatch #1 {Exception -> 0x04ce, blocks: (B:220:0x0497, B:222:0x04a2, B:231:0x04bf, B:228:0x04b5, B:224:0x04a8, B:226:0x04ae), top: B:397:0x0497, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x05fe  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x06fc  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0790  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0801  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0840 A[PHI: r13
      0x0840: PHI (r13v2 com.bytedance.android.ec.model.entranceinfo.IEntranceInfo) = 
      (r13v1 com.bytedance.android.ec.model.entranceinfo.IEntranceInfo)
      (r13v4 com.bytedance.android.ec.model.entranceinfo.IEntranceInfo)
     binds: [B:366:0x0792, B:359:0x076f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:399:0x04d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z2(java.lang.String r46, int r47, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r48) {
        /*
            Method dump skipped, instructions count: 2155
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YK7.Z2(java.lang.String, int, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean z2() {
        AwemeRawAd awemeRawAd;
        SearchAggregateCommodity searchAggregateCommodity;
        AwemeRawAd awemeRawAd2;
        SearchAggregateCommodity searchAggregateCommodity2 = this.L;
        if (searchAggregateCommodity2 != null) {
            awemeRawAd = searchAggregateCommodity2.getAwemeRawAd();
        } else {
            awemeRawAd = null;
        }
        if (awemeRawAd == null || (searchAggregateCommodity = this.L) == null || (awemeRawAd2 = searchAggregateCommodity.getAwemeRawAd()) == null || awemeRawAd2.getAdStyleType() != 29) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        C0YJE c0yje = this.M;
        c0yje.getClass();
        c0yje.c = param;
        super.LJJII(param);
    }

    @Override // X.C0YJO
    public final void x0(List<String> list) {
        ISearchAdGraphicsCommodityDelegate iSearchAdGraphicsCommodityDelegate;
        this.o = list;
        if (C0YG4.LJII(this.L) && (iSearchAdGraphicsCommodityDelegate = this.F) != null) {
            iSearchAdGraphicsCommodityDelegate.LIZLLL(list);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder, X.C0YJO
    public void s2(final SearchAggregateCommodity searchAggregateCommodity, final int i) {
        String str;
        float imageRatio;
        String startColor;
        String endColor;
        boolean z;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup viewGroup;
        CardBorder cardBorder;
        float fIntValue;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup viewGroup2;
        InformationBackgroundColor informationBackgroundColor;
        ThemeGradientColor gradientColor;
        GradientColor dark;
        InformationBackgroundColor informationBackgroundColor2;
        ThemeGradientColor gradientColor2;
        GradientColor dark2;
        InformationBackgroundColor informationBackgroundColor3;
        ThemeGradientColor gradientColor3;
        GradientColor light;
        InformationBackgroundColor informationBackgroundColor4;
        ThemeGradientColor gradientColor4;
        GradientColor light2;
        ShoppingCart shoppingCart;
        FreeChargeInfoStruct freeChargeInfo;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        C875470YFy c875470YFy = C0BNZ.g;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c875470YFy.getClass();
        C875470YFy.LIZIZ(itemView, true);
        ((CommodityContentRecommendListener) this.N.getValue()).LJIIL(searchAggregateCommodity, this.v);
        C0Z0T c0z0t = this.P0;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (c0z0t != null) {
            Commodity commodity = searchAggregateCommodity.getCommodity();
            if (commodity != null) {
                freeChargeInfo = commodity.getFreeChargeInfo();
            } else {
                freeChargeInfo = null;
            }
            c0z0t.LIZ(freeChargeInfo);
        }
        Commodity commodity2 = searchAggregateCommodity.getCommodity();
        if (commodity2 != null && (shoppingCart = commodity2.getShoppingCart()) != null) {
            shoppingCart.setBtmId("c6098.d445486");
        }
        C0YJE c0yje = this.M;
        if (Intrinsics.areEqual(searchAggregateCommodity.getLevel(), "nature_result")) {
            str = "ec_result";
        } else {
            str = "ec_recommend";
        }
        c0yje.LLJJJ(searchAggregateCommodity, i, str, null);
        Context topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            topActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        int screenWidth = (ScreenUtils.getScreenWidth(topActivity) / 2) - (ECDensityUtil.INSTANCE.getDp(Float.valueOf(8.0f)) * 2);
        Integer numValueOf = Integer.valueOf(screenWidth);
        float f = screenWidth;
        Commodity commodity3 = searchAggregateCommodity.getCommodity();
        if (commodity3 != null) {
            imageRatio = commodity3.getImageRatio();
        } else {
            imageRatio = 1.0f;
        }
        this.E = new Pair<>(numValueOf, Integer.valueOf((int) (f * imageRatio)));
        super.s2(searchAggregateCommodity, i);
        View itemView2 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        BstSDK.LIZ(itemView2);
        this.A.setVisibility(8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lvk);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.biy);
        Commodity commodity4 = searchAggregateCommodity.getCommodity();
        if (commodity4 != null && (informationBackgroundColor4 = commodity4.getInformationBackgroundColor()) != null && (gradientColor4 = informationBackgroundColor4.getGradientColor()) != null && (light2 = gradientColor4.getLight()) != null) {
            startColor = light2.getStartColor();
        } else {
            startColor = null;
        }
        Commodity commodity5 = searchAggregateCommodity.getCommodity();
        if (commodity5 != null && (informationBackgroundColor3 = commodity5.getInformationBackgroundColor()) != null && (gradientColor3 = informationBackgroundColor3.getGradientColor()) != null && (light = gradientColor3.getLight()) != null) {
            endColor = light.getEndColor();
        } else {
            endColor = null;
        }
        if (C0Z8X.LIZ(getContext())) {
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null && !ecommerceServiceLIZIZ.LJJIIZ(getContext())) {
                Commodity commodity6 = searchAggregateCommodity.getCommodity();
                if (commodity6 != null && (informationBackgroundColor2 = commodity6.getInformationBackgroundColor()) != null && (gradientColor2 = informationBackgroundColor2.getGradientColor()) != null && (dark2 = gradientColor2.getDark()) != null) {
                    startColor = dark2.getStartColor();
                } else {
                    startColor = null;
                }
                Commodity commodity7 = searchAggregateCommodity.getCommodity();
                if (commodity7 != null && (informationBackgroundColor = commodity7.getInformationBackgroundColor()) != null && (gradientColor = informationBackgroundColor.getGradientColor()) != null && (dark = gradientColor.getDark()) != null) {
                    endColor = dark.getEndColor();
                } else {
                    endColor = null;
                }
            }
        }
        if (startColor != null && StringUtilsKt.isNonNullOrEmpty(startColor)) {
            z = true;
        } else {
            z = false;
        }
        float f2 = 0.0f;
        if (z && endColor != null && StringUtilsKt.isNonNullOrEmpty(endColor)) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
            C0YMF c0ymf = this.f2583Y;
            if (c0ymf != null && (viewGroup2 = c0ymf.LIZ) != null) {
                layoutParams2 = viewGroup2.getLayoutParams();
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams2.setMarginStart((int) UIUtils.dip2Px(getContext(), 8.0f));
                marginLayoutParams2.setMarginEnd((int) UIUtils.dip2Px(getContext(), 8.0f));
            }
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(startColor), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(endColor)});
            gradientDrawable.setShape(0);
            gradientDrawable.setGradientType(0);
            float fDip2Px = UIUtils.dip2Px(getContext(), 8.0f);
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, fDip2Px, fDip2Px, fDip2Px, fDip2Px});
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
            }
        } else {
            C0YMF c0ymf2 = this.f2583Y;
            if (c0ymf2 != null && (viewGroup = c0ymf2.LIZ) != null) {
                layoutParams = viewGroup.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginStart((int) UIUtils.dip2Px(getContext(), 4.0f));
                marginLayoutParams.setMarginEnd((int) UIUtils.dip2Px(getContext(), 4.0f));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
        }
        this.f2583Y.LIZ.setVisibility(0);
        this.f2583Y.LIZ(searchAggregateCommodity, LJJJIL(), false, this.W);
        Commodity commodity8 = searchAggregateCommodity.getCommodity();
        if (commodity8 != null && (cardBorder = commodity8.getCardBorder()) != null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(0);
            Integer borderWidth = cardBorder.getBorderWidth();
            if (borderWidth != null) {
                fIntValue = borderWidth.intValue();
            } else {
                fIntValue = 0.0f;
            }
            if (cardBorder.getBorderRadius() != null) {
                float fDip2Px2 = UIUtils.dip2Px(getContext(), r0.intValue()) - UIUtils.dip2Px(getContext(), fIntValue);
                if (fDip2Px2 > 0.0f) {
                    f2 = fDip2Px2;
                }
                gradientDrawable2.setCornerRadii(new float[]{f2, f2, f2, f2, f2, f2, f2, f2});
            }
            String color = cardBorder.getColor();
            if (color != null) {
                gradientDrawable2.setStroke((int) UIUtils.dip2Px(getContext(), fIntValue), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(color));
            }
            FrameLayout frameLayout = this.Z;
            if (frameLayout != null) {
                frameLayout.setBackground(gradientDrawable2);
            }
            FrameLayout frameLayout2 = this.Z;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
            Commodity commodity9 = searchAggregateCommodity.getCommodity();
            if (commodity9 != null) {
                commodity9.setCardBorder(null);
            }
            TransmitHandler transmitHandler = this.H0;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacks2(transmitHandler, this.L0);
            }
            TransmitHandler transmitHandler2 = this.H0;
            if (transmitHandler2 != null) {
                transmitHandler2.postDelayed(this.L0, PageSessionHandleDelay.DEFAULT);
            }
        } else {
            FrameLayout frameLayout3 = this.Z;
            if (frameLayout3 != null) {
                frameLayout3.setVisibility(8);
            }
            FrameLayout frameLayout4 = this.Z;
            if (frameLayout4 != null) {
                frameLayout4.clearAnimation();
            }
        }
        ISearchAdGraphicsCommodityDelegate iSearchAdGraphicsCommodityDelegate = this.F;
        if (iSearchAdGraphicsCommodityDelegate != null) {
            iSearchAdGraphicsCommodityDelegate.LJFF(searchAggregateCommodity.getAwemeRawAd(), searchAggregateCommodity.getVersion(), false);
        }
        LJJLL(new InterfaceC871950Y2k() { // from class: X.0YKO
            @Override // X.InterfaceC871950Y2k
            public final void LIZ() {
            }

            @Override // X.InterfaceC871950Y2k
            public final void LIZJ() {
                this.a.Z2("", i, searchAggregateCommodity);
            }

            @Override // X.InterfaceC871950Y2k
            public final void LIZIZ(C0Y88 param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS1S0201000_2(i, this, searchAggregateCommodity, 18));
        C0YMF c0ymf3 = this.f2583Y;
        ALambdaS113S0201000_21 aLambdaS113S0201000_21 = new ALambdaS113S0201000_21(this, searchAggregateCommodity, i, 0);
        c0ymf3.getClass();
        c0ymf3.LJIIJ.setAdClickListener(aLambdaS113S0201000_21);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0Ygc] */
    public C0YK7(final View itemView, Function2 function2, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C0Y11 c0y11, InterfaceC876570YKe interfaceC876570YKe, Lifecycle lifecycle, Fragment fragment, boolean z, boolean z2, Integer num, String str, int i) {
        Integer num2 = num;
        boolean z3 = z;
        Fragment fragment2 = fragment;
        Lifecycle lifecycle2 = lifecycle;
        InterfaceC876570YKe interfaceC876570YKe2 = interfaceC876570YKe;
        C0Y11 c0y112 = c0y11;
        a0 a0Var2 = a0Var;
        InterfaceC872300Y3t interfaceC872300Y3t2 = interfaceC872300Y3t;
        Function2 function22 = (i & 2) != 0 ? null : function2;
        interfaceC872300Y3t2 = (i & 4) != 0 ? null : interfaceC872300Y3t2;
        a0Var2 = (i & 8) != 0 ? null : a0Var2;
        c0y112 = (i & 16) != 0 ? null : c0y112;
        interfaceC876570YKe2 = (i & 32) != 0 ? null : interfaceC876570YKe2;
        lifecycle2 = (i & 64) != 0 ? null : lifecycle2;
        fragment2 = (i & 128) != 0 ? null : fragment2;
        z3 = (i & 256) != 0 ? false : z3;
        boolean z4 = (i & 512) == 0 ? z2 : false;
        num2 = (i & 1024) != 0 ? null : num2;
        String str2 = (i & 2048) == 0 ? str : null;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super(itemView, function22, interfaceC872300Y3t2, a0Var2, c0y112, fragment2, z4, str2);
        this.R = function22;
        this.S = interfaceC876570YKe2;
        this.T = fragment2;
        this.U = z3;
        this.V = z4;
        this.W = num2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4f__res_0x7f0ac5a7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f2582X = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b6v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f2583Y = new C0YMF((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (CommodityContentRecommendListener) this.N.getValue(), num2, new ALambdaS150S1200000_21(str2, itemView, this, 9));
        this.Z = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w6u);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchProductOnlyDoubleViewHolder_<init>_cardBorderViewHandler");
        this.H0 = transmitHandler;
        this.L0 = new Runnable() { // from class: X.0Ygc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(300L);
                alphaAnimation.setInterpolator(new PathInterpolator(0.25f, 0.1f, 0.25f, 0.1f));
                final C0YK7 c0yk7 = this.a;
                FrameLayout frameLayout = c0yk7.Z;
                if (frameLayout != null) {
                    alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0Ygb
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationRepeat(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            FrameLayout frameLayout2 = c0yk7.Z;
                            if (frameLayout2 != null) {
                                frameLayout2.clearAnimation();
                            }
                            FrameLayout frameLayout3 = c0yk7.Z;
                            if (frameLayout3 != null) {
                                frameLayout3.setVisibility(8);
                            }
                        }
                    });
                    frameLayout.startAnimation(alphaAnimation);
                }
            }
        };
        this.P0 = new C0Z0T((FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jke), (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w59), true, lifecycle2);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setOutlineProvider(new C10838045p((int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 8.0f)));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClipToOutline(true);
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0YKG
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C0Z0T c0z0t = this.a.P0;
                if (c0z0t != null) {
                    c0z0t.LIZLLL = false;
                    c0z0t.LJ();
                }
                C0YK7 c0yk7 = this.a;
                TransmitHandler transmitHandler2 = c0yk7.H0;
                if (transmitHandler2 != null) {
                    QmiHandler.removeCallbacks2(transmitHandler2, c0yk7.L0);
                }
                if (this.a.z2() && !C0YG4.LJII(this.a.L)) {
                    ((ILocalTestService) ServiceManager.get().getService(ILocalTestService.class)).stopAutoSnapShotMonitor(itemView);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                String creativeIdStr;
                AwemeRawAd awemeRawAd;
                AwemeRawAd awemeRawAd2;
                Intrinsics.checkNotNullParameter(v, "v");
                C0Z0T c0z0t = this.a.P0;
                if (c0z0t != null) {
                    c0z0t.LIZLLL = true;
                    c0z0t.LJFF();
                }
                if (this.a.z2() && !C0YG4.LJII(this.a.L)) {
                    ISearchAdGraphicsCommodityDelegate iSearchAdGraphicsCommodityDelegate = this.a.F;
                    String logExtra = null;
                    if (iSearchAdGraphicsCommodityDelegate != null) {
                        ISearchAdGraphicsCommodityDelegate.DefaultImpls.logAdShow$default(iSearchAdGraphicsCommodityDelegate, null, 1, null);
                    }
                    ILocalTestService iLocalTestService = (ILocalTestService) ServiceManager.get().getService(ILocalTestService.class);
                    View view = itemView;
                    SearchAggregateCommodity searchAggregateCommodity = this.a.L;
                    if (searchAggregateCommodity == null || (awemeRawAd2 = searchAggregateCommodity.getAwemeRawAd()) == null || (creativeIdStr = awemeRawAd2.getCreativeIdStr()) == null) {
                        creativeIdStr = "";
                    }
                    SearchAggregateCommodity searchAggregateCommodity2 = this.a.L;
                    if (searchAggregateCommodity2 != null && (awemeRawAd = searchAggregateCommodity2.getAwemeRawAd()) != null) {
                        logExtra = awemeRawAd.getLogExtra();
                    }
                    iLocalTestService.startAutoSnapShotMonitor(view, creativeIdStr, logExtra, "result_ad", "", "");
                }
            }
        });
        this.I = true;
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v04);
    }
}
