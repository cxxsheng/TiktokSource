package X;

import Y.ACListenerS1S0201000_2;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.search.ISearchAdGraphicsCommodityDelegate;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.FreeChargeInfoStruct;
import com.ss.android.ugc.aweme.discover.model.GradientColor;
import com.ss.android.ugc.aweme.discover.model.InformationBackgroundColor;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.ShoppingCart;
import com.ss.android.ugc.aweme.discover.model.ThemeGradientColor;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchUIOptExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS113S0201000_21;
import kotlin.jvm.internal.ALambdaS150S1200000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YK8, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YK8 extends BaseSearchProductOnlyViewHolder implements InterfaceC872890Y6a {
    public static final /* synthetic */ int Z = 0;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> R;
    public final InterfaceC876570YKe S;
    public final Integer T;
    public final boolean U;
    public final View V;
    public final View W;

    /* renamed from: X, reason: collision with root package name */
    public final C0YME f2584X;

    /* renamed from: Y, reason: collision with root package name */
    public final C0Z0T f2585Y;

    static {
        new C0YKH();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder
    public final boolean S2() {
        return this.U;
    }

    public C0YME Y2() {
        return this.f2584X;
    }

    @Override // X.C0YJO
    public final void x0(List<String> list) {
        ISearchAdGraphicsCommodityDelegate iSearchAdGraphicsCommodityDelegate;
        this.o = list;
        if (C0YG4.LJII(this.L) && (iSearchAdGraphicsCommodityDelegate = this.F) != null) {
            iSearchAdGraphicsCommodityDelegate.LIZLLL(list);
        }
    }

    public void a3(SearchAggregateCommodity searchAggregateCommodity) {
        Integer singlePriceAreaType;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        if (searchAggregateCommodity.getStyleType() != 1) {
            return;
        }
        Context topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            topActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        double screenWidth = ScreenUtils.getScreenWidth(topActivity);
        double dDp2px = 0.36d * screenWidth;
        if (dDp2px < UnitUtils.dp2px(128.0d)) {
            dDp2px = UnitUtils.dp2px(128.0d);
        }
        Commodity commodity = searchAggregateCommodity.getCommodity();
        if (commodity != null) {
            singlePriceAreaType = commodity.getSinglePriceAreaType();
        } else {
            singlePriceAreaType = null;
        }
        if (C0YK4.LIZLLL(singlePriceAreaType)) {
            dDp2px = 0.346d * screenWidth;
        }
        int i = (int) dDp2px;
        this.E = new Pair<>(Integer.valueOf(i), Integer.valueOf(i));
        ViewGroup.LayoutParams layoutParams = this.V.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder, X.C0YJO
    public void s2(final SearchAggregateCommodity searchAggregateCommodity, final int i) {
        String startColor;
        String endColor;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup viewGroup;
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
        FreeChargeInfoStruct freeChargeInfo;
        ShoppingCart shoppingCart;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        a3(searchAggregateCommodity);
        super.s2(searchAggregateCommodity, i);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        BstSDK.LIZ(itemView);
        Commodity commodity = searchAggregateCommodity.getCommodity();
        if (commodity != null && (shoppingCart = commodity.getShoppingCart()) != null) {
            shoppingCart.setBtmId("c6098.d445486");
        }
        ((CommodityContentRecommendListener) this.N.getValue()).LJIIL(searchAggregateCommodity, this.v);
        C0Z0T c0z0t = this.f2585Y;
        ViewGroup.LayoutParams layoutParams = null;
        if (c0z0t != null) {
            Commodity commodity2 = searchAggregateCommodity.getCommodity();
            if (commodity2 != null) {
                freeChargeInfo = commodity2.getFreeChargeInfo();
            } else {
                freeChargeInfo = null;
            }
            c0z0t.LIZ(freeChargeInfo);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lvk);
        Commodity commodity3 = searchAggregateCommodity.getCommodity();
        if (commodity3 != null && (informationBackgroundColor4 = commodity3.getInformationBackgroundColor()) != null && (gradientColor4 = informationBackgroundColor4.getGradientColor()) != null && (light2 = gradientColor4.getLight()) != null) {
            startColor = light2.getStartColor();
        } else {
            startColor = null;
        }
        Commodity commodity4 = searchAggregateCommodity.getCommodity();
        if (commodity4 != null && (informationBackgroundColor3 = commodity4.getInformationBackgroundColor()) != null && (gradientColor3 = informationBackgroundColor3.getGradientColor()) != null && (light = gradientColor3.getLight()) != null) {
            endColor = light.getEndColor();
        } else {
            endColor = null;
        }
        if (C0Z8X.LIZ(getContext())) {
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null && !ecommerceServiceLIZIZ.LJJIIZ(getContext())) {
                Commodity commodity5 = searchAggregateCommodity.getCommodity();
                if (commodity5 != null && (informationBackgroundColor2 = commodity5.getInformationBackgroundColor()) != null && (gradientColor2 = informationBackgroundColor2.getGradientColor()) != null && (dark2 = gradientColor2.getDark()) != null) {
                    startColor = dark2.getStartColor();
                } else {
                    startColor = null;
                }
                Commodity commodity6 = searchAggregateCommodity.getCommodity();
                if (commodity6 != null && (informationBackgroundColor = commodity6.getInformationBackgroundColor()) != null && (gradientColor = informationBackgroundColor.getGradientColor()) != null && (dark = gradientColor.getDark()) != null) {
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
        if (z && endColor != null && StringUtilsKt.isNonNullOrEmpty(endColor)) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            C0YME c0ymeY2 = Y2();
            if (c0ymeY2 != null) {
                c0ymeY2.LJJIIZ = (int) UIUtils.dip2Px(getContext(), 12.0f);
            }
            C0YME c0ymeY22 = Y2();
            if (c0ymeY22 != null && (viewGroup2 = c0ymeY22.LIZ) != null) {
                layoutParams = viewGroup2.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.setMarginEnd((int) UIUtils.dip2Px(getContext(), 16.0f));
                marginLayoutParams2.topMargin = (int) UIUtils.dip2Px(getContext(), 6.0f);
            }
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(startColor), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(endColor)});
            gradientDrawable.setShape(0);
            gradientDrawable.setGradientType(0);
            float fDip2Px = UIUtils.dip2Px(getContext(), 8.0f);
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, fDip2Px, fDip2Px, fDip2Px, fDip2Px, 0.0f, 0.0f});
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
            }
        } else {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            C0YME c0ymeY23 = Y2();
            if (c0ymeY23 != null) {
                c0ymeY23.LJJIIZ = 0;
            }
            C0YME c0ymeY24 = Y2();
            if (c0ymeY24 != null && (viewGroup = c0ymeY24.LIZ) != null) {
                layoutParams = viewGroup.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginEnd((int) UIUtils.dip2Px(getContext(), 8.0f));
                marginLayoutParams.topMargin = 0;
            }
        }
        C0YME c0ymeY25 = Y2();
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        Integer num = this.T;
        int i2 = C0YME.LJJIIZI;
        c0ymeY25.LIZ(searchAggregateCommodity, itemMobParamLJJJIL, false, num);
        this.A.setVisibility(8);
        C875470YFy c875470YFy = C0BNZ.g;
        View itemView2 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        c875470YFy.getClass();
        C875470YFy.LIZIZ(itemView2, false);
        ISearchAdGraphicsCommodityDelegate iSearchAdGraphicsCommodityDelegate = this.F;
        if (iSearchAdGraphicsCommodityDelegate != null) {
            iSearchAdGraphicsCommodityDelegate.LJFF(searchAggregateCommodity.getAwemeRawAd(), searchAggregateCommodity.getVersion(), true);
        }
        LJJLL(new InterfaceC871950Y2k() { // from class: X.0YKP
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS1S0201000_2(i, this, searchAggregateCommodity, 21));
        C0YME c0ymeY26 = Y2();
        ALambdaS113S0201000_21 aLambdaS113S0201000_21 = new ALambdaS113S0201000_21(this, searchAggregateCommodity, i, 1);
        c0ymeY26.getClass();
        c0ymeY26.LJIIJJI.setAdClickListener(aLambdaS113S0201000_21);
        c0ymeY26.LJIIJ.setAdClickListener(aLambdaS113S0201000_21);
    }

    /* JADX WARN: Removed duplicated region for block: B:212:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z2(java.lang.String r36, int r37, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r38) {
        /*
            Method dump skipped, instructions count: 1583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YK8.Z2(java.lang.String, int, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0YK8(View itemView, Function2 function2, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C0Y11 c0y11, InterfaceC876570YKe interfaceC876570YKe, Lifecycle lifecycle, Fragment fragment, String str, Integer num, boolean z, int i) {
        float f;
        boolean z2 = z;
        String str2 = str;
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
        str2 = (i & 256) != 0 ? null : str2;
        Integer num2 = (i & 512) == 0 ? num : null;
        z2 = (i & 1024) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super(itemView, function22, interfaceC872300Y3t2, a0Var2, c0y112, fragment2, z2, str2);
        this.R = function22;
        this.S = interfaceC876570YKe2;
        this.T = num2;
        this.U = z2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4f__res_0x7f0ac5a7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.V = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p5w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.W = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v_c_res_0x7f0a9206);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f2584X = new C0YME((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, itemView, this.B, (CommodityContentRecommendListener) this.N.getValue(), true, num2, new ALambdaS150S1200000_21(str2, itemView, this, 10));
        this.f2585Y = new C0Z0T((FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jkh), (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w59), false, lifecycle2);
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (PhotoSearchUIOptExperiment.LIZ()) {
            f = 10.0f;
        } else {
            f = 8.0f;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setOutlineProvider(new C10838045p((int) UIUtils.dip2Px(applicationContext, f)));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClipToOutline(true);
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0YKJ
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C0Z0T c0z0t = this.a.f2585Y;
                if (c0z0t != null) {
                    c0z0t.LIZLLL = false;
                    c0z0t.LJ();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                ISearchAdGraphicsCommodityDelegate iSearchAdGraphicsCommodityDelegate;
                Intrinsics.checkNotNullParameter(v, "v");
                C0Z0T c0z0t = this.a.f2585Y;
                if (c0z0t != null) {
                    c0z0t.LIZLLL = true;
                    c0z0t.LJFF();
                }
                if (C0YG4.LJIIIIZZ(this.a.p) && !C0YG4.LJII(this.a.p) && (iSearchAdGraphicsCommodityDelegate = this.a.F) != null) {
                    ISearchAdGraphicsCommodityDelegate.DefaultImpls.logAdShow$default(iSearchAdGraphicsCommodityDelegate, null, 1, null);
                }
            }
        });
        this.I = false;
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v04);
    }
}
