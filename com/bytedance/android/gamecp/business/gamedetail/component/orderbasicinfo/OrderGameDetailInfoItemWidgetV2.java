package com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo;

import X.C0PLE;
import X.C0WPS;
import X.C11U6;
import X.C19619511ig;
import X.C19626811jr;
import X.C19634211l3;
import X.C19638211lh;
import X.C19650911nk;
import X.C19671011qz;
import X.C19672711rG;
import X.C19684711tC;
import X.C19685511tK;
import X.C826900WPd;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidgetV2;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.ui.FlowLayout;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.common.ui.RoundRectLayout;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class OrderGameDetailInfoItemWidgetV2 extends BaseGameDetailWidget<C19684711tC> {
    public View A;
    public View B;
    public View C;
    public boolean D;
    public final boolean E;
    public ViewGroup F;
    public ViewGroup G;
    public View H;
    public HSImageView I;

    /* renamed from: J, reason: collision with root package name */
    public View f5448J;
    public View K;
    public View L;
    public ImageView M;
    public FrameLayout N;

    /* renamed from: O, reason: collision with root package name */
    public View f5449O;
    public float P;
    public float Q;
    public final Integer R;
    public final Integer S;
    public View T;
    public View U;
    public final Function0<Unit> V;
    public boolean W;
    public final C19626811jr n;
    public TextView o;
    public FlowLayout p;
    public View q;
    public final boolean r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public View f5450t;
    public View u;
    public HSImageView v;
    public HSImageView w;
    public View x;
    public View y;
    public View z;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d135f;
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
        int i;
        C19638211lh c19638211lhLIZJ;
        C19650911nk c19650911nkLIZIZ;
        GameImageBundler gameImageBundlerLIZIZ;
        Integer numValueOf;
        C19638211lh c19638211lhLIZJ2;
        C19650911nk c19650911nkLIZIZ2;
        C19638211lh c19638211lhLIZJ3;
        C19650911nk c19650911nkLIZIZ3;
        GameImageBundler gameImageBundlerLIZIZ2;
        ViewGroup.LayoutParams layoutParams;
        super.onMount();
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._2bh_res_0x7f0ab846);
        this.p = (FlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.zz5);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.dpd);
        this.f5450t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._377_res_0x7f0ac3bd);
        this.v = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._376_res_0x7f0ac3bc);
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._375_res_0x7f0ac3bb);
        this.T = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._37__res_0x7f0ac3c3);
        this.U = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._378_res_0x7f0ac3be);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._38e_res_0x7f0ac3c8);
        this.x = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS40S0100000_2(this, 97));
        }
        this.w = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._38a_res_0x7f0ac3c4);
        this.B = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._38b_res_0x7f0ac3c5);
        this.C = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._38c_res_0x7f0ac3c6);
        this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._37__res_0x7f0ac3c0);
        this.z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._37__res_0x7f0ac3c1);
        this.A = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._37__res_0x7f0ac3c2);
        String str = null;
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.context).inflate(R.layout.__res_0x7f0d1362, (ViewGroup) null);
        this.G = viewGroup;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._370_res_0x7f0ac3b6);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.H = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup2 = this.G;
        if (viewGroup2 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._371_res_0x7f0ac3b7);
        } else {
            hSImageView = null;
        }
        this.I = hSImageView;
        ViewGroup viewGroup3 = this.G;
        if (viewGroup3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id._372_res_0x7f0ac3b8);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.f5448J = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup4 = this.G;
        if (viewGroup4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id._373_res_0x7f0ac3b9);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.K = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ViewGroup viewGroup5 = this.G;
        if (viewGroup5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id._374_res_0x7f0ac3ba);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        this.L = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        HSImageView hSImageView2 = this.v;
        if (hSImageView2 != null) {
            TimonTransmit.android_view_View_post(hSImageView2, new Runnable() { // from class: X.11tG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FrameLayout frameLayout;
                    C19638211lh c19638211lhLIZJ4;
                    C19650911nk c19650911nkLIZIZ4;
                    Integer numValueOf2;
                    OrderGameDetailInfoItemWidgetV2 orderGameDetailInfoItemWidgetV2 = this.a;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(orderGameDetailInfoItemWidgetV2.contentView.getRootView(), R.id.ehu);
                    ViewGroup viewGroupLJFF = null;
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                        viewGroupLJFF = UtilityKotlinExtentionsKt.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
                    }
                    orderGameDetailInfoItemWidgetV2.F = viewGroupLJFF;
                    OrderGameDetailInfoItemWidgetV2 orderGameDetailInfoItemWidgetV22 = this.a;
                    if (orderGameDetailInfoItemWidgetV22.s && orderGameDetailInfoItemWidgetV22.F != null) {
                        int iLIZIZ = C826900WPd.LIZIZ(44.0f);
                        orderGameDetailInfoItemWidgetV22.Q = C19545111Sc.LIZ() + iLIZIZ;
                        Intrinsics.checkNotNull(orderGameDetailInfoItemWidgetV22.F);
                        orderGameDetailInfoItemWidgetV22.P = r0.getHeight() - orderGameDetailInfoItemWidgetV22.Q;
                        FrameLayout frameLayout2 = new FrameLayout(orderGameDetailInfoItemWidgetV22.context);
                        orderGameDetailInfoItemWidgetV22.N = frameLayout2;
                        frameLayout2.setY(orderGameDetailInfoItemWidgetV22.P);
                        FrameLayout frameLayout3 = orderGameDetailInfoItemWidgetV22.N;
                        Intrinsics.checkNotNull(frameLayout3);
                        frameLayout3.setPadding(0, iLIZIZ, 0, 0);
                        orderGameDetailInfoItemWidgetV22.f5449O = new View(orderGameDetailInfoItemWidgetV22.context);
                        C19626811jr c19626811jr = orderGameDetailInfoItemWidgetV22.n;
                        if (c19626811jr != null && (c19638211lhLIZJ4 = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ4 = c19638211lhLIZJ4.LIZIZ()) != null && (numValueOf2 = Integer.valueOf(c19650911nkLIZIZ4.LIZ(R.color.__res_0x7f060cab))) != null) {
                            View view = orderGameDetailInfoItemWidgetV22.f5449O;
                            if (view != null) {
                                view.setBackgroundColor(numValueOf2.intValue());
                            }
                        } else {
                            View view2 = orderGameDetailInfoItemWidgetV22.f5449O;
                            if (view2 != null) {
                                view2.setBackgroundColor(0);
                            }
                        }
                        Context context = orderGameDetailInfoItemWidgetV22.context;
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        RoundRectLayout roundRectLayout = new RoundRectLayout(context);
                        float fLIZ = C826900WPd.LIZ(8.0f);
                        float fLIZ2 = C826900WPd.LIZ(8.0f);
                        roundRectLayout.b = fLIZ;
                        roundRectLayout.c = fLIZ2;
                        roundRectLayout.d = 0.0f;
                        roundRectLayout.e = 0.0f;
                        roundRectLayout.invalidate();
                        roundRectLayout.addView(orderGameDetailInfoItemWidgetV22.f5449O);
                        FrameLayout frameLayout4 = orderGameDetailInfoItemWidgetV22.N;
                        if (frameLayout4 != null) {
                            frameLayout4.addView(roundRectLayout);
                        }
                        ViewGroup viewGroup6 = orderGameDetailInfoItemWidgetV22.F;
                        if (viewGroup6 != null) {
                            viewGroup6.addView(orderGameDetailInfoItemWidgetV22.N, 0);
                        }
                        if (!orderGameDetailInfoItemWidgetV22.r && (frameLayout = orderGameDetailInfoItemWidgetV22.N) != null) {
                            frameLayout.setVisibility(8);
                        }
                        ImageView imageView = new ImageView(orderGameDetailInfoItemWidgetV22.context);
                        orderGameDetailInfoItemWidgetV22.M = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        ImageView imageView2 = orderGameDetailInfoItemWidgetV22.M;
                        if (imageView2 != null) {
                            imageView2.setImageResource(R.drawable.__res_0x7f0821f7);
                        }
                    }
                }
            });
        }
        HSImageView hSImageView3 = this.v;
        if (hSImageView3 != null && (layoutParams = hSImageView3.getLayoutParams()) != null) {
            i = layoutParams.width;
        } else {
            i = -1;
        }
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(i, C826900WPd.LIZIZ(150.0f));
        ViewGroup viewGroup6 = this.G;
        if (viewGroup6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup6, layoutParams2);
        }
        C19626811jr c19626811jr = this.n;
        if (c19626811jr != null && (c19638211lhLIZJ3 = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ3 = c19638211lhLIZJ3.LIZIZ()) != null && (gameImageBundlerLIZIZ2 = c19650911nkLIZIZ3.LIZIZ()) != null) {
            HSImageView hSImageView4 = this.v;
            if (hSImageView4 != null) {
                C11U6.LIZ(hSImageView4, gameImageBundlerLIZIZ2, null, gameImageBundlerLIZIZ2.getThumbImageUrl());
            }
            HSImageView hSImageView5 = this.w;
            if (hSImageView5 != null) {
                C11U6.LIZ(hSImageView5, gameImageBundlerLIZIZ2, null, gameImageBundlerLIZIZ2.getThumbImageUrl());
            }
            HSImageView hSImageView6 = this.I;
            if (hSImageView6 != null) {
                C11U6.LIZ(hSImageView6, gameImageBundlerLIZIZ2, null, gameImageBundlerLIZIZ2.getThumbImageUrl());
            }
        }
        Integer num = this.R;
        if (num != null && num.intValue() == 3) {
            Integer num2 = this.R;
            if (num2 != null && num2.intValue() == 3 && Build.VERSION.SDK_INT >= 29 && this.S != null) {
                HSImageView hSImageView7 = this.v;
                if (hSImageView7 != null) {
                    hSImageView7.setImageResource(R.drawable.__res_0x7f08217c);
                }
                HSImageView hSImageView8 = this.v;
                if (hSImageView8 != null) {
                    hSImageView8.setColorFilter(new BlendModeColorFilter(this.S.intValue(), BlendMode.COLOR));
                }
                HSImageView hSImageView9 = this.v;
                if (hSImageView9 != null) {
                    hSImageView9.setScaleType(ImageView.ScaleType.CENTER_CROP);
                }
                HSImageView hSImageView10 = this.w;
                if (hSImageView10 != null) {
                    hSImageView10.setImageResource(R.drawable.__res_0x7f08217d);
                }
                HSImageView hSImageView11 = this.w;
                if (hSImageView11 != null) {
                    hSImageView11.setColorFilter(new BlendModeColorFilter(this.S.intValue(), BlendMode.COLOR));
                }
                HSImageView hSImageView12 = this.w;
                if (hSImageView12 != null) {
                    hSImageView12.setScaleType(ImageView.ScaleType.CENTER_CROP);
                }
                HSImageView hSImageView13 = this.I;
                if (hSImageView13 != null) {
                    hSImageView13.setImageResource(R.drawable.__res_0x7f08217c);
                }
                HSImageView hSImageView14 = this.I;
                if (hSImageView14 != null) {
                    hSImageView14.setColorFilter(new BlendModeColorFilter(this.S.intValue(), BlendMode.COLOR));
                }
                HSImageView hSImageView15 = this.I;
                if (hSImageView15 != null) {
                    hSImageView15.setScaleType(ImageView.ScaleType.CENTER_CROP);
                }
            }
        } else {
            C19626811jr c19626811jr2 = this.n;
            if (c19626811jr2 != null && (c19638211lhLIZJ = c19626811jr2.LIZJ()) != null && (c19650911nkLIZIZ = c19638211lhLIZJ.LIZIZ()) != null && (gameImageBundlerLIZIZ = c19650911nkLIZIZ.LIZIZ()) != null) {
                HSImageView hSImageView16 = this.v;
                if (hSImageView16 != null) {
                    C11U6.LIZ(hSImageView16, gameImageBundlerLIZIZ, null, gameImageBundlerLIZIZ.getThumbImageUrl());
                }
                HSImageView hSImageView17 = this.w;
                if (hSImageView17 != null) {
                    C11U6.LIZ(hSImageView17, gameImageBundlerLIZIZ, null, gameImageBundlerLIZIZ.getThumbImageUrl());
                }
                HSImageView hSImageView18 = this.I;
                if (hSImageView18 != null) {
                    C11U6.LIZ(hSImageView18, gameImageBundlerLIZIZ, null, gameImageBundlerLIZIZ.getThumbImageUrl());
                }
            }
        }
        if (!this.s) {
            ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-1, C826900WPd.LIZIZ(44.0f));
            View view = this.x;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
            }
            View view2 = this.f5450t;
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view2);
            }
            View view3 = this.y;
            if (view3 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view3);
            }
            View view4 = this.C;
            if (view4 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view4);
            }
        }
        C19626811jr c19626811jr3 = this.n;
        if (c19626811jr3 != null && (c19638211lhLIZJ2 = c19626811jr3.LIZJ()) != null && (c19650911nkLIZIZ2 = c19638211lhLIZJ2.LIZIZ()) != null) {
            numValueOf = Integer.valueOf(c19650911nkLIZIZ2.LIZ(R.color.__res_0x7f060cab));
        } else {
            numValueOf = null;
        }
        int i2 = 1;
        boolean z = false;
        if (numValueOf != null) {
            if (this.s) {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{numValueOf.intValue(), C826900WPd.LIZJ(R.color.transparent)});
                gradientDrawable.setGradientType(0);
                View view5 = this.z;
                if (view5 != null) {
                    view5.setBackground(gradientDrawable);
                }
                View view6 = this.K;
                if (view6 != null) {
                    view6.setBackground(gradientDrawable);
                }
                GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{C0PLE.LIZ(0.3f, numValueOf.intValue()), C826900WPd.LIZJ(R.color.transparent)});
                gradientDrawable2.setGradientType(0);
                View view7 = this.A;
                if (view7 != null) {
                    view7.setBackground(gradientDrawable2);
                }
                View view8 = this.L;
                if (view8 != null) {
                    view8.setBackground(gradientDrawable2);
                }
                GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{numValueOf.intValue(), C0PLE.LIZ(0.4f, numValueOf.intValue())});
                gradientDrawable3.setGradientType(0);
                View view9 = this.B;
                if (view9 != null) {
                    view9.setBackground(gradientDrawable3);
                }
            }
            HSImageView hSImageView19 = this.v;
            if (hSImageView19 != null) {
                hSImageView19.setBackgroundColor(numValueOf.intValue());
            }
            View view10 = this.u;
            if (view10 != null) {
                view10.setBackgroundColor(numValueOf.intValue());
            }
            HSImageView hSImageView20 = this.w;
            if (hSImageView20 != null) {
                hSImageView20.setBackgroundColor(numValueOf.intValue());
            }
            HSImageView hSImageView21 = this.I;
            if (hSImageView21 != null) {
                hSImageView21.setBackgroundColor(numValueOf.intValue());
            }
            View view11 = this.H;
            if (view11 != null) {
                view11.setBackgroundColor(numValueOf.intValue());
            }
            View view12 = this.C;
            if (view12 != null) {
                view12.setBackgroundColor(numValueOf.intValue());
            }
            Integer num3 = this.R;
            if (num3 != null && num3.intValue() == 2) {
                float[] fArrLIZIZ = C19671011qz.LIZIZ(numValueOf.intValue());
                Intrinsics.checkNotNullExpressionValue(fArrLIZIZ, "colorInt2HSB(...)");
                float f = fArrLIZIZ[0];
                int iLIZ = C19671011qz.LIZ(f, 0.5f, 0.35f);
                int iLIZ2 = C19671011qz.LIZ(f, 0.6f, 0.46f);
                GradientDrawable gradientDrawable4 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{iLIZ, iLIZ2});
                gradientDrawable4.setGradientType(0);
                View view13 = this.T;
                if (view13 != null) {
                    view13.setBackground(gradientDrawable4);
                }
                View view14 = this.T;
                if (view14 != null) {
                    UtilityKotlinExtentionsKt.LJIIJ(view14);
                }
                View view15 = this.U;
                if (view15 != null) {
                    view15.setBackgroundColor(iLIZ2);
                }
                View view16 = this.U;
                if (view16 != null) {
                    view16.setBackgroundColor(iLIZ2);
                }
                View view17 = this.u;
                if (view17 != null) {
                    view17.setBackgroundColor(iLIZ2);
                }
                HSImageView hSImageView22 = this.v;
                if (hSImageView22 != null) {
                    hSImageView22.setBackgroundColor(iLIZ2);
                }
            }
        }
        C19619511ig c19619511ig = (C19619511ig) useConstant(C19634211l3.LIZIZ);
        if (c19619511ig != null) {
            str = c19619511ig.LJJ;
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION) && this.r) {
            z = true;
        }
        Kh(z);
        if (!this.r) {
            View view18 = this.x;
            if (view18 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view18);
            }
            View view19 = this.f5450t;
            if (view19 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view19);
            }
            View view20 = this.u;
            if (view20 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view20);
            }
            View view21 = this.y;
            if (view21 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view21);
            }
        }
        if (this.s) {
            i2 = 2;
        }
        View view22 = this.q;
        if (view22 != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJIIZILJ(view22, "top_pic", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("top_pic_source", Integer.valueOf(i2))), new TrackRegisterStrategy() { // from class: X.05mU
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 1;
                }

                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final Map<String, String> getShowExtraAttrs() {
                    String str2;
                    if (this.LIZ.D) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_fullscreen", str2));
                }
            }, false, 48);
        }
    }

    public final void Kh(boolean z) {
        if (!this.s) {
            if (z) {
                View view = this.u;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJIIJ(view);
                }
            } else {
                View view2 = this.u;
                if (view2 != null) {
                    UtilityKotlinExtentionsKt.LJIIIIZZ(view2);
                }
            }
            Integer num = this.R;
            if (num != null && num.intValue() == 2) {
                if (z) {
                    View view3 = this.U;
                    if (view3 != null) {
                        UtilityKotlinExtentionsKt.LJIIJ(view3);
                        return;
                    }
                    return;
                }
                View view4 = this.U;
                if (view4 == null) {
                    return;
                }
                UtilityKotlinExtentionsKt.LJIIIIZZ(view4);
                return;
            }
            return;
        }
        View view5 = this.C;
        if (view5 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(view5);
        }
        View view6 = this.f5450t;
        if (view6 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(view6);
        }
        View view7 = this.y;
        if (view7 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(view7);
        }
        if (z) {
            View view8 = this.C;
            if (view8 != null) {
                view8.setAlpha(0.0f);
            }
            HSImageView hSImageView = this.v;
            if (hSImageView != null) {
                hSImageView.setAlpha(1.0f);
            }
            View view9 = this.y;
            if (view9 != null) {
                view9.setAlpha(1.0f);
                return;
            }
            return;
        }
        View view10 = this.C;
        if (view10 != null) {
            view10.setAlpha(1.0f);
        }
        HSImageView hSImageView2 = this.v;
        if (hSImageView2 != null) {
            hSImageView2.setAlpha(0.0f);
        }
        View view11 = this.y;
        if (view11 == null) {
            return;
        }
        view11.setAlpha(0.0f);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19684711tC props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidgetV2$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684711tC) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS886S0100000_2(this, 12));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidgetV2$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684711tC) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS886S0100000_2(this, 13));
        if (props.LJII != null) {
            k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidgetV2$onUpdate$5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19684711tC) obj).LJII;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 192));
        } else if (!TextUtils.isEmpty(props.LJI)) {
            k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidgetV2$onUpdate$7
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19684711tC) obj).LJI;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS913S0100000_29(this, 18));
        }
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidgetV2$onUpdate$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684711tC) obj).LJFF;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 189));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidgetV2$onUpdate$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684711tC) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, BuildConfig.VERSION_CODE));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidgetV2$onUpdate$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C19684711tC) obj).LIZIZ);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 191));
        sendIntent(C19672711rG.LIZ);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderGameDetailInfoItemWidgetV2(C19685511tK uiStyle, C19619511ig c19619511ig, C19626811jr c19626811jr, Function1<? super RecyclerViewItemWidget<C19684711tC>, ? extends Object> function1) {
        boolean z;
        boolean z2;
        Integer numValueOf;
        C19638211lh c19638211lhLIZJ;
        C19650911nk c19650911nkLIZIZ;
        C19638211lh c19638211lhLIZJ2;
        C19650911nk c19650911nkLIZIZ2;
        C19638211lh c19638211lhLIZJ3;
        C19650911nk c19650911nkLIZIZ3;
        super(null, function1, null, 4);
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        Integer numValueOf2 = null;
        this.n = c19626811jr;
        this.r = !C0WPS.LIZ();
        if (c19626811jr != null && (c19638211lhLIZJ3 = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ3 = c19638211lhLIZJ3.LIZIZ()) != null && c19650911nkLIZIZ3.LJ()) {
            z = true;
        } else {
            z = false;
        }
        this.s = z;
        if (c19619511ig != null && c19619511ig.LIZJ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.D = z2;
        this.E = c19619511ig != null && c19619511ig.LIZLLL();
        if (c19626811jr != null && (c19638211lhLIZJ2 = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ2 = c19638211lhLIZJ2.LIZIZ()) != null) {
            numValueOf = Integer.valueOf(c19650911nkLIZIZ2.LIZJ());
        } else {
            numValueOf = null;
        }
        this.R = numValueOf;
        if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ = c19638211lhLIZJ.LIZIZ()) != null) {
            numValueOf2 = Integer.valueOf(c19650911nkLIZIZ.LIZ(R.color.__res_0x7f060cab));
        }
        this.S = numValueOf2;
        this.V = AFLambdaS337S0000000_39.get$arr$(103);
    }
}
