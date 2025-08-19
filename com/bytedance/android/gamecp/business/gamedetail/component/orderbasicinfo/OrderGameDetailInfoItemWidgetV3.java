package com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo;

import X.C0PLE;
import X.C0WPS;
import X.C11U6;
import X.C1618880s7X;
import X.C1884240z1X;
import X.C19619511ig;
import X.C19626811jr;
import X.C19634211l3;
import X.C19638211lh;
import X.C19649911na;
import X.C19650911nk;
import X.C19651911nu;
import X.C19664911q0;
import X.C19670511qu;
import X.C19672711rG;
import X.C19684611tB;
import X.C19685511tK;
import X.C826900WPd;
import Y.ACListenerS40S0100000_2;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.ui.FlowLayout;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class OrderGameDetailInfoItemWidgetV3 extends BaseGameDetailWidget<C19684611tB> {
    public TextView A;
    public TextView B;
    public FlowLayout C;
    public final Function0<Unit> C1;
    public int D;
    public int E;
    public int F;
    public ImageView G;
    public ConstraintLayout H;
    public View H0;
    public boolean H1;
    public TextView I;

    /* renamed from: J, reason: collision with root package name */
    public View f5451J;
    public final boolean K;
    public final boolean L;
    public HSImageView L0;
    public boolean L1;
    public View M;
    public View N;

    /* renamed from: O, reason: collision with root package name */
    public HSImageView f5452O;
    public HSImageView P;
    public View P0;
    public View Q;
    public View R;
    public View S;
    public View T;
    public View U;
    public View V;
    public View V0;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public final boolean f5453X;

    /* renamed from: Y, reason: collision with root package name */
    public ViewGroup f5454Y;
    public ViewGroup Z;
    public View b1;
    public ImageView g1;
    public final C19619511ig n;
    public final C19626811jr o;
    public final C19664911q0 p;
    public View p1;
    public final String q;
    public final boolean r;
    public final Integer s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5455t;
    public final Lazy u;
    public View u1;
    public final Lazy v;
    public HSImageView v1;
    public final Lazy w;
    public final Lazy x;
    public View x1;
    public final Lazy y;
    public TextView y1;
    public int z;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1360;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        HSImageView hSImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ViewGroup viewGroupLJFF;
        int i;
        Integer numValueOf;
        int iLIZJ;
        C19638211lh c19638211lhLIZJ;
        C19650911nk c19650911nkLIZIZ;
        C19638211lh c19638211lhLIZJ2;
        C19650911nk c19650911nkLIZIZ2;
        C19638211lh c19638211lhLIZJ3;
        C19650911nk c19650911nkLIZIZ3;
        GameImageBundler gameImageBundlerLIZIZ;
        ViewGroup.LayoutParams layoutParams;
        C19649911na c19649911na;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        super.onMount();
        GameCPLogger.LIZJ(this.q, "Game_Head onMount");
        this.v1 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jrp);
        this.x1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jrq);
        this.y1 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jsu);
        this.A = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._2bh_res_0x7f0ab846);
        this.B = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._2bi_res_0x7f0ab847);
        this.C = (FlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.zz5);
        this.H = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.sg7);
        this.I = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id._2s9_res_0x7f0abb11);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.m_p_res_0x7f0a596e);
        this.G = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.sg6);
        this.f5451J = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.dpd);
        this.M = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._377_res_0x7f0ac3bd);
        this.f5452O = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._376_res_0x7f0ac3bc);
        this.N = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._375_res_0x7f0ac3bb);
        this.p1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._37__res_0x7f0ac3c3);
        this.u1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._379_res_0x7f0ac3bf);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._38e_res_0x7f0ac3c8);
        this.Q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        if (this.K && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            C19670511qu.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, C826900WPd.LIZIZ(44.0f) + ((Number) this.y.getValue()).intValue());
        }
        View view = this.Q;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 98));
        }
        this.P = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._38a_res_0x7f0ac3c4);
        this.U = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._38b_res_0x7f0ac3c5);
        this.V = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._38c_res_0x7f0ac3c6);
        this.R = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._37__res_0x7f0ac3c0);
        this.S = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._37__res_0x7f0ac3c1);
        this.T = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._37__res_0x7f0ac3c2);
        String str = null;
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.context).inflate(R.layout.__res_0x7f0d1362, (ViewGroup) null);
        this.Z = viewGroup;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._370_res_0x7f0ac3b6);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.H0 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup2 = this.Z;
        if (viewGroup2 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._371_res_0x7f0ac3b7);
        } else {
            hSImageView = null;
        }
        this.L0 = hSImageView;
        ViewGroup viewGroup3 = this.Z;
        if (viewGroup3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id._372_res_0x7f0ac3b8);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.P0 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup4 = this.Z;
        if (viewGroup4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id._373_res_0x7f0ac3b9);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.V0 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ViewGroup viewGroup5 = this.Z;
        if (viewGroup5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id._374_res_0x7f0ac3ba);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        this.b1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (C19651911nu.LIZIZ()) {
            C1618880s7X.LJFF(this.v1);
            C1618880s7X.LJFF(this.f5452O);
            C1618880s7X.LJFF(this.P);
            C1618880s7X.LJFF(this.L0);
        }
        C19664911q0 c19664911q0 = this.p;
        if (c19664911q0 != null && (c19649911na = c19664911q0.LIZ) != null && (window = c19649911na.LJFF) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.ehu)) != null) {
            viewGroupLJFF = UtilityKotlinExtentionsKt.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        } else {
            viewGroupLJFF = null;
        }
        this.f5454Y = viewGroupLJFF;
        if (this.L) {
            ImageView imageView = new ImageView(this.context);
            this.g1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            ImageView imageView2 = this.g1;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f0821f7);
            }
        }
        HSImageView hSImageView2 = this.f5452O;
        if (hSImageView2 != null && (layoutParams = hSImageView2.getLayoutParams()) != null) {
            i = layoutParams.width;
        } else {
            i = -1;
        }
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(i, -1);
        ViewGroup viewGroup6 = this.Z;
        if (viewGroup6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup6, layoutParams2);
        }
        C19626811jr c19626811jr = this.o;
        if (c19626811jr != null && (c19638211lhLIZJ3 = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ3 = c19638211lhLIZJ3.LIZIZ()) != null && (gameImageBundlerLIZIZ = c19650911nkLIZIZ3.LIZIZ()) != null) {
            HSImageView hSImageView3 = this.f5452O;
            if (hSImageView3 != null) {
                boolean z = C1884240z1X.LIZ;
                C11U6.LIZ(hSImageView3, gameImageBundlerLIZIZ, C1884240z1X.LIZJ("dygame_tech_detail_header_image_load", Jh(gameImageBundlerLIZIZ)), gameImageBundlerLIZIZ.getThumbImageUrl());
            }
            HSImageView hSImageView4 = this.P;
            if (hSImageView4 != null) {
                C11U6.LIZ(hSImageView4, gameImageBundlerLIZIZ, null, gameImageBundlerLIZIZ.getThumbImageUrl());
            }
            HSImageView hSImageView5 = this.L0;
            if (hSImageView5 != null) {
                C11U6.LIZ(hSImageView5, gameImageBundlerLIZIZ, null, gameImageBundlerLIZIZ.getThumbImageUrl());
            }
        }
        if (this.r) {
            View view2 = this.x1;
            if (view2 != null) {
                view2.setBackgroundResource(R.drawable.__res_0x7f0821e2);
            }
            TextView textView = this.y1;
            if (textView != null) {
                textView.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060d0c));
            }
            TextView textView2 = this.A;
            if (textView2 != null) {
                textView2.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060d0f));
            }
            TextView textView3 = this.B;
            if (textView3 != null) {
                textView3.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060d0f));
            }
            this.z = R.drawable.__res_0x7f0821ef;
            TextView textView4 = this.I;
            if (textView4 != null) {
                textView4.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060d0f));
            }
            ConstraintLayout constraintLayout = this.H;
            if (constraintLayout != null) {
                constraintLayout.setBackgroundResource(R.drawable.__res_0x7f082274);
            }
            ImageView imageView3 = this.G;
            if (imageView3 != null) {
                imageView3.setBackgroundResource(R.drawable.__res_0x7f082253);
            }
            this.D = R.style.__res_0x7f1207fb;
            this.E = R.drawable.__res_0x7f082258;
            this.F = R.style.__res_0x7f1207f9;
        }
        if (!this.L) {
            ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-1, C826900WPd.LIZIZ(44.0f) + ((Number) this.y.getValue()).intValue());
            View view3 = this.Q;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams3);
            }
            View view4 = this.M;
            if (view4 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view4);
            }
            View view5 = this.R;
            if (view5 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view5);
            }
            View view6 = this.V;
            if (view6 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view6);
            }
        }
        C19626811jr c19626811jr2 = this.o;
        if (c19626811jr2 != null && (c19638211lhLIZJ2 = c19626811jr2.LIZJ()) != null && (c19650911nkLIZIZ2 = c19638211lhLIZJ2.LIZIZ()) != null) {
            numValueOf = Integer.valueOf(c19650911nkLIZIZ2.LIZ(R.color.__res_0x7f060cab));
        } else {
            numValueOf = null;
        }
        boolean z2 = false;
        if (numValueOf != null) {
            if (this.L) {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{numValueOf.intValue(), C826900WPd.LIZJ(R.color.transparent)});
                gradientDrawable.setGradientType(0);
                View view7 = this.S;
                if (view7 != null) {
                    view7.setBackground(gradientDrawable);
                }
                View view8 = this.V0;
                if (view8 != null) {
                    view8.setBackground(gradientDrawable);
                }
                GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{C0PLE.LIZ(0.3f, numValueOf.intValue()), C826900WPd.LIZJ(R.color.transparent)});
                gradientDrawable2.setGradientType(0);
                View view9 = this.T;
                if (view9 != null) {
                    view9.setBackground(gradientDrawable2);
                }
                View view10 = this.b1;
                if (view10 != null) {
                    view10.setBackground(gradientDrawable2);
                }
                GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{numValueOf.intValue(), C0PLE.LIZ(0.4f, numValueOf.intValue())});
                gradientDrawable3.setGradientType(0);
                View view11 = this.U;
                if (view11 != null) {
                    view11.setBackground(gradientDrawable3);
                }
            }
            HSImageView hSImageView6 = this.f5452O;
            if (hSImageView6 != null) {
                hSImageView6.setBackgroundColor(numValueOf.intValue());
            }
            View view12 = this.N;
            if (view12 != null) {
                view12.setBackgroundColor(numValueOf.intValue());
            }
            HSImageView hSImageView7 = this.P;
            if (hSImageView7 != null) {
                hSImageView7.setBackgroundColor(numValueOf.intValue());
            }
            HSImageView hSImageView8 = this.L0;
            if (hSImageView8 != null) {
                hSImageView8.setBackgroundColor(numValueOf.intValue());
            }
            View view13 = this.H0;
            if (view13 != null) {
                view13.setBackgroundColor(numValueOf.intValue());
            }
            View view14 = this.V;
            if (view14 != null) {
                view14.setBackgroundColor(numValueOf.intValue());
            }
        }
        if (this.r) {
            Integer num = this.s;
            if (num != null && num.intValue() == 1) {
                C19626811jr c19626811jr3 = this.o;
                if (c19626811jr3 != null && (c19638211lhLIZJ = c19626811jr3.LIZJ()) != null && (c19650911nkLIZIZ = c19638211lhLIZJ.LIZIZ()) != null) {
                    iLIZJ = c19650911nkLIZIZ.LIZ(R.color.white);
                } else {
                    iLIZJ = C826900WPd.LIZJ(R.color.white);
                }
                float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, new RectF(0.0f, 0.0f, 0.0f, 0.0f), fArr));
                shapeDrawable.getPaint().setColor(iLIZJ);
                View view15 = this.p1;
                if (view15 != null) {
                    view15.setBackground(shapeDrawable);
                }
                View view16 = this.p1;
                if (view16 != null) {
                    UtilityKotlinExtentionsKt.LJIIJ(view16);
                }
                View view17 = this.V;
                if (view17 != null) {
                    UtilityKotlinExtentionsKt.LJIIIIZZ(view17);
                }
                View view18 = this.N;
                if (view18 != null) {
                    UtilityKotlinExtentionsKt.LJIIIIZZ(view18);
                }
                View view19 = this.u1;
                if (view19 != null) {
                    view19.setBackgroundColor(iLIZJ);
                }
            } else {
                View view20 = this.p1;
                if (view20 != null) {
                    view20.setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f0821e0));
                }
                View view21 = this.p1;
                if (view21 != null) {
                    UtilityKotlinExtentionsKt.LJIIJ(view21);
                }
                View view22 = this.V;
                if (view22 != null) {
                    UtilityKotlinExtentionsKt.LJIIIIZZ(view22);
                }
                View view23 = this.N;
                if (view23 != null) {
                    UtilityKotlinExtentionsKt.LJIIIIZZ(view23);
                }
                HSImageView hSImageView9 = this.f5452O;
                if (hSImageView9 != null) {
                    hSImageView9.setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f0821e0));
                }
                View view24 = this.u1;
                if (view24 != null) {
                    view24.setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f0821e0));
                }
            }
        }
        C19619511ig c19619511ig = (C19619511ig) useConstant(C19634211l3.LIZIZ);
        if (c19619511ig != null) {
            str = c19619511ig.LJJ;
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION) && this.K) {
            z2 = true;
        }
        Mh(z2);
        if (!this.K) {
            View view25 = this.Q;
            if (view25 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view25);
            }
            View view26 = this.M;
            if (view26 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view26);
            }
            View view27 = this.N;
            if (view27 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view27);
            }
            View view28 = this.R;
            if (view28 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view28);
            }
        }
        Kh(1, "0", this.p1);
        Kh(1, ProfileManager.VERSION, this.u1);
        Kh(2, "0", this.P);
        Kh(2, ProfileManager.VERSION, this.f5452O);
    }

    public final Map<String, String> Jh(GameImageBundler gameImageBundler) {
        String str;
        boolean z;
        Object obj;
        String thumbHeifImageUrl;
        String thumbImageUrl;
        String str2;
        Pair[] pairArr = new Pair[4];
        C19619511ig c19619511ig = this.n;
        String str3 = "";
        if (c19619511ig == null || (str = c19619511ig.LIZ) == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("game_id", str);
        C19619511ig c19619511ig2 = this.n;
        if (c19619511ig2 != null && (str2 = c19619511ig2.LJJLIL) != null) {
            str3 = str2;
        }
        pairArr[1] = TuplesKt.to("game_name", str3);
        if (gameImageBundler != null && (thumbImageUrl = gameImageBundler.getThumbImageUrl()) != null && thumbImageUrl.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        String str4 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[2] = TuplesKt.to("has_thumb_image", obj);
        if (gameImageBundler == null || (thumbHeifImageUrl = gameImageBundler.getThumbHeifImageUrl()) == null || thumbHeifImageUrl.length() <= 0) {
            str4 = "0";
        }
        pairArr[3] = TuplesKt.to("has_thumb_heif_image", str4);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public final void Mh(boolean z) {
        if (!this.L) {
            if (this.r) {
                if (z) {
                    View view = this.u1;
                    if (view != null) {
                        UtilityKotlinExtentionsKt.LJIIJ(view);
                    }
                    View view2 = this.p1;
                    if (view2 != null) {
                        UtilityKotlinExtentionsKt.LJIIIIZZ(view2);
                        return;
                    }
                    return;
                }
                View view3 = this.u1;
                if (view3 != null) {
                    UtilityKotlinExtentionsKt.LJIIIIZZ(view3);
                }
                View view4 = this.p1;
                if (view4 == null) {
                    return;
                }
                UtilityKotlinExtentionsKt.LJIIJ(view4);
                return;
            }
            if (z) {
                View view5 = this.N;
                if (view5 != null) {
                    UtilityKotlinExtentionsKt.LJIIJ(view5);
                    return;
                }
                return;
            }
            View view6 = this.N;
            if (view6 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIIIIZZ(view6);
            return;
        }
        View view7 = this.V;
        if (view7 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(view7);
        }
        View view8 = this.M;
        if (view8 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(view8);
        }
        View view9 = this.R;
        if (view9 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(view9);
        }
        if (z) {
            View view10 = this.V;
            if (view10 != null) {
                view10.setAlpha(0.0f);
            }
            HSImageView hSImageView = this.f5452O;
            if (hSImageView != null) {
                hSImageView.setAlpha(1.0f);
            }
            View view11 = this.R;
            if (view11 != null) {
                view11.setAlpha(1.0f);
                return;
            }
            return;
        }
        View view12 = this.V;
        if (view12 != null) {
            view12.setAlpha(1.0f);
        }
        HSImageView hSImageView2 = this.f5452O;
        if (hSImageView2 != null) {
            hSImageView2.setAlpha(0.0f);
        }
        View view13 = this.R;
        if (view13 == null) {
            return;
        }
        view13.setAlpha(0.0f);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Lh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19684611tB props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidgetV3$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684611tB) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS886S0100000_2(this, 14));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidgetV3$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684611tB) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 196));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidgetV3$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684611tB) obj).LJFF;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 197));
        if (props.LJIIIIZZ != null && (!r0.isEmpty())) {
            k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidgetV3$onUpdate$7
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19684611tB) obj).LJIIIIZZ;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 198));
        } else if (!TextUtils.isEmpty(props.LJII)) {
            k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidgetV3$onUpdate$9
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19684611tB) obj).LJII;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 77));
        }
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidgetV3$onUpdate$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684611tB) obj).LJIIIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 193));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidgetV3$onUpdate$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684611tB) obj).LJI;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 78));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidgetV3$onUpdate$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684611tB) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 194));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidgetV3$onUpdate$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C19684611tB) obj).LIZIZ);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 195));
        sendIntent(C19672711rG.LIZ);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final void Kh(int i, final String str, View view) {
        if (view != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJIIZILJ(view, "top_pic", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("top_pic_source", Integer.valueOf(i))), new TrackRegisterStrategy() { // from class: X.0QXF
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 3;
                }

                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final Map<String, String> getShowExtraAttrs() {
                    String str2;
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("is_fullscreen", str);
                    if (this.H1) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    pairArr[1] = TuplesKt.to("is_first_show", str2);
                    Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                    this.H1 = false;
                    return mapMapOf;
                }
            }, false, 48);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderGameDetailInfoItemWidgetV3(C19685511tK uiStyle, C19619511ig c19619511ig, C19626811jr c19626811jr, C19664911q0 c19664911q0, Function1<? super RecyclerViewItemWidget<C19684611tB>, ? extends Object> function1) {
        boolean z;
        boolean z2;
        boolean z3;
        C19638211lh c19638211lhLIZJ;
        C19650911nk c19650911nkLIZIZ;
        C19638211lh c19638211lhLIZJ2;
        C19650911nk c19650911nkLIZIZ2;
        C19638211lh c19638211lhLIZJ3;
        C19650911nk c19650911nkLIZIZ3;
        C19638211lh c19638211lhLIZJ4;
        super(null, function1, null, 4);
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        Integer numValueOf = null;
        this.n = c19619511ig;
        this.o = c19626811jr;
        this.p = c19664911q0;
        this.q = "OrderGameDetailInfoWidgetV3";
        boolean z4 = false;
        if (c19626811jr != null && (c19638211lhLIZJ4 = c19626811jr.LIZJ()) != null && c19638211lhLIZJ4.LJIIIIZZ()) {
            z = true;
        } else {
            z = false;
        }
        this.r = z;
        if (c19626811jr != null && (c19638211lhLIZJ3 = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ3 = c19638211lhLIZJ3.LIZIZ()) != null) {
            numValueOf = Integer.valueOf(c19650911nkLIZIZ3.LIZJ());
        }
        this.s = numValueOf;
        this.f5455t = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 108));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(109));
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(107));
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(106));
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(105));
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(108));
        this.z = R.drawable.__res_0x7f0821ee;
        this.D = R.style.__res_0x7f1207fa;
        this.E = R.drawable.__res_0x7f082259;
        this.F = R.style.__res_0x7f1207fa;
        this.K = !C0WPS.LIZ();
        if (c19626811jr != null && (c19638211lhLIZJ2 = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ2 = c19638211lhLIZJ2.LIZIZ()) != null && c19650911nkLIZIZ2.LJ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.L = z2;
        if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ = c19638211lhLIZJ.LIZIZ()) != null) {
            c19650911nkLIZIZ.LIZLLL();
        }
        if (c19619511ig != null && c19619511ig.LIZJ()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.W = z3;
        if (c19619511ig != null && c19619511ig.LIZLLL()) {
            z4 = true;
        }
        this.f5453X = z4;
        this.C1 = AFLambdaS337S0000000_39.get$arr$(104);
        this.H1 = true;
    }
}
