package com.bytedance.android.gamecp.business.gamedetail.component.basicinfo;

import X.C0WPS;
import X.C19619511ig;
import X.C19626811jr;
import X.C19638211lh;
import X.C19650911nk;
import X.C19670511qu;
import X.C19672711rG;
import X.C19682511sq;
import X.C19685411tJ;
import X.C2199608cp;
import X.C826900WPd;
import Y.ACListenerS40S0100000_2;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.GameDetailDescListView;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.ui.FlowLayout;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class AudienceGameDetailInfoWidgetV4 extends BaseGameDetailWidget<C19682511sq> {
    public HSImageView A;
    public HSImageView B;
    public View C;
    public final Lazy D;
    public TextView E;
    public final Lazy F;
    public View G;
    public FlowLayout H;
    public TextView I;

    /* renamed from: J, reason: collision with root package name */
    public GameDetailDescListView f5412J;
    public final Lazy K;
    public final Lazy L;
    public View M;
    public TextView N;

    /* renamed from: O, reason: collision with root package name */
    public TextView f5413O;
    public TextView P;
    public final boolean Q;
    public boolean R;
    public float S;
    public float T;
    public boolean U;
    public View V;
    public View W;
    public final C19619511ig n;
    public final String o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public View f5414t;
    public View u;
    public HSImageView v;
    public final Lazy w;
    public TextView x;
    public final Lazy y;
    public View z;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13cf;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        Drawable drawableMutate;
        GradientDrawable gradientDrawable;
        Drawable background;
        super.onMount();
        GameCPLogger.LIZJ(this.o, "Game_Head onMount");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jut);
        this.f5414t = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (this.q && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            C19670511qu.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, C826900WPd.LIZIZ(44.0f) + ((Number) this.s.getValue()).intValue());
        }
        View view = this.f5414t;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 92));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.juu);
        this.u = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJIIZILJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "top_pic", MapsKt__MapsKt.emptyMap(), null, false, 56);
        }
        this.v = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ju6);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ju8);
        this.x = textView;
        if (textView != null) {
            C2199608cp.LIZ(LivePhotoEditExperiments.DEFAULT, textView);
        }
        this.z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvh);
        this.A = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvj);
        this.B = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvi);
        this.C = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ju_);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ju__res_0x7f0a4324);
        this.E = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ju__res_0x7f0a4325);
        this.G = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ju__res_0x7f0a4322);
        FlowLayout flowLayout = (FlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvk);
        this.H = flowLayout;
        if (flowLayout != null) {
            flowLayout.setSingleLineLimitChildNumber(true);
        }
        FlowLayout flowLayout2 = this.H;
        if (flowLayout2 != null) {
            flowLayout2.setSingleLine(true);
        }
        this.I = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.juw);
        this.f5412J = (GameDetailDescListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jux);
        this.M = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvf);
        this.N = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jve);
        this.f5413O = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvg);
        this.P = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.juv);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        if (this.r) {
            TextView textView2 = this.x;
            if (textView2 != null) {
                textView2.setTextColor(-1);
            }
            TextView textView3 = this.E;
            if (textView3 != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5FFFFFF"));
            }
            View view2 = this.G;
            if (view2 != null) {
                view2.setBackgroundResource(R.drawable.__res_0x7f082252);
            }
            View view3 = this.C;
            if (view3 != null && (background = view3.getBackground()) != null) {
                drawableMutate = background.mutate();
            } else {
                drawableMutate = null;
            }
            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"));
            }
            TextView textView4 = this.I;
            if (textView4 != null) {
                textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5FFFFFF"));
            }
        }
        View view4 = this.contentView;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.ju5);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.V = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view5 = this.contentView;
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ju4);
        }
        this.W = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (this.r) {
            i = 2;
        } else {
            i = 1;
        }
        Jh(i, "0", this.V);
        Jh(i, ProfileManager.VERSION, this.W);
        if (this.Q) {
            FlowLayout flowLayout3 = this.H;
            if (flowLayout3 != null) {
                C19670511qu.LJII(0, flowLayout3);
            }
            FlowLayout flowLayout4 = this.H;
            if (flowLayout4 != null) {
                C19670511qu.LJ(flowLayout4, 0);
            }
            TextView textView5 = this.I;
            if (textView5 != null) {
                C19670511qu.LJII(UtilityKotlinExtentionsKt.LIZJ(1), textView5);
            }
            TextView textView6 = this.I;
            if (textView6 != null) {
                C19670511qu.LJ(textView6, UtilityKotlinExtentionsKt.LIZJ(5));
            }
        }
    }

    public final void Lh(boolean z) {
        if (z) {
            View view = this.V;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view);
            }
            View view2 = this.W;
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIIJ(view2);
                return;
            }
            return;
        }
        View view3 = this.W;
        if (view3 != null) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(view3);
        }
        View view4 = this.V;
        if (view4 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIIJ(view4);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Kh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19682511sq props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV4$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19682511sq) obj).LJFF;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 74));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV4$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19682511sq) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 23));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV4$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19682511sq) obj).LJIILL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 75));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV4$onUpdate$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19682511sq) obj).LJIILJJIL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 76));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV4$onUpdate$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19682511sq) obj).LJI;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS888S0100000_4(this, 20));
        FlowLayout flowLayout = this.H;
        if (flowLayout != null) {
            Intrinsics.checkNotNull(flowLayout);
            if (flowLayout.getChildCount() <= 0) {
                FlowLayout flowLayout2 = this.H;
                Intrinsics.checkNotNull(flowLayout2);
                UtilityKotlinExtentionsKt.LJIIIIZZ(flowLayout2);
            }
        }
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV4$onUpdate$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19682511sq) obj).LJIIL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 70));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV4$onUpdate$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19682511sq) obj).LJIIJJI;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 71));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV4$onUpdate$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19682511sq) obj).LJIIIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 72));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV4$onUpdate$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19682511sq) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 73));
        sendIntent(C19672711rG.LIZ);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final void Jh(int i, final String str, View view) {
        if (view != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJIIZILJ(view, "top_pic", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("top_pic_source", Integer.valueOf(i))), new TrackRegisterStrategy() { // from class: X.0QXD
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 3;
                }

                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final Map<String, String> getShowExtraAttrs() {
                    String str2;
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("is_fullscreen", str);
                    if (this.U) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    pairArr[1] = TuplesKt.to("is_first_show", str2);
                    Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                    this.U = false;
                    return mapMapOf;
                }
            }, false, 48);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceGameDetailInfoWidgetV4(C19619511ig c19619511ig, C19626811jr c19626811jr, C19685411tJ uiStyle) {
        boolean z;
        boolean z2;
        C19638211lh c19638211lhLIZJ;
        C19650911nk c19650911nkLIZIZ;
        super(null, null, null, 4);
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        this.n = c19619511ig;
        this.o = "GameDetailInfoWidgetV4";
        if (c19619511ig != null && c19619511ig.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        this.p = z;
        this.q = !C0WPS.LIZ();
        if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ = c19638211lhLIZJ.LIZIZ()) != null && c19650911nkLIZIZ.LJ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.r = z2;
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(70));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 76));
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(67));
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(68));
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(69));
        this.K = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(66));
        this.L = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(65));
        this.Q = HostProxy.getHostService().getHostAppService().getFontScale() >= 1.3f;
        this.S = -1.0f;
        this.T = -1.0f;
        this.U = true;
    }
}
