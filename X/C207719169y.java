package X;

import android.animation.AnimatorSet;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.anchor.AnchorIconInjectSupport;
import com.ss.android.ugc.aweme.poi.RemoveBlankEllipsizeTextView;
import com.ss.android.ugc.aweme.poi.anchor.ab.PoiTagChangeMarginRight;
import com.ss.android.ugc.aweme.poi.anchor.utils.PoiAnchorLargeFontUtil;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiVideoAnchorMargin;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.169y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C207719169y implements AnonymousClass1689<C207715169u>, AnchorIconInjectSupport {
    public final View a;
    public final DmtTextView b;
    public final ImageView c;
    public final SmartImageView d;
    public final ViewGroup e;
    public final ViewGroup f;
    public final RemoteImageView g;
    public final DmtTextView h;
    public final ImageView i;
    public final ViewGroup j;
    public final SmartImageView k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final LinearLayout f4253m;
    public final RemoteImageView n;
    public final LinearLayout o;
    public final View p;
    public final LinearLayout q;
    public final AnimatorSet r;
    public InterfaceC1030230co6 s;

    /* renamed from: t, reason: collision with root package name */
    public final C16AI f4254t;
    public static final int u = DimensUtilKt.getDp(8);
    public static final int v = DimensUtilKt.getDp(8);
    public static final int w = DimensUtilKt.getDp(20);
    public static final int x = DimensUtilKt.getDp(12);
    public static final int y = DimensUtilKt.getDp(6);
    public static final int z = DimensUtilKt.getDp(20);
    public static final int A = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    public C16A1 LIZJ() {
        return this.f4254t;
    }

    @Override // X.AnonymousClass1689
    public final void reset() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        this.a.setVisibility(8);
        this.j.setVisibility(8);
        this.f.setVisibility(0);
        this.f.setAlpha(1.0f);
        this.f.setPadding(0, 0, 0, 0);
        this.g.setVisibility(0);
        this.g.setAlpha(1.0f);
        ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
        int i = w;
        layoutParams.width = i;
        this.g.getLayoutParams().height = i;
        ViewGroup.LayoutParams layoutParams2 = this.g.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams2.setMargins(0, 0, y, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, marginLayoutParams2);
        }
        ViewGroup.LayoutParams layoutParams3 = this.n.getLayoutParams();
        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            marginLayoutParams.setMargins(0, 0, y, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.n, marginLayoutParams);
        }
        this.q.setTranslationX(0.0f);
        this.f4253m.setVisibility(8);
        this.f4253m.setAlpha(0.0f);
        this.p.setVisibility(8);
        this.p.getLayoutParams().width = DimensUtilKt.getDp(1);
        this.p.getLayoutParams().height = DimensUtilKt.getDp(1);
        this.p.requestLayout();
        this.r.cancel();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.AnchorIconInjectSupport
    public final void setAnchorIconInjector(InterfaceC1030230co6 interfaceC1030230co6) {
        this.s = interfaceC1030230co6;
    }

    public void LJI(C207715169u state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.LayoutParams layoutParams2 = this.j.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams.leftMargin = ((ViewGroup.MarginLayoutParams) layoutParams).width + ((int) UIUtils.dip2Px(this.a.getContext(), 6.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, marginLayoutParams);
        this.b.setTypeface(Typeface.defaultFromStyle(1));
    }

    public void LJIIJ(C207715169u state) {
        UrlModel urlModelLIZ;
        UrlModel urlModelLIZ2;
        Intrinsics.checkNotNullParameter(state, "state");
        UrlModel urlModel = state.LJIIIIZZ;
        if (urlModel != null) {
            InterfaceC1030230co6 interfaceC1030230co6 = this.s;
            if (interfaceC1030230co6 != null && (urlModelLIZ2 = interfaceC1030230co6.LIZ(urlModel)) != null) {
                urlModel = urlModelLIZ2;
            }
            FrescoHelper.LJIIJJI(urlModel, this.g);
            return;
        }
        UrlModel urlModel2 = state.LJIIIZ;
        InterfaceC1030230co6 interfaceC1030230co62 = this.s;
        if (interfaceC1030230co62 != null && (urlModelLIZ = interfaceC1030230co62.LIZ(urlModel2)) != null) {
            urlModel2 = urlModelLIZ;
        }
        PoiStruct poiStruct = new PoiStruct();
        poiStruct.iconOnEntry = urlModel2;
        C1903760zX1.LIZJ(this.g, poiStruct);
    }

    /* JADX WARN: Type inference failed for: r0v49, types: [X.16AI] */
    public C207719169y(final View parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = parent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t_m_res_0x7f0a8525);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.f_b_res_0x7f0a2ce6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.xur);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t5__res_0x7f0a8427);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t59);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.m9u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.pzr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.f_9_res_0x7f0a2ce0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t3t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.j = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.j4j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.k = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._3p9_res_0x7f0ac0eb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.l = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t04);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.f4253m = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.m9v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.n = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.r95);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.o = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t_4_res_0x7f0a84e7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t1h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.q = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        this.r = new AnimatorSet();
        this.f4254t = new C16A1(parent) { // from class: X.16AI
            @Override // X.C16A1
            public final View LIZ() {
                return this.c.i;
            }

            @Override // X.C16A1
            public final SmartImageView LIZJ() {
                return this.c.k;
            }

            @Override // X.C16A1
            public final DmtTextView LIZLLL() {
                return this.c.l;
            }
        };
    }

    @Override // X.AnonymousClass1689
    /* renamed from: LJIIIZ, reason: merged with bridge method [inline-methods] */
    public final void LIZIZ(C207715169u state) {
        Intrinsics.checkNotNullParameter(state, "state");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("state:");
        sb.append(state);
        ALog.d("PoiAnchor#BaseVC", StringBuilderCache.release(sb));
        if (!state.LJ) {
            this.a.setVisibility(8);
            return;
        }
        int i = 0;
        this.a.setVisibility(0);
        LJIIJ(state);
        C16A8.LIZJ(this.c, this.b, state.LJI);
        LIZJ().LIZIZ(state.LIZLLL);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("renderAnchorName, poiName:");
        sb2.append(state);
        sb2.append(".poiName");
        ALog.d("PoiAnchor#BaseVC", StringBuilderCache.release(sb2));
        boolean z2 = true;
        if (PoiTagChangeMarginRight.LIZIZ && state.LIZLLL.LIZIZ && !TextUtils.isEmpty(state.LJFF)) {
            DmtTextView dmtTextView = this.h;
            if (dmtTextView instanceof RemoveBlankEllipsizeTextView) {
                ((RemoveBlankEllipsizeTextView) dmtTextView).setSuffixEnable(true);
            }
        }
        this.h.setText(state.LJFF);
        UrlModel urlModel = state.LJII;
        if (urlModel != null) {
            EnsureManager.ensureNotReachHere("poi anchor server icon deprecated");
            this.d.setVisibility(0);
            FrescoHelper.LIZJ(this.d, urlModel);
        } else {
            this.d.setVisibility(8);
        }
        LJI(state);
        if (PoiAnchorLargeFontUtil.LIZ()) {
            this.b.setTextSize(0, DuxUnitExtensionKt.dp2px(16));
            this.h.setTextSize(0, DuxUnitExtensionKt.dp2px(16));
            this.l.setTextSize(0, DuxUnitExtensionKt.dp2px(14));
            ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
            layoutParams.height = DimensUtilKt.getDp(23);
            layoutParams.width = DimensUtilKt.getDp(23);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams);
            if (state.LJIILL != -1) {
                ViewGroup.LayoutParams layoutParams2 = this.f.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                layoutParams3.height = DimensUtilKt.getDp(Integer.valueOf(state.LJIILL));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams3);
            } else {
                ViewGroup.LayoutParams layoutParams4 = this.f.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) layoutParams4;
                layoutParams5.height = DimensUtilKt.getDp(35);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams5);
                ViewGroup.LayoutParams layoutParams6 = this.j.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams6;
                marginLayoutParams.topMargin = DimensUtilKt.getDp(-7);
                marginLayoutParams.leftMargin = DimensUtilKt.getDp(29);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, marginLayoutParams);
            }
        }
        PoiVideoAnchorMargin poiVideoAnchorMargin = state.LJIIL;
        if (poiVideoAnchorMargin != null && poiVideoAnchorMargin.getLeftMargin() > 0 && poiVideoAnchorMargin.getRightMargin() > 0) {
            this.e.setPadding(UtilityKotlinExtentionsKt.getDpInt(poiVideoAnchorMargin.getLeftMargin()), 0, UtilityKotlinExtentionsKt.getDpInt(poiVideoAnchorMargin.getRightMargin()), 0);
        }
        C16A7 c16a7 = state.LJIILIIL;
        if (c16a7 != null) {
            UrlModel urlModel2 = c16a7.LIZIZ;
            if (urlModel2 != null) {
                RemoteImageView remoteImageView = this.n;
                if (remoteImageView != null) {
                    try {
                        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(remoteImageView.getContext().getResources());
                        genericDraweeHierarchyBuilder.setPlaceholderImage(R.drawable.__res_0x7f084d6f);
                        genericDraweeHierarchyBuilder.setFailureImage(R.drawable.__res_0x7f084d6f);
                        remoteImageView.setHierarchy(genericDraweeHierarchyBuilder.build());
                        FrescoHelper.LJIIJJI(urlModel2, remoteImageView);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.PoiUtils", "showIconWithPlaceHolder", "java/lang/Exception", ProfileManager.VERSION);
                        remoteImageView.setImageResource(R.drawable.__res_0x7f084d6f);
                    }
                }
            } else {
                this.n.setVisibility(4);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.o);
            List<String> list = c16a7.LIZ;
            if (list != null && !list.isEmpty()) {
                this.o.setVisibility(0);
                int size = c16a7.LIZ.size();
                if (size <= 1) {
                    z2 = false;
                }
                int iDip2Px = (int) UIUtils.dip2Px(this.o.getContext(), 2.0f);
                int iDip2Px2 = (int) UIUtils.dip2Px(this.o.getContext(), 4.0f);
                for (Object obj : c16a7.LIZ) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str = (String) obj;
                    if (!TextUtils.isEmpty(str)) {
                        DmtTextView dmtTextView2 = new DmtTextView(this.o.getContext());
                        dmtTextView2.setText(str);
                        dmtTextView2.setTextSize(13.0f);
                        dmtTextView2.setTextColor(-1);
                        dmtTextView2.setGravity(17);
                        dmtTextView2.setSingleLine();
                        dmtTextView2.setEllipsize(TextUtils.TruncateAt.END);
                        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams7.gravity = 16;
                        this.o.addView(dmtTextView2, layoutParams7);
                        if (z2 && i != size - 1) {
                            RemoteImageView remoteImageView2 = new RemoteImageView(this.o.getContext());
                            remoteImageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(iDip2Px, iDip2Px);
                            layoutParams8.setMarginStart(iDip2Px2);
                            layoutParams8.setMarginEnd(iDip2Px2);
                            layoutParams8.gravity = 16;
                            remoteImageView2.setImageResource(R.drawable.__res_0x7f084de3);
                            this.o.addView(remoteImageView2, layoutParams8);
                        }
                    }
                    i = i2;
                }
                return;
            }
            this.o.setVisibility(8);
            return;
        }
        this.f4253m.setVisibility(8);
    }
}
