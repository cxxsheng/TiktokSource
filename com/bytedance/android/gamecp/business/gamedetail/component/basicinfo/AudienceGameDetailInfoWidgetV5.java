package com.bytedance.android.gamecp.business.gamedetail.component.basicinfo;

import X.C19619511ig;
import X.C19670511qu;
import X.C19672711rG;
import X.C19681911sk;
import X.C2190008bH;
import X.C2199608cp;
import X.C826900WPd;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.GameDetailDescListView;
import com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget;
import com.bytedance.android.gamecp.common.ui.FlowLayout;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS262S0300000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;

/* loaded from: classes35.dex */
public final class AudienceGameDetailInfoWidgetV5 extends BaseGameDetailWidget<C19681911sk> {
    public TextView A;
    public TextView B;
    public TextView C;
    public View D;
    public View E;
    public View F;
    public HSImageView G;
    public TextView H;
    public final int H0;
    public TextView I;

    /* renamed from: J, reason: collision with root package name */
    public final boolean f5415J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy L0;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f5416O;
    public final Lazy P;
    public final Lazy Q;
    public final Lazy R;
    public final Lazy S;
    public final Lazy T;
    public final Lazy U;
    public final Lazy V;
    public final Lazy W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f5417X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f5418Y;
    public final Lazy Z;
    public final C19619511ig n;
    public final String o;
    public View p;
    public HSImageView q;
    public TextView r;
    public HSImageView s;

    /* renamed from: t, reason: collision with root package name */
    public LinearLayout f5419t;
    public View u;
    public FlowLayout v;
    public FlowLayout w;
    public View x;
    public TextView y;
    public TextView z;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13d0;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        GameCPLogger.LIZJ(this.o, "Game_Head onMount");
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.juu);
        this.q = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ju6);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ju8);
        this.r = textView;
        if (textView != null) {
            C2199608cp.LIZ(LivePhotoEditExperiments.DEFAULT, textView);
        }
        this.s = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvh);
        this.f5419t = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvl);
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jva);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvc);
        if (textView2 != null) {
            C2199608cp.LIZ(LivePhotoEditExperiments.DEFAULT, textView2);
        }
        FlowLayout flowLayout = (FlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvk);
        this.v = flowLayout;
        if (flowLayout != null) {
            flowLayout.setSingleLineLimitChildNumber(true);
        }
        FlowLayout flowLayout2 = this.v;
        if (flowLayout2 != null) {
            flowLayout2.setSingleLine(true);
        }
        FlowLayout flowLayout3 = (FlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.juy);
        this.w = flowLayout3;
        if (flowLayout3 != null) {
            flowLayout3.setSingleLine(true);
        }
        FlowLayout flowLayout4 = this.w;
        if (flowLayout4 != null) {
            flowLayout4.setSingleLineLimitChildNumber(true);
        }
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvf);
        this.y = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jve);
        this.z = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvg);
        this.A = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.juv);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ju2);
        this.C = textView3;
        if (textView3 != null) {
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
            C2199608cp.LIZ(400, textView3);
        }
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ju1);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvd);
        this.B = textView4;
        if (textView4 != null) {
            textView4.setMovementMethod(LinkMovementMethod.getInstance());
            C2199608cp.LIZ(400, textView4);
        }
        this.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.juz);
        if (this.f5415J) {
            LinearLayout linearLayout = this.f5419t;
            if (linearLayout != null) {
                C19670511qu.LJII(0, linearLayout);
            }
            LinearLayout linearLayout2 = this.f5419t;
            if (linearLayout2 != null) {
                C19670511qu.LJ(linearLayout2, 0);
            }
            FlowLayout flowLayout5 = this.w;
            if (flowLayout5 != null) {
                C19670511qu.LJII(UtilityKotlinExtentionsKt.LIZJ(1), flowLayout5);
            }
            FlowLayout flowLayout6 = this.w;
            if (flowLayout6 != null) {
                C19670511qu.LJ(flowLayout6, UtilityKotlinExtentionsKt.LIZJ(5));
            }
        }
        this.F = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jr5);
        this.G = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._4ia_res_0x7f0ac5f9);
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._4id_res_0x7f0ac5fc);
        this.H = textView5;
        if (textView5 != null) {
            C2199608cp.LIZ(LivePhotoEditExperiments.DEFAULT, textView5);
        }
        TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._4ic_res_0x7f0ac5fb);
        this.I = textView6;
        if (textView6 != null) {
            C2199608cp.LIZ(400, textView6);
        }
    }

    public final void Kh(SpannableStringBuilder spannableStringBuilder) {
        if (this.Z.getValue() != null) {
            Drawable drawable = (Drawable) this.Z.getValue();
            Intrinsics.checkNotNull(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            drawableMutate.setBounds(0, 0, this.H0, ((Number) this.L0.getValue()).intValue());
            spannableStringBuilder.append("|", new C2190008bH(drawableMutate, 0, 6, 0), 33);
        }
    }

    public final void Jh(SpannableStringBuilder spannableStringBuilder) {
        if (this.W.getValue() != null) {
            Drawable drawable = (Drawable) this.W.getValue();
            Intrinsics.checkNotNull(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            drawableMutate.setBounds(0, 0, ((Number) this.f5417X.getValue()).intValue(), ((Number) this.f5418Y.getValue()).intValue());
            spannableStringBuilder.append("|", new C2190008bH(drawableMutate, 0, 6, 0), 33);
            return;
        }
        spannableStringBuilder.append(" | ");
    }

    public final void Mh(List<String> list) {
        if (list == null) {
            return;
        }
        FlowLayout flowLayout = this.w;
        if (flowLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(flowLayout);
        }
        FlowLayout flowLayout2 = this.w;
        if (flowLayout2 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(flowLayout2);
        }
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        GameDetailDescListView gameDetailDescListView = new GameDetailDescListView(context, null, 6);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF161823");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823");
        gameDetailDescListView.a.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        gameDetailDescListView.b.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
        gameDetailDescListView.invalidate();
        gameDetailDescListView.LIZ(list);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, C826900WPd.LIZIZ(18.0f));
        FlowLayout flowLayout3 = this.w;
        if (flowLayout3 != null) {
            flowLayout3.addView(gameDetailDescListView, marginLayoutParams);
        }
    }

    public AudienceGameDetailInfoWidgetV5(C19619511ig c19619511ig) {
        boolean z;
        super(null, null, null, 4);
        this.n = c19619511ig;
        this.o = "GameDetailInfoWidgetV5";
        if (HostProxy.getHostService().getHostAppService().getFontScale() >= 1.3f) {
            z = true;
        } else {
            z = false;
        }
        this.f5415J = z;
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 79));
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 81));
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 80));
        this.N = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(7));
        this.f5416O = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(75));
        this.P = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(73));
        this.Q = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(76));
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 78));
        this.S = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(6));
        this.T = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(74));
        this.U = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 77));
        this.V = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(5));
        this.W = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(72));
        this.f5417X = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(4));
        this.f5418Y = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(71));
        this.Z = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(77));
        this.H0 = 1;
        this.L0 = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 8));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Lh, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void J4(C19681911sk props) {
        View view;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV5$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19681911sk) obj).LIZLLL;
            }
        }, new ALambdaS923S0100000_39(this, 81));
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV5$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19681911sk) obj).LIZJ;
            }
        }, new ALambdaS923S0100000_39(this, 82));
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV5$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19681911sk) obj).LJIIIIZZ;
            }
        }, new ALambdaS923S0100000_39(this, 83));
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV5$onUpdate$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19681911sk) obj).LJIIJJI;
            }
        }, new ALambdaS923S0100000_39(this, 84));
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV5$onUpdate$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19681911sk) obj).LJ;
            }
        }, new ALambdaS888S0100000_4(this, 21));
        FlowLayout flowLayout = this.v;
        if (flowLayout != null && flowLayout.getChildCount() <= 0) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(flowLayout);
        }
        FlowLayout flowLayout2 = this.v;
        if ((flowLayout2 != null && flowLayout2.getVisibility() == 0) || ((view = this.u) != null && view.getVisibility() == 0)) {
            LinearLayout linearLayout2 = this.f5419t;
            if (linearLayout2 != null) {
                UtilityKotlinExtentionsKt.LJIIJ(linearLayout2);
            }
        } else {
            LinearLayout linearLayout3 = this.f5419t;
            if (linearLayout3 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(linearLayout3);
            }
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV5$onUpdate$12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19681911sk) obj).LJIIL;
            }
        }, new ALambdaS512S0200000_39(this, booleanRef, 24));
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV5$onUpdate$14
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19681911sk) obj).LJII;
            }
        }, new ALambdaS262S0300000_39(props, this, booleanRef, 3));
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV5$onUpdate$16
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19681911sk) obj).LJI;
            }
        }, new ALambdaS262S0300000_39(props, this, booleanRef, 4));
        if (booleanRef.element) {
            FlowLayout flowLayout3 = this.w;
            if (flowLayout3 != null && flowLayout3.getChildCount() > 0) {
                FlowLayout flowLayout4 = this.w;
                if (flowLayout4 != null) {
                    UtilityKotlinExtentionsKt.LJIIJ(flowLayout4);
                }
            } else {
                FlowLayout flowLayout5 = this.w;
                if (flowLayout5 != null) {
                    UtilityKotlinExtentionsKt.LJIIIIZZ(flowLayout5);
                }
            }
            FlowLayout flowLayout6 = this.w;
            if (flowLayout6 != null && flowLayout6.getVisibility() == 0) {
                if (!this.f5415J && (linearLayout = this.f5419t) != null) {
                    C19670511qu.LJII(C826900WPd.LIZIZ(3.0f), linearLayout);
                }
            } else {
                LinearLayout linearLayout4 = this.f5419t;
                if (linearLayout4 != null) {
                    C19670511qu.LJII(C826900WPd.LIZIZ(5.0f), linearLayout4);
                }
                LinearLayout linearLayout5 = this.f5419t;
                if (linearLayout5 != null) {
                    C19670511qu.LJ(linearLayout5, C826900WPd.LIZIZ(1.0f));
                }
            }
        }
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV5$onUpdate$18
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19681911sk) obj).LJFF;
            }
        }, new ALambdaS923S0100000_39(this, 77));
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV5$onUpdate$20
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19681911sk) obj).LJIIJ;
            }
        }, new ALambdaS923S0100000_39(this, 78));
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV5$onUpdate$22
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19681911sk) obj).LJIIIZ;
            }
        }, new ALambdaS923S0100000_39(this, 79));
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV5$onUpdate$24
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19681911sk) obj).LJIILIIL;
            }
        }, new ALambdaS923S0100000_39(this, 80));
        sendIntent(C19672711rG.LIZ);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
