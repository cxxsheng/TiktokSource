package com.bytedance.android.gamecp.business.gamedetail.component.basicinfo;

import X.C0PLE;
import X.C11U6;
import X.C1618880s7X;
import X.C1884240z1X;
import X.C19617511iM;
import X.C19619511ig;
import X.C19626811jr;
import X.C19638211lh;
import X.C19649911na;
import X.C19650911nk;
import X.C19651911nu;
import X.C19664911q0;
import X.C19670511qu;
import X.C19672711rG;
import X.C19684211t7;
import X.C19684511tA;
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
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class AudienceGameDetailInfoWidgetV3 extends BaseGameDetailWidget<C19684511tA> {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public HSImageView C1;
    public final Lazy D;
    public HSImageView E;
    public View F;
    public TextView G;
    public TextView H;
    public View H0;
    public View H1;
    public FlowLayout I;

    /* renamed from: J, reason: collision with root package name */
    public int f5407J;
    public int K;
    public int L;
    public View L0;
    public View L1;
    public ConstraintLayout M;
    public TextView N;

    /* renamed from: O, reason: collision with root package name */
    public ImageView f5408O;
    public TextView P;
    public TextView P0;
    public View P1;
    public TextView Q;
    public int R;
    public View S;
    public View T;
    public ImageView T1;
    public HSImageView U;
    public HSImageView V;
    public TextView V0;
    public View V1;
    public View W;

    /* renamed from: X, reason: collision with root package name */
    public View f5409X;

    /* renamed from: Y, reason: collision with root package name */
    public View f5410Y;
    public View Z;
    public int b1;
    public View b2;
    public int g1;
    public final Function0<Unit> g2;
    public final C19619511ig n;
    public final C19626811jr o;
    public final C19664911q0 p;
    public boolean p1;
    public boolean p2;
    public final String q;
    public final C19617511iM r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f5411t;
    public final boolean u;
    public final boolean u1;
    public boolean u2;
    public final Integer v;
    public ViewGroup v1;
    public final Lazy w;
    public final Lazy x;
    public ViewGroup x1;
    public final Lazy y;
    public View y1;
    public final Lazy z;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13ce;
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
        this.T = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._377_res_0x7f0ac3bd);
        this.U = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._376_res_0x7f0ac3bc);
        this.S = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._375_res_0x7f0ac3bb);
        this.V1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._37__res_0x7f0ac3c3);
        this.b2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._379_res_0x7f0ac3bf);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._38e_res_0x7f0ac3c8);
        this.W = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        if (this.s && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            C19670511qu.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, C826900WPd.LIZIZ(44.0f) + ((Number) this.D.getValue()).intValue());
        }
        View view = this.W;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 94));
        }
        this.V = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._38a_res_0x7f0ac3c4);
        this.H0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._38b_res_0x7f0ac3c5);
        this.L0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._38c_res_0x7f0ac3c6);
        this.f5409X = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._37__res_0x7f0ac3c0);
        this.f5410Y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._37__res_0x7f0ac3c1);
        this.Z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._37__res_0x7f0ac3c2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.dpd);
        this.E = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.m3h);
        this.F = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.m3i);
        this.G = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._2bg_res_0x7f0ab845);
        this.H = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.raa);
        this.I = (FlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.iz0);
        this.M = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.sg7);
        this.N = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id._2s9_res_0x7f0abb11);
        this.f5408O = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.sg6);
        this.P = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._2bh_res_0x7f0ab846);
        this.Q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._2bi_res_0x7f0ab847);
        this.P0 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.tv_score);
        this.V0 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1y6_res_0x7f0ab5b5);
        Integer numValueOf = null;
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.context).inflate(R.layout.__res_0x7f0d1362, (ViewGroup) null);
        this.x1 = viewGroup;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._370_res_0x7f0ac3b6);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.y1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup2 = this.x1;
        if (viewGroup2 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._371_res_0x7f0ac3b7);
        } else {
            hSImageView = null;
        }
        this.C1 = hSImageView;
        ViewGroup viewGroup3 = this.x1;
        if (viewGroup3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id._372_res_0x7f0ac3b8);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.H1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup4 = this.x1;
        if (viewGroup4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id._373_res_0x7f0ac3b9);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.L1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ViewGroup viewGroup5 = this.x1;
        if (viewGroup5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id._374_res_0x7f0ac3ba);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        this.P1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (C19651911nu.LIZIZ()) {
            C1618880s7X.LJFF(this.E);
            C1618880s7X.LJFF(this.U);
            C1618880s7X.LJFF(this.V);
            C1618880s7X.LJFF(this.C1);
        }
        C19664911q0 c19664911q0 = this.p;
        if (c19664911q0 != null && (c19649911na = c19664911q0.LIZ) != null && (window = c19649911na.LJFF) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.ehu)) != null) {
            viewGroupLJFF = UtilityKotlinExtentionsKt.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        } else {
            viewGroupLJFF = null;
        }
        this.v1 = viewGroupLJFF;
        if (this.f5411t) {
            ImageView imageView = new ImageView(this.context);
            this.T1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            ImageView imageView2 = this.T1;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f0821f7);
            }
        }
        HSImageView hSImageView2 = this.U;
        if (hSImageView2 != null && (layoutParams = hSImageView2.getLayoutParams()) != null) {
            i = layoutParams.width;
        } else {
            i = -1;
        }
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(i, -1);
        ViewGroup viewGroup6 = this.x1;
        if (viewGroup6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup6, layoutParams2);
        }
        C19626811jr c19626811jr = this.o;
        if (c19626811jr != null && (c19638211lhLIZJ3 = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ3 = c19638211lhLIZJ3.LIZIZ()) != null && (gameImageBundlerLIZIZ = c19650911nkLIZIZ3.LIZIZ()) != null) {
            HSImageView hSImageView3 = this.U;
            if (hSImageView3 != null) {
                boolean z = C1884240z1X.LIZ;
                C11U6.LIZ(hSImageView3, gameImageBundlerLIZIZ, C1884240z1X.LIZJ("dygame_tech_detail_header_image_load", Jh(gameImageBundlerLIZIZ)), gameImageBundlerLIZIZ.getThumbImageUrl());
            }
            HSImageView hSImageView4 = this.V;
            if (hSImageView4 != null) {
                C11U6.LIZ(hSImageView4, gameImageBundlerLIZIZ, null, gameImageBundlerLIZIZ.getThumbImageUrl());
            }
            HSImageView hSImageView5 = this.C1;
            if (hSImageView5 != null) {
                C11U6.LIZ(hSImageView5, gameImageBundlerLIZIZ, null, gameImageBundlerLIZIZ.getThumbImageUrl());
            }
        }
        if (this.u) {
            View view2 = this.F;
            if (view2 != null) {
                view2.setBackgroundResource(R.drawable.__res_0x7f0821e2);
            }
            TextView textView = this.G;
            if (textView != null) {
                textView.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060d0c));
            }
            TextView textView2 = this.H;
            if (textView2 != null) {
                textView2.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060d10));
            }
            TextView textView3 = this.P;
            if (textView3 != null) {
                textView3.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060d0f));
            }
            TextView textView4 = this.Q;
            if (textView4 != null) {
                textView4.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060d0f));
            }
            this.R = R.drawable.__res_0x7f0821ef;
            TextView textView5 = this.N;
            if (textView5 != null) {
                textView5.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060d0f));
            }
            ConstraintLayout constraintLayout = this.M;
            if (constraintLayout != null) {
                constraintLayout.setBackgroundResource(R.drawable.__res_0x7f082274);
            }
            ImageView imageView3 = this.f5408O;
            if (imageView3 != null) {
                imageView3.setBackgroundResource(R.drawable.__res_0x7f082253);
            }
            this.f5407J = R.style.__res_0x7f1207fb;
            this.K = R.drawable.__res_0x7f082258;
            this.L = R.style.__res_0x7f1207f9;
            TextView textView6 = this.V0;
            if (textView6 != null) {
                textView6.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060d0f));
            }
            this.b1 = R.color.__res_0x7f060cfa;
            this.g1 = R.color.__res_0x7f060d0f;
        }
        if (!this.f5411t) {
            ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-1, C826900WPd.LIZIZ(44.0f) + ((Number) this.D.getValue()).intValue());
            View view3 = this.W;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams3);
            }
            View view4 = this.T;
            if (view4 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view4);
            }
            View view5 = this.f5409X;
            if (view5 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view5);
            }
            View view6 = this.L0;
            if (view6 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view6);
            }
        }
        C19626811jr c19626811jr2 = this.o;
        if (c19626811jr2 != null && (c19638211lhLIZJ2 = c19626811jr2.LIZJ()) != null && (c19650911nkLIZIZ2 = c19638211lhLIZJ2.LIZIZ()) != null) {
            numValueOf = Integer.valueOf(c19650911nkLIZIZ2.LIZ(R.color.__res_0x7f060cab));
        }
        boolean z2 = false;
        if (numValueOf != null) {
            if (this.f5411t) {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{numValueOf.intValue(), C826900WPd.LIZJ(R.color.transparent)});
                gradientDrawable.setGradientType(0);
                View view7 = this.f5410Y;
                if (view7 != null) {
                    view7.setBackground(gradientDrawable);
                }
                View view8 = this.L1;
                if (view8 != null) {
                    view8.setBackground(gradientDrawable);
                }
                GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{C0PLE.LIZ(0.3f, numValueOf.intValue()), C826900WPd.LIZJ(R.color.transparent)});
                gradientDrawable2.setGradientType(0);
                View view9 = this.Z;
                if (view9 != null) {
                    view9.setBackground(gradientDrawable2);
                }
                View view10 = this.P1;
                if (view10 != null) {
                    view10.setBackground(gradientDrawable2);
                }
                GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{numValueOf.intValue(), C0PLE.LIZ(0.4f, numValueOf.intValue())});
                gradientDrawable3.setGradientType(0);
                View view11 = this.H0;
                if (view11 != null) {
                    view11.setBackground(gradientDrawable3);
                }
            }
            HSImageView hSImageView6 = this.U;
            if (hSImageView6 != null) {
                hSImageView6.setBackgroundColor(numValueOf.intValue());
            }
            View view12 = this.S;
            if (view12 != null) {
                view12.setBackgroundColor(numValueOf.intValue());
            }
            HSImageView hSImageView7 = this.V;
            if (hSImageView7 != null) {
                hSImageView7.setBackgroundColor(numValueOf.intValue());
            }
            HSImageView hSImageView8 = this.C1;
            if (hSImageView8 != null) {
                hSImageView8.setBackgroundColor(numValueOf.intValue());
            }
            View view13 = this.y1;
            if (view13 != null) {
                view13.setBackgroundColor(numValueOf.intValue());
            }
            View view14 = this.L0;
            if (view14 != null) {
                view14.setBackgroundColor(numValueOf.intValue());
            }
        }
        if (this.u) {
            Integer num = this.v;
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
                View view15 = this.V1;
                if (view15 != null) {
                    view15.setBackground(shapeDrawable);
                }
                View view16 = this.V1;
                if (view16 != null) {
                    UtilityKotlinExtentionsKt.LJIIJ(view16);
                }
                View view17 = this.L0;
                if (view17 != null) {
                    UtilityKotlinExtentionsKt.LJIIIIZZ(view17);
                }
                View view18 = this.S;
                if (view18 != null) {
                    UtilityKotlinExtentionsKt.LJIIIIZZ(view18);
                }
                View view19 = this.b2;
                if (view19 != null) {
                    view19.setBackgroundColor(iLIZJ);
                }
            } else {
                View view20 = this.V1;
                if (view20 != null) {
                    view20.setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f0821e0));
                }
                View view21 = this.V1;
                if (view21 != null) {
                    UtilityKotlinExtentionsKt.LJIIJ(view21);
                }
                View view22 = this.L0;
                if (view22 != null) {
                    UtilityKotlinExtentionsKt.LJIIIIZZ(view22);
                }
                View view23 = this.S;
                if (view23 != null) {
                    UtilityKotlinExtentionsKt.LJIIIIZZ(view23);
                }
                HSImageView hSImageView9 = this.U;
                if (hSImageView9 != null) {
                    hSImageView9.setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f0821e0));
                }
                View view24 = this.b2;
                if (view24 != null) {
                    view24.setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f0821e0));
                }
            }
        }
        C19619511ig c19619511ig = this.n;
        if (c19619511ig != null && c19619511ig.LIZJ() && this.s) {
            z2 = true;
        }
        Mh(z2);
        if (!this.s) {
            View view25 = this.W;
            if (view25 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view25);
            }
            View view26 = this.T;
            if (view26 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view26);
            }
            View view27 = this.S;
            if (view27 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view27);
            }
            View view28 = this.f5409X;
            if (view28 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view28);
            }
        }
        Kh(1, "0", this.V1);
        Kh(1, ProfileManager.VERSION, this.b2);
        Kh(2, "0", this.V);
        Kh(2, ProfileManager.VERSION, this.U);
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
        if (!this.f5411t) {
            if (this.u) {
                if (z) {
                    View view = this.b2;
                    if (view != null) {
                        UtilityKotlinExtentionsKt.LJIIJ(view);
                    }
                    View view2 = this.V1;
                    if (view2 != null) {
                        UtilityKotlinExtentionsKt.LJIIIIZZ(view2);
                        return;
                    }
                    return;
                }
                View view3 = this.b2;
                if (view3 != null) {
                    UtilityKotlinExtentionsKt.LJIIIIZZ(view3);
                }
                View view4 = this.V1;
                if (view4 == null) {
                    return;
                }
                UtilityKotlinExtentionsKt.LJIIJ(view4);
                return;
            }
            if (z) {
                View view5 = this.S;
                if (view5 != null) {
                    UtilityKotlinExtentionsKt.LJIIJ(view5);
                    return;
                }
                return;
            }
            View view6 = this.S;
            if (view6 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIIIIZZ(view6);
            return;
        }
        View view7 = this.L0;
        if (view7 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(view7);
        }
        View view8 = this.T;
        if (view8 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(view8);
        }
        View view9 = this.f5409X;
        if (view9 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(view9);
        }
        if (z) {
            View view10 = this.L0;
            if (view10 != null) {
                view10.setAlpha(0.0f);
            }
            View view11 = this.f5409X;
            if (view11 != null) {
                view11.setAlpha(1.0f);
            }
            HSImageView hSImageView = this.U;
            if (hSImageView != null) {
                hSImageView.setAlpha(1.0f);
                return;
            }
            return;
        }
        View view12 = this.L0;
        if (view12 != null) {
            view12.setAlpha(1.0f);
        }
        HSImageView hSImageView2 = this.U;
        if (hSImageView2 != null) {
            hSImageView2.setAlpha(0.0f);
        }
        View view13 = this.f5409X;
        if (view13 == null) {
            return;
        }
        view13.setAlpha(0.0f);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Lh, reason: merged with bridge method [inline-methods] */
    public final void J4(final C19684511tA props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        if (props.LJIIL != null && (!r0.isEmpty())) {
            k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV3$onUpdate$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19684511tA) obj).LJIIL;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 65));
        } else if (!TextUtils.isEmpty(props.LJIIJJI)) {
            k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV3$onUpdate$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19684511tA) obj).LJIIJJI;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS913S0100000_29(this, 16));
        }
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV3$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684511tA) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 66));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV3$onUpdate$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684511tA) obj).LJFF;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 67));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV3$onUpdate$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684511tA) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS900S0100000_16(this, 0));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV3$onUpdate$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684511tA) obj).LJIILIIL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 64));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV3$onUpdate$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684511tA) obj).LJI;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(props, this, 22));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV3$onUpdate$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684511tA) obj).LJIIIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new Function1<C19684211t7, Unit>() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV3$onUpdate$16
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:54:0x0123 A[PHI: r2
              0x0123: PHI (r2v10 java.lang.String) = (r2v8 java.lang.String), (r2v11 java.lang.String) binds: [B:53:0x0121, B:51:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C19684211t7 r19) {
                /*
                    Method dump skipped, instructions count: 450
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV3$onUpdate$16.invoke(java.lang.Object):java.lang.Object");
            }
        });
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV3$onUpdate$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684511tA) obj).LJIIJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS886S0100000_2(this, 9));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV3$onUpdateStyleAtmosphere$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684511tA) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 68));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV3$onUpdateStyleAtmosphere$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C19684511tA) obj).LIZIZ);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 69));
        sendIntent(C19672711rG.LIZ);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final void Kh(int i, final String str, View view) {
        if (view != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJIIZILJ(view, "top_pic", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("top_pic_source", Integer.valueOf(i))), new TrackRegisterStrategy() { // from class: X.0QXE
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 3;
                }

                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final Map<String, String> getShowExtraAttrs() {
                    String str2;
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("is_fullscreen", str);
                    if (this.p2) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    pairArr[1] = TuplesKt.to("is_first_show", str2);
                    Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                    this.p2 = false;
                    return mapMapOf;
                }
            }, false, 48);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AudienceGameDetailInfoWidgetV3(X.C19619511ig r5, X.C19626811jr r6, X.C19685411tJ r7, X.C19664911q0 r8) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV3.<init>(X.11ig, X.11jr, X.11tJ, X.11q0):void");
    }
}
