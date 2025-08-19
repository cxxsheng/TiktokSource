package com.bytedance.android.gamecp.business.gamedetail.component.basicinfo;

import X.C0WPS;
import X.C1627510sLS;
import X.C183P;
import X.C19617511iM;
import X.C19619511ig;
import X.C19626811jr;
import X.C19638211lh;
import X.C19650911nk;
import X.C19672711rG;
import X.C19684411t9;
import X.C19684911tE;
import X.C19685411tJ;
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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidget;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.ui.FlowLayout;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class AudienceGameDetailInfoWidget extends BaseGameDetailWidget<C19684411t9> {
    public ShapeDrawable A;
    public final Integer B;
    public final C19619511ig n;
    public final C19626811jr o;
    public final C19685411tJ p;
    public final C19617511iM q;
    public final boolean r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public ConstraintLayout f5401t;
    public HSImageView u;
    public TextView v;
    public FlowLayout w;
    public TextView x;
    public View y;
    public boolean z;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13cc;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        String str;
        final int iLIZJ;
        C19638211lh c19638211lhLIZJ;
        C19650911nk c19650911nkLIZIZ;
        ViewGroup.LayoutParams layoutParams;
        int i;
        super.onMount();
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._375_res_0x7f0ac3bb);
        this.f5401t = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.dpd);
        this.u = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.m3h);
        this.v = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._2bg_res_0x7f0ab845);
        this.w = (FlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.iz0);
        this.x = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._2bh_res_0x7f0ab846);
        this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._38d_res_0x7f0ac3c7);
        ConstraintLayout constraintLayout = this.f5401t;
        if (constraintLayout != null) {
            constraintLayout.setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f082294));
        }
        int i2 = this.p.LIZ;
        ConstraintLayout constraintLayout2 = this.f5401t;
        if (constraintLayout2 != null) {
            constraintLayout2.setPadding(C826900WPd.LIZIZ(18.0f), i2, C826900WPd.LIZIZ(18.0f), 0);
        }
        View view = this.y;
        if (view != null) {
            if (this.p.LIZJ) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        View view2 = this.s;
        if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
            layoutParams.height = this.p.LIZLLL;
        }
        C19619511ig c19619511ig = this.n;
        if (c19619511ig != null) {
            str = c19619511ig.LJJ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            View view3 = this.s;
            if (view3 != null) {
                UtilityKotlinExtentionsKt.LJIIJ(view3);
            }
        } else {
            View view4 = this.s;
            if (view4 != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(view4);
            }
        }
        Integer num = this.B;
        if (num != null && num.intValue() == 1) {
            C19626811jr c19626811jr = this.o;
            if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ = c19638211lhLIZJ.LIZIZ()) != null) {
                iLIZJ = c19650911nkLIZIZ.LIZ(R.color.white);
            } else {
                iLIZJ = C826900WPd.LIZJ(R.color.white);
            }
            ConstraintLayout constraintLayout3 = this.f5401t;
            if (constraintLayout3 != null) {
                TimonTransmit.android_view_View_post(constraintLayout3, new Runnable() { // from class: X.11tD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int width;
                        int height;
                        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, new RectF(0.0f, 0.0f, 0.0f, 0.0f), fArr));
                        shapeDrawable.getPaint().setColor(iLIZJ);
                        ConstraintLayout constraintLayout4 = this.f5401t;
                        if (constraintLayout4 != null) {
                            width = constraintLayout4.getWidth();
                        } else {
                            width = 0;
                        }
                        ConstraintLayout constraintLayout5 = this.f5401t;
                        if (constraintLayout5 != null) {
                            height = constraintLayout5.getHeight();
                        } else {
                            height = 136;
                        }
                        shapeDrawable.setBounds(new Rect(0, 0, width, height));
                        AudienceGameDetailInfoWidget audienceGameDetailInfoWidget = this;
                        audienceGameDetailInfoWidget.A = shapeDrawable;
                        View view5 = audienceGameDetailInfoWidget.s;
                        if (view5 != null) {
                            view5.setBackground(shapeDrawable);
                        }
                        ConstraintLayout constraintLayout6 = this.f5401t;
                        if (constraintLayout6 != null) {
                            constraintLayout6.setBackground(shapeDrawable);
                        }
                    }
                });
            }
        }
        ConstraintLayout constraintLayout4 = this.f5401t;
        if (constraintLayout4 != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJIIZILJ(constraintLayout4, "top_pic", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("top_pic_source", 0)), new TrackRegisterStrategy() { // from class: X.11hy
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 1;
                }

                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final Map<String, String> getShowExtraAttrs() {
                    String str2;
                    if (this.LIZ.z) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_fullscreen", str2));
                }
            }, false, 48);
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19684411t9 props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        C19684911tE c19684911tE = props.LJIIL;
        if (c19684911tE != null) {
            if (!TextUtils.isEmpty(c19684911tE.LIZLLL())) {
                TextView textView = this.x;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView2 = this.x;
                if (textView2 != null) {
                    textView2.setText(c19684911tE.LIZLLL());
                }
                Long lLIZ = c19684911tE.LIZ();
                if ((lLIZ == null || lLIZ.longValue() != -1) && !TextUtils.isEmpty(c19684911tE.LIZIZ())) {
                    TextView textView3 = this.x;
                    if (textView3 != null) {
                        textView3.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.__res_0x7f0821ed, 0);
                    }
                    TextView textView4 = this.x;
                    if (textView4 != null) {
                        textView4.setCompoundDrawablePadding(C826900WPd.LIZIZ(4.0f));
                    }
                    TextView textView5 = this.x;
                    if (textView5 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS16S0200000_2(this, c19684911tE, 24));
                    }
                }
            }
        } else if (!TextUtils.isEmpty(props.LJIIJJI)) {
            String str = props.LJIIJJI;
            Intrinsics.checkNotNull(str);
            if (str.length() > 0) {
                TextView textView6 = this.x;
                if (textView6 != null) {
                    textView6.setVisibility(0);
                }
                TextView textView7 = this.x;
                if (textView7 != null) {
                    textView7.setText(str);
                }
            }
        }
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684411t9) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 59));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684411t9) obj).LJFF;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 60));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidget$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684411t9) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS913S0100000_29(this, 13));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidget$onUpdate$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684411t9) obj).LJI;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(props, this, 19));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidget$onUpdate$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C19684411t9) obj).LIZIZ);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 58));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidget$onUpdate$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684411t9) obj).LJIIIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(props, this, 18));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidget$onUpdate$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19684411t9) obj).LJIIJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS886S0100000_2(this, 6));
        sendIntent(C19672711rG.LIZ);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceGameDetailInfoWidget(C19619511ig c19619511ig, C19626811jr c19626811jr, C19685411tJ uiStyle) {
        C19638211lh c19638211lhLIZJ;
        C19650911nk c19650911nkLIZIZ;
        super(null, null, null, 4);
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        Integer numValueOf = null;
        this.n = c19619511ig;
        this.o = c19626811jr;
        this.p = uiStyle;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19617511iM.class);
        this.q = (C19617511iM) (c1627510sLSLJFF instanceof C19617511iM ? c1627510sLSLJFF : null);
        this.r = !C0WPS.LIZ();
        this.z = c19619511ig != null && c19619511ig.LIZJ();
        if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ = c19638211lhLIZJ.LIZIZ()) != null) {
            numValueOf = Integer.valueOf(c19650911nkLIZIZ.LIZJ());
        }
        this.B = numValueOf;
    }
}
