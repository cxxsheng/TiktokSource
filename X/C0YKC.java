package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchVideoCommodityViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.GradientColor;
import com.ss.android.ugc.aweme.discover.model.InformationBackgroundColor;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.ShoppingCart;
import com.ss.android.ugc.aweme.discover.model.ThemeGradientColor;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS150S1200000_21;
import kotlin.jvm.internal.ALambdaS197S1100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0YKC, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YKC extends BaseSearchVideoCommodityViewHolder {
    public static final /* synthetic */ int H = 0;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> C;
    public final Integer D;
    public final View E;
    public final Lazy F;
    public final Lazy G;

    public void K2() {
    }

    public Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> L2() {
        return this.C;
    }

    public Integer M2() {
        return this.D;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void N2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r11, int r12) throws org.json.JSONException {
        /*
            r10 = this;
            java.lang.String r0 = "searchAggregateCommodity"
            r3 = r11
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r10.H2()
            android.view.View r1 = r10.itemView
            java.lang.String r0 = "itemView"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.android.bst.api.const.EventType r0 = com.bytedance.android.bst.api.p004const.EventType.INSTANCE
            java.lang.String r0 = r0.getCLICK()
            com.bytedance.android.bst.api.BstSDK.sendEvent(r1, r0)
            java.lang.String r0 = "click_optimize_video"
            r3.setButtonType(r0)
            X.0YJK r4 = r10.A2()
            java.lang.String r5 = "click_video"
            r6 = 0
            r8 = 6
            r2 = 0
            r7 = r6
            r9 = r6
            com.ss.android.ugc.aweme.discover.commodity.holder.optimize.mob.ISearchCommodityMobHelper.DefaultImpls.mobClick$default(r4, r5, r6, r7, r8, r9)
            X.0YMq r0 = com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService r0 = X.C877210YMq.LIZIZ()
            if (r0 == 0) goto L44
            X.0YQh r1 = r0.LIZ()
            if (r1 == 0) goto L44
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r10.LJJJIL()
            r1.LIZ(r0)
        L44:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.getAweme()
            r1 = 1
            if (r0 == 0) goto La7
            boolean r0 = r0.isBrief
            if (r0 != r1) goto La7
            boolean r0 = X.C0YDC.LIZ()
            if (r0 == 0) goto La7
        L55:
            boolean r0 = r3.isJumpToProductDetail()
            if (r0 != 0) goto L73
            if (r1 != 0) goto L75
            java.lang.String r0 = r10.w2(r3, r2, r2)
            r3.setBtmSourceToken(r0)
            kotlin.jvm.functions.Function2 r0 = r10.L2()
            if (r0 == 0) goto L6d
            r0.invoke(r3, r10)
        L6d:
            com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter r0 = com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter.LIZ
            r0.LJIIJJI()
            return
        L73:
            if (r1 == 0) goto L80
        L75:
            com.ss.android.ugc.aweme.search.mob.SearchVideoBriefAwemeClickEvent r0 = new com.ss.android.ugc.aweme.search.mob.SearchVideoBriefAwemeClickEvent
            r0.<init>()
            r10.F2(r0)
            r0.post()
        L80:
            java.lang.String r8 = r10.w2(r3, r6, r6)
            android.content.Context r2 = r10.getContext()
            java.lang.String r1 = r3.getLevel()
            java.lang.String r0 = "nature_result"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La4
            java.lang.String r4 = "ec_result"
        L96:
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r5 = r10.LJJJIL()
            org.json.JSONObject r6 = r10.v2(r3, r6)
            java.lang.String r7 = "video_card"
            X.C0YK4.LJ(r2, r3, r4, r5, r6, r7, r8)
            goto L6d
        La4:
            java.lang.String r4 = "ec_recommend"
            goto L96
        La7:
            r1 = 0
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YKC.N2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, int):void");
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchVideoCommodityViewHolder, X.InterfaceC877010YLw
    public void LJLZ(String type, final int i, final SearchAggregateCommodity searchAggregateCommodity) throws JSONException, NumberFormatException {
        float imageRatio;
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
        ShoppingCart shoppingCart;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        Intrinsics.checkNotNullParameter(type, "type");
        Context topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            topActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        int screenWidth = (ScreenUtils.getScreenWidth(topActivity) / 2) - (ECDensityUtil.INSTANCE.getDp(Float.valueOf(8.0f)) * 2);
        Integer numValueOf = Integer.valueOf(screenWidth);
        float f = screenWidth;
        Commodity commodity = searchAggregateCommodity.getCommodity();
        if (commodity != null) {
            imageRatio = commodity.getImageRatio();
        } else {
            imageRatio = 1.0f;
        }
        this.f9380t = new Pair<>(numValueOf, Integer.valueOf((int) (f * imageRatio)));
        Commodity commodity2 = searchAggregateCommodity.getCommodity();
        if (commodity2 != null && (shoppingCart = commodity2.getShoppingCart()) != null) {
            shoppingCart.setBtmId("c6098.d77610");
        }
        ((CommodityContentRecommendListener) this.F.getValue()).LJIIL(searchAggregateCommodity, this.u);
        super.LJLZ(type, i, searchAggregateCommodity);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        BstSDK.LIZ(itemView);
        C875470YFy c875470YFy = C0BNZ.g;
        View itemView2 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        c875470YFy.getClass();
        C875470YFy.LIZIZ(itemView2, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lvk);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.biy);
        Commodity commodity3 = searchAggregateCommodity.getCommodity();
        ViewGroup.LayoutParams layoutParams = null;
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
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
            C0YMF c0ymf = (C0YMF) this.G.getValue();
            if (c0ymf != null && (viewGroup2 = c0ymf.LIZ) != null) {
                layoutParams = viewGroup2.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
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
            C0YMF c0ymf2 = (C0YMF) this.G.getValue();
            if (c0ymf2 != null && (viewGroup = c0ymf2.LIZ) != null) {
                layoutParams = viewGroup.getLayoutParams();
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
        ((C0YMF) this.G.getValue()).LIZ.setVisibility(0);
        ((C0YMF) this.G.getValue()).LIZ(searchAggregateCommodity, LJJJIL(), false, M2());
        LJJLL(new InterfaceC871950Y2k() { // from class: X.0YKV
            @Override // X.InterfaceC871950Y2k
            public final void LIZ() {
            }

            @Override // X.InterfaceC871950Y2k
            public final void LIZJ() throws JSONException {
                this.a.N2(searchAggregateCommodity, i);
            }

            @Override // X.InterfaceC871950Y2k
            public final void LIZIZ(C0Y88 param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        });
        View itemView3 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView3, new AbstractViewOnClickListenerC876530YKa() { // from class: X.0YKb
            @Override // X.AbstractViewOnClickListenerC876530YKa
            public final void LIZ() throws JSONException {
                this.b.N2(searchAggregateCommodity, i);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YKC(View itemView, Fragment fragment, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, Integer num, String str, Function2 function2) {
        super(itemView, function2, interfaceC872300Y3t, a0Var, c0y11, fragment, str);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.C = function2;
        this.D = num;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4f__res_0x7f0ac5a7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.E = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS197S1100000_21(this, str, 6));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS150S1200000_21(itemView, this, str, 12));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setOutlineProvider(new C10838045p((int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 8.0f)));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClipToOutline(true);
        this.x = true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0YKC(int i, View view, Fragment fragment, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, Integer num, String str, Function2 function2) {
        Integer num2 = num;
        Fragment fragment2 = fragment;
        C0Y11 c0y112 = c0y11;
        a0 a0Var2 = a0Var;
        InterfaceC872300Y3t interfaceC872300Y3t2 = (i & 4) != 0 ? null : interfaceC872300Y3t;
        a0Var2 = (i & 8) != 0 ? null : a0Var2;
        this(view, (i & 32) != 0 ? null : fragment2, interfaceC872300Y3t2, (i & 16) != 0 ? null : c0y112, a0Var2, (i & 64) != 0 ? null : num2, (i & 128) == 0 ? str : null, function2);
    }
}
