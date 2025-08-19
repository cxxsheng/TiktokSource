package com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo;

import X.C0WPS;
import X.C19619511ig;
import X.C19626811jr;
import X.C19638211lh;
import X.C19650911nk;
import X.C19672711rG;
import X.C19684711tC;
import X.C19684911tE;
import X.C19685511tK;
import X.C19685611tL;
import X.C826900WPd;
import Y.ACListenerS16S0200000_2;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidget;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.ui.FlowLayout;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class OrderGameDetailInfoItemWidget extends BaseGameDetailWidget<C19684711tC> {
    public final C19685511tK n;
    public final C19626811jr o;
    public TextView p;
    public FlowLayout q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public View f5447t;
    public boolean u;
    public final boolean v;
    public ShapeDrawable w;
    public final Integer x;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d135e;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        final int iLIZJ;
        C19638211lh c19638211lhLIZJ;
        C19650911nk c19650911nkLIZIZ;
        ViewGroup.LayoutParams layoutParams;
        int i;
        super.onMount();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.js__res_0x7f0a42d3);
        if (C19685611tL.LIZ.getValue().LIZ() != 1) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            UtilityKotlinExtentionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._2bh_res_0x7f0ab846);
        this.q = (FlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.zz5);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._375_res_0x7f0ac3bb);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.dpd);
        this.f5447t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._38d_res_0x7f0ac3c7);
        int i2 = this.n.LIZ;
        View view = this.s;
        if (view != null) {
            view.setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f082294));
        }
        View view2 = this.s;
        if (view2 != null) {
            view2.setPadding(0, i2, 0, 0);
        }
        View view3 = this.f5447t;
        if (view3 != null) {
            if (this.n.LIZJ) {
                i = 0;
            } else {
                i = 8;
            }
            view3.setVisibility(i);
        }
        View view4 = this.r;
        if (view4 != null && (layoutParams = view4.getLayoutParams()) != null) {
            layoutParams.height = this.n.LIZLLL;
        }
        Integer num = this.x;
        if (num != null && num.intValue() == 1) {
            C19626811jr c19626811jr = this.o;
            if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ = c19638211lhLIZJ.LIZIZ()) != null) {
                iLIZJ = c19650911nkLIZIZ.LIZ(R.color.white);
            } else {
                iLIZJ = C826900WPd.LIZJ(R.color.white);
            }
            View view5 = this.s;
            if (view5 != null) {
                TimonTransmit.android_view_View_post(view5, new Runnable() { // from class: X.11tH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int width;
                        int height;
                        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, new RectF(0.0f, 0.0f, 0.0f, 0.0f), fArr));
                        shapeDrawable.getPaint().setColor(iLIZJ);
                        View view6 = this.s;
                        if (view6 != null) {
                            width = view6.getWidth();
                        } else {
                            width = 0;
                        }
                        View view7 = this.s;
                        if (view7 != null) {
                            height = view7.getHeight();
                        } else {
                            height = 136;
                        }
                        shapeDrawable.setBounds(new Rect(0, 0, width, height));
                        OrderGameDetailInfoItemWidget orderGameDetailInfoItemWidget = this;
                        orderGameDetailInfoItemWidget.w = shapeDrawable;
                        View view8 = orderGameDetailInfoItemWidget.r;
                        if (view8 != null) {
                            view8.setBackground(shapeDrawable);
                        }
                        View view9 = this.s;
                        if (view9 != null) {
                            view9.setBackground(shapeDrawable);
                        }
                    }
                });
            }
        }
        View view6 = this.s;
        if (view6 != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJIIZILJ(view6, "top_pic", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("top_pic_source", 0)), new TrackRegisterStrategy() { // from class: X.11tI
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 1;
                }

                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final Map<String, String> getShowExtraAttrs() {
                    String str;
                    if (this.LIZ.u) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_fullscreen", str));
                }
            }, false, 48);
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19684711tC props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684711tC) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS886S0100000_2(this, 10));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684711tC) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS886S0100000_2(this, 11));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidget$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684711tC) obj).LJFF;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS888S0100000_4(this, 23));
        C19684911tE c19684911tE = props.LJII;
        if (c19684911tE != null) {
            if (!TextUtils.isEmpty(c19684911tE.LIZLLL())) {
                TextView textView = this.p;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView2 = this.p;
                if (textView2 != null) {
                    textView2.setText(c19684911tE.LIZLLL());
                }
                Long lLIZ = c19684911tE.LIZ();
                if ((lLIZ == null || lLIZ.longValue() != -1) && !TextUtils.isEmpty(c19684911tE.LIZIZ())) {
                    TextView textView3 = this.p;
                    if (textView3 != null) {
                        textView3.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.__res_0x7f0821ed, 0);
                    }
                    TextView textView4 = this.p;
                    if (textView4 != null) {
                        textView4.setCompoundDrawablePadding(C826900WPd.LIZIZ(4.0f));
                    }
                    TextView textView5 = this.p;
                    if (textView5 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS16S0200000_2(this, c19684911tE, 28));
                    }
                }
            }
        } else if (!TextUtils.isEmpty(props.LJI)) {
            String str = props.LJI;
            Intrinsics.checkNotNull(str);
            if (str.length() > 0) {
                TextView textView6 = this.p;
                if (textView6 != null) {
                    textView6.setVisibility(0);
                }
                TextView textView7 = this.p;
                if (textView7 != null) {
                    textView7.setText(str);
                }
            }
        }
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidget$onUpdate$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C19684711tC) obj).LIZIZ);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 188));
        sendIntent(C19672711rG.LIZ);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderGameDetailInfoItemWidget(C19685511tK uiStyle, C19619511ig c19619511ig, C19626811jr c19626811jr, Function1<? super RecyclerViewItemWidget<C19684711tC>, ? extends Object> function1) {
        boolean z;
        C19638211lh c19638211lhLIZJ;
        C19650911nk c19650911nkLIZIZ;
        super(null, function1, null, 4);
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        Integer numValueOf = null;
        this.n = uiStyle;
        this.o = c19626811jr;
        if (c19619511ig != null && c19619511ig.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        this.u = z;
        this.v = true ^ C0WPS.LIZ();
        if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ = c19638211lhLIZJ.LIZIZ()) != null) {
            numValueOf = Integer.valueOf(c19650911nkLIZIZ.LIZJ());
        }
        this.x = numValueOf;
    }
}
