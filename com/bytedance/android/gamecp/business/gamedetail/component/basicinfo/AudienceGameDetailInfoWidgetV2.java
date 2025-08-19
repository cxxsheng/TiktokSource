package com.bytedance.android.gamecp.business.gamedetail.component.basicinfo;

import X.C0PLE;
import X.C0WPS;
import X.C11U6;
import X.C1627510sLS;
import X.C183P;
import X.C19617511iM;
import X.C19619511ig;
import X.C19626811jr;
import X.C19638211lh;
import X.C19650911nk;
import X.C19671011qz;
import X.C19672711rG;
import X.C19684411t9;
import X.C19685411tJ;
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
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV2;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.ui.FlowLayout;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.common.ui.RoundRectLayout;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class AudienceGameDetailInfoWidgetV2 extends BaseGameDetailWidget<C19684411t9> {
    public HSImageView A;
    public View B;
    public View C;
    public View D;
    public View E;
    public View F;
    public View G;
    public boolean H;
    public boolean H0;
    public final boolean I;

    /* renamed from: J, reason: collision with root package name */
    public ViewGroup f5402J;
    public ViewGroup K;
    public View L;
    public HSImageView M;
    public View N;

    /* renamed from: O, reason: collision with root package name */
    public View f5403O;
    public View P;
    public ImageView Q;
    public FrameLayout R;
    public View S;
    public float T;
    public float U;
    public final Integer V;
    public final Integer W;

    /* renamed from: X, reason: collision with root package name */
    public View f5404X;

    /* renamed from: Y, reason: collision with root package name */
    public View f5405Y;
    public final Function0<Unit> Z;
    public final C19619511ig n;
    public final C19626811jr o;
    public final C19617511iM p;
    public final boolean q;
    public final boolean r;
    public ConstraintLayout s;

    /* renamed from: t, reason: collision with root package name */
    public HSImageView f5406t;
    public TextView u;
    public FlowLayout v;
    public TextView w;
    public View x;
    public View y;
    public HSImageView z;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13cd;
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
        C19638211lh c19638211lhLIZJ2;
        C19650911nk c19650911nkLIZIZ2;
        ViewGroup.LayoutParams layoutParams;
        super.onMount();
        this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._377_res_0x7f0ac3bd);
        this.z = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._376_res_0x7f0ac3bc);
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._375_res_0x7f0ac3bb);
        this.f5404X = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._37__res_0x7f0ac3c3);
        this.f5405Y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._378_res_0x7f0ac3be);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._38e_res_0x7f0ac3c8);
        this.B = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS40S0100000_2(this, 93));
        }
        this.A = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._38a_res_0x7f0ac3c4);
        this.F = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._38b_res_0x7f0ac3c5);
        this.G = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._38c_res_0x7f0ac3c6);
        this.C = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._37__res_0x7f0ac3c0);
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._37__res_0x7f0ac3c1);
        this.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._37__res_0x7f0ac3c2);
        this.s = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.dpd);
        this.f5406t = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.m3h);
        this.u = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._2bg_res_0x7f0ab845);
        this.v = (FlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.iz0);
        this.w = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._2bh_res_0x7f0ab846);
        Integer numValueOf = null;
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.context).inflate(R.layout.__res_0x7f0d1362, (ViewGroup) null);
        this.K = viewGroup;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._370_res_0x7f0ac3b6);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.L = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup2 = this.K;
        if (viewGroup2 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._371_res_0x7f0ac3b7);
        } else {
            hSImageView = null;
        }
        this.M = hSImageView;
        ViewGroup viewGroup3 = this.K;
        if (viewGroup3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id._372_res_0x7f0ac3b8);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.N = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup4 = this.K;
        if (viewGroup4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id._373_res_0x7f0ac3b9);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.f5403O = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ViewGroup viewGroup5 = this.K;
        if (viewGroup5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id._374_res_0x7f0ac3ba);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        this.P = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        HSImageView hSImageView2 = this.z;
        if (hSImageView2 != null) {
            TimonTransmit.android_view_View_post(hSImageView2, new Runnable() { // from class: X.11tF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FrameLayout frameLayout;
                    C19638211lh c19638211lhLIZJ3;
                    C19650911nk c19650911nkLIZIZ3;
                    Integer numValueOf2;
                    AudienceGameDetailInfoWidgetV2 audienceGameDetailInfoWidgetV2 = this.a;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(audienceGameDetailInfoWidgetV2.contentView.getRootView(), R.id.ehu);
                    ViewGroup viewGroupLJFF = null;
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                        viewGroupLJFF = UtilityKotlinExtentionsKt.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
                    }
                    audienceGameDetailInfoWidgetV2.f5402J = viewGroupLJFF;
                    AudienceGameDetailInfoWidgetV2 audienceGameDetailInfoWidgetV22 = this.a;
                    if (audienceGameDetailInfoWidgetV22.r && audienceGameDetailInfoWidgetV22.f5402J != null) {
                        int iLIZIZ = C826900WPd.LIZIZ(44.0f);
                        audienceGameDetailInfoWidgetV22.U = C19545111Sc.LIZ() + iLIZIZ;
                        Intrinsics.checkNotNull(audienceGameDetailInfoWidgetV22.f5402J);
                        audienceGameDetailInfoWidgetV22.T = r0.getHeight() - audienceGameDetailInfoWidgetV22.U;
                        FrameLayout frameLayout2 = new FrameLayout(audienceGameDetailInfoWidgetV22.context);
                        audienceGameDetailInfoWidgetV22.R = frameLayout2;
                        frameLayout2.setY(audienceGameDetailInfoWidgetV22.T);
                        FrameLayout frameLayout3 = audienceGameDetailInfoWidgetV22.R;
                        Intrinsics.checkNotNull(frameLayout3);
                        frameLayout3.setPadding(0, iLIZIZ, 0, 0);
                        audienceGameDetailInfoWidgetV22.S = new View(audienceGameDetailInfoWidgetV22.context);
                        C19626811jr c19626811jr = audienceGameDetailInfoWidgetV22.o;
                        if (c19626811jr != null && (c19638211lhLIZJ3 = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ3 = c19638211lhLIZJ3.LIZIZ()) != null && (numValueOf2 = Integer.valueOf(c19650911nkLIZIZ3.LIZ(R.color.__res_0x7f060cab))) != null) {
                            View view = audienceGameDetailInfoWidgetV22.S;
                            if (view != null) {
                                view.setBackgroundColor(numValueOf2.intValue());
                            }
                        } else {
                            View view2 = audienceGameDetailInfoWidgetV22.S;
                            if (view2 != null) {
                                view2.setBackgroundColor(0);
                            }
                        }
                        Context context = audienceGameDetailInfoWidgetV22.context;
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        RoundRectLayout roundRectLayout = new RoundRectLayout(context);
                        float fLIZ = C826900WPd.LIZ(8.0f);
                        float fLIZ2 = C826900WPd.LIZ(8.0f);
                        roundRectLayout.b = fLIZ;
                        roundRectLayout.c = fLIZ2;
                        roundRectLayout.d = 0.0f;
                        roundRectLayout.e = 0.0f;
                        roundRectLayout.invalidate();
                        roundRectLayout.addView(audienceGameDetailInfoWidgetV22.S);
                        FrameLayout frameLayout4 = audienceGameDetailInfoWidgetV22.R;
                        if (frameLayout4 != null) {
                            frameLayout4.addView(roundRectLayout);
                        }
                        ViewGroup viewGroup6 = audienceGameDetailInfoWidgetV22.f5402J;
                        if (viewGroup6 != null) {
                            viewGroup6.addView(audienceGameDetailInfoWidgetV22.R, 0);
                        }
                        if (!audienceGameDetailInfoWidgetV22.q && (frameLayout = audienceGameDetailInfoWidgetV22.R) != null) {
                            frameLayout.setVisibility(8);
                        }
                        ImageView imageView = new ImageView(audienceGameDetailInfoWidgetV22.context);
                        audienceGameDetailInfoWidgetV22.Q = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        ImageView imageView2 = audienceGameDetailInfoWidgetV22.Q;
                        if (imageView2 != null) {
                            imageView2.setImageResource(R.drawable.__res_0x7f0821f7);
                        }
                    }
                }
            });
        }
        HSImageView hSImageView3 = this.z;
        if (hSImageView3 != null && (layoutParams = hSImageView3.getLayoutParams()) != null) {
            i = layoutParams.width;
        } else {
            i = -1;
        }
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(i, C826900WPd.LIZIZ(150.0f));
        ViewGroup viewGroup6 = this.K;
        if (viewGroup6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup6, layoutParams2);
        }
        Integer num = this.V;
        if (num != null && num.intValue() == 3) {
            Integer num2 = this.V;
            if (num2 != null && num2.intValue() == 3 && Build.VERSION.SDK_INT >= 29 && this.W != null) {
                HSImageView hSImageView4 = this.z;
                if (hSImageView4 != null) {
                    hSImageView4.setImageResource(R.drawable.__res_0x7f08217c);
                }
                HSImageView hSImageView5 = this.z;
                if (hSImageView5 != null) {
                    hSImageView5.setColorFilter(new BlendModeColorFilter(this.W.intValue(), BlendMode.COLOR));
                }
                HSImageView hSImageView6 = this.z;
                if (hSImageView6 != null) {
                    hSImageView6.setScaleType(ImageView.ScaleType.CENTER_CROP);
                }
                HSImageView hSImageView7 = this.A;
                if (hSImageView7 != null) {
                    hSImageView7.setImageResource(R.drawable.__res_0x7f08217d);
                }
                HSImageView hSImageView8 = this.A;
                if (hSImageView8 != null) {
                    hSImageView8.setColorFilter(new BlendModeColorFilter(this.W.intValue(), BlendMode.COLOR));
                }
                HSImageView hSImageView9 = this.A;
                if (hSImageView9 != null) {
                    hSImageView9.setScaleType(ImageView.ScaleType.CENTER_CROP);
                }
                HSImageView hSImageView10 = this.M;
                if (hSImageView10 != null) {
                    hSImageView10.setImageResource(R.drawable.__res_0x7f08217c);
                }
                HSImageView hSImageView11 = this.M;
                if (hSImageView11 != null) {
                    hSImageView11.setColorFilter(new BlendModeColorFilter(this.W.intValue(), BlendMode.COLOR));
                }
                HSImageView hSImageView12 = this.M;
                if (hSImageView12 != null) {
                    hSImageView12.setScaleType(ImageView.ScaleType.CENTER_CROP);
                }
            }
        } else {
            C19626811jr c19626811jr = this.o;
            if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ = c19638211lhLIZJ.LIZIZ()) != null && (gameImageBundlerLIZIZ = c19650911nkLIZIZ.LIZIZ()) != null) {
                HSImageView hSImageView13 = this.z;
                if (hSImageView13 != null) {
                    C11U6.LIZ(hSImageView13, gameImageBundlerLIZIZ, null, gameImageBundlerLIZIZ.getThumbImageUrl());
                }
                HSImageView hSImageView14 = this.A;
                if (hSImageView14 != null) {
                    C11U6.LIZ(hSImageView14, gameImageBundlerLIZIZ, null, gameImageBundlerLIZIZ.getThumbImageUrl());
                }
                HSImageView hSImageView15 = this.M;
                if (hSImageView15 != null) {
                    C11U6.LIZ(hSImageView15, gameImageBundlerLIZIZ, null, gameImageBundlerLIZIZ.getThumbImageUrl());
                }
            }
        }
        if (!this.r) {
            ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-1, C826900WPd.LIZIZ(44.0f));
            View view = this.B;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
            }
            View view2 = this.y;
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view2);
            }
            View view3 = this.C;
            if (view3 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view3);
            }
            View view4 = this.G;
            if (view4 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view4);
            }
        }
        C19626811jr c19626811jr2 = this.o;
        if (c19626811jr2 != null && (c19638211lhLIZJ2 = c19626811jr2.LIZJ()) != null && (c19650911nkLIZIZ2 = c19638211lhLIZJ2.LIZIZ()) != null) {
            numValueOf = Integer.valueOf(c19650911nkLIZIZ2.LIZ(R.color.__res_0x7f060cab));
        }
        int i2 = 1;
        boolean z = false;
        if (numValueOf != null) {
            if (this.r) {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{numValueOf.intValue(), C826900WPd.LIZJ(R.color.transparent)});
                gradientDrawable.setGradientType(0);
                View view5 = this.D;
                if (view5 != null) {
                    view5.setBackground(gradientDrawable);
                }
                View view6 = this.f5403O;
                if (view6 != null) {
                    view6.setBackground(gradientDrawable);
                }
                GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{C0PLE.LIZ(0.3f, numValueOf.intValue()), C826900WPd.LIZJ(R.color.transparent)});
                gradientDrawable2.setGradientType(0);
                View view7 = this.E;
                if (view7 != null) {
                    view7.setBackground(gradientDrawable2);
                }
                View view8 = this.P;
                if (view8 != null) {
                    view8.setBackground(gradientDrawable2);
                }
                GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{numValueOf.intValue(), C0PLE.LIZ(0.4f, numValueOf.intValue())});
                gradientDrawable3.setGradientType(0);
                View view9 = this.F;
                if (view9 != null) {
                    view9.setBackground(gradientDrawable3);
                }
            }
            HSImageView hSImageView16 = this.z;
            if (hSImageView16 != null) {
                hSImageView16.setBackgroundColor(numValueOf.intValue());
            }
            View view10 = this.x;
            if (view10 != null) {
                view10.setBackgroundColor(numValueOf.intValue());
            }
            HSImageView hSImageView17 = this.A;
            if (hSImageView17 != null) {
                hSImageView17.setBackgroundColor(numValueOf.intValue());
            }
            HSImageView hSImageView18 = this.M;
            if (hSImageView18 != null) {
                hSImageView18.setBackgroundColor(numValueOf.intValue());
            }
            View view11 = this.L;
            if (view11 != null) {
                view11.setBackgroundColor(numValueOf.intValue());
            }
            View view12 = this.G;
            if (view12 != null) {
                view12.setBackgroundColor(numValueOf.intValue());
            }
            Integer num3 = this.V;
            if (num3 != null && num3.intValue() == 2) {
                float[] fArrLIZIZ = C19671011qz.LIZIZ(numValueOf.intValue());
                Intrinsics.checkNotNullExpressionValue(fArrLIZIZ, "colorInt2HSB(...)");
                float f = fArrLIZIZ[0];
                int iLIZ = C19671011qz.LIZ(f, 0.5f, 0.35f);
                int iLIZ2 = C19671011qz.LIZ(f, 0.6f, 0.46f);
                GradientDrawable gradientDrawable4 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{iLIZ, iLIZ2});
                gradientDrawable4.setGradientType(0);
                View view13 = this.f5404X;
                if (view13 != null) {
                    view13.setBackground(gradientDrawable4);
                }
                View view14 = this.f5404X;
                if (view14 != null) {
                    UtilityKotlinExtentionsKt.LJIIJ(view14);
                }
                View view15 = this.f5405Y;
                if (view15 != null) {
                    view15.setBackgroundColor(iLIZ2);
                }
                View view16 = this.x;
                if (view16 != null) {
                    view16.setBackgroundColor(iLIZ2);
                }
                HSImageView hSImageView19 = this.z;
                if (hSImageView19 != null) {
                    hSImageView19.setBackgroundColor(iLIZ2);
                }
            }
        }
        C19619511ig c19619511ig = this.n;
        if (c19619511ig != null && c19619511ig.LIZJ() && this.q) {
            z = true;
        }
        Kh(z);
        if (!this.q) {
            View view17 = this.B;
            if (view17 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view17);
            }
            View view18 = this.y;
            if (view18 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view18);
            }
            View view19 = this.x;
            if (view19 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view19);
            }
            View view20 = this.C;
            if (view20 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view20);
            }
        }
        if (this.r) {
            i2 = 2;
        }
        ConstraintLayout constraintLayout = this.s;
        if (constraintLayout != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJIIZILJ(constraintLayout, "top_pic", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("top_pic_source", Integer.valueOf(i2))), new TrackRegisterStrategy() { // from class: X.05mT
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 1;
                }

                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final Map<String, String> getShowExtraAttrs() {
                    String str;
                    if (this.LIZ.H) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_fullscreen", str));
                }
            }, false, 48);
        }
    }

    public final void Kh(boolean z) {
        if (!this.r) {
            if (z) {
                View view = this.x;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJIIJ(view);
                }
            } else {
                View view2 = this.x;
                if (view2 != null) {
                    UtilityKotlinExtentionsKt.LJIIIIZZ(view2);
                }
            }
            Integer num = this.V;
            if (num != null && num.intValue() == 2) {
                if (z) {
                    View view3 = this.f5405Y;
                    if (view3 != null) {
                        UtilityKotlinExtentionsKt.LJIIJ(view3);
                        return;
                    }
                    return;
                }
                View view4 = this.f5405Y;
                if (view4 == null) {
                    return;
                }
                UtilityKotlinExtentionsKt.LJIIIIZZ(view4);
                return;
            }
            return;
        }
        View view5 = this.G;
        if (view5 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(view5);
        }
        View view6 = this.y;
        if (view6 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(view6);
        }
        View view7 = this.C;
        if (view7 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(view7);
        }
        if (z) {
            View view8 = this.G;
            if (view8 != null) {
                view8.setAlpha(0.0f);
            }
            View view9 = this.C;
            if (view9 != null) {
                view9.setAlpha(1.0f);
            }
            HSImageView hSImageView = this.z;
            if (hSImageView != null) {
                hSImageView.setAlpha(1.0f);
                return;
            }
            return;
        }
        View view10 = this.G;
        if (view10 != null) {
            view10.setAlpha(1.0f);
        }
        HSImageView hSImageView2 = this.z;
        if (hSImageView2 != null) {
            hSImageView2.setAlpha(0.0f);
        }
        View view11 = this.C;
        if (view11 == null) {
            return;
        }
        view11.setAlpha(0.0f);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19684411t9 props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        if (props.LJIIL != null) {
            k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV2$onUpdate$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19684411t9) obj).LJIIL;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 61));
        } else if (!TextUtils.isEmpty(props.LJIIJJI)) {
            k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV2$onUpdate$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19684411t9) obj).LJIIJJI;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS913S0100000_29(this, 14));
        }
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV2$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684411t9) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS886S0100000_2(this, 8));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV2$onUpdate$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684411t9) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS913S0100000_29(this, 15));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV2$onUpdate$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684411t9) obj).LJI;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(props, this, 20));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV2$onUpdate$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684411t9) obj).LJIIIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(props, this, 21));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV2$onUpdate$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684411t9) obj).LJIIJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS886S0100000_2(this, 7));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV2$onUpdateStyleAtmosphere$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684411t9) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 62));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV2$onUpdateStyleAtmosphere$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C19684411t9) obj).LIZIZ);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 63));
        sendIntent(C19672711rG.LIZ);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceGameDetailInfoWidgetV2(C19619511ig c19619511ig, C19626811jr c19626811jr, C19685411tJ uiStyle) {
        boolean z;
        boolean z2;
        Integer numValueOf;
        C19638211lh c19638211lhLIZJ;
        C19650911nk c19650911nkLIZIZ;
        C19638211lh c19638211lhLIZJ2;
        C19650911nk c19650911nkLIZIZ2;
        C19638211lh c19638211lhLIZJ3;
        C19650911nk c19650911nkLIZIZ3;
        super(null, null, null, 4);
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        Integer numValueOf2 = null;
        this.n = c19619511ig;
        this.o = c19626811jr;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19617511iM.class);
        this.p = (C19617511iM) (c1627510sLSLJFF instanceof C19617511iM ? c1627510sLSLJFF : null);
        this.q = !C0WPS.LIZ();
        if (c19626811jr != null && (c19638211lhLIZJ3 = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ3 = c19638211lhLIZJ3.LIZIZ()) != null && c19650911nkLIZIZ3.LJ()) {
            z = true;
        } else {
            z = false;
        }
        this.r = z;
        if (c19619511ig != null && c19619511ig.LIZJ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.H = z2;
        this.I = c19619511ig != null && c19619511ig.LIZLLL();
        if (c19626811jr != null && (c19638211lhLIZJ2 = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ2 = c19638211lhLIZJ2.LIZIZ()) != null) {
            numValueOf = Integer.valueOf(c19650911nkLIZIZ2.LIZJ());
        } else {
            numValueOf = null;
        }
        this.V = numValueOf;
        if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ = c19638211lhLIZJ.LIZIZ()) != null) {
            numValueOf2 = Integer.valueOf(c19650911nkLIZIZ.LIZ(R.color.__res_0x7f060cab));
        }
        this.W = numValueOf2;
        this.Z = AFLambdaS337S0000000_39.get$arr$(56);
    }
}
