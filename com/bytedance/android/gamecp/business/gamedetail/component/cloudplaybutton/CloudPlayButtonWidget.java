package com.bytedance.android.gamecp.business.gamedetail.component.cloudplaybutton;

import X.C0WPS;
import X.C19619511ig;
import X.C19629711kK;
import X.C19630811kV;
import X.C19630911kW;
import X.C19634211l3;
import X.C2199608cp;
import X.C646030PFm;
import X.C826900WPd;
import X.InterfaceC19625111ja;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.ItemViewLayoutStyle;
import com.bytedance.android.gamecp.business.gamedetail.base.config.ImmediatePlayBtnConfig;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CloudPlayButtonWidget extends BaseGameDetailWidget<C19630811kV> {
    public final String A;
    public final String B;
    public final String C;
    public final String D;
    public final String E;
    public final boolean F;
    public final C19629711kK n;
    public final InterfaceC19625111ja o;
    public final boolean p;
    public View q;
    public TextView r;
    public HSImageView s;

    /* renamed from: t, reason: collision with root package name */
    public View f5427t;
    public TextView u;
    public HSImageView v;
    public TextView w;
    public View x;
    public ImageView y;
    public TextView z;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1357;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        TextView textView;
        HSImageView hSImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView2;
        HSImageView hSImageView2;
        TextPaint paint;
        TextPaint paint2;
        TextPaint paint3;
        FrameLayout.LayoutParams layoutParams;
        ItemViewLayoutStyle itemViewLayoutStyle;
        super.onMount();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.dzb);
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.dzr);
        } else {
            textView = null;
        }
        this.r = textView;
        View view = this.q;
        if (view != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dzn);
        } else {
            hSImageView = null;
        }
        this.s = hSImageView;
        View view2 = this.q;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.dzo);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.f5427t = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view3 = this.q;
        if (view3 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.dzq);
        } else {
            textView2 = null;
        }
        this.u = textView2;
        if (textView2 != null) {
            C2199608cp.LIZ(LivePhotoEditExperiments.DEFAULT, textView2);
        }
        View view4 = this.q;
        if (view4 != null) {
            hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.dzp);
        } else {
            hSImageView2 = null;
        }
        this.v = hSImageView2;
        View view5 = this.q;
        if (view5 != null) {
            layoutParams2 = view5.getLayoutParams();
        }
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null && ((itemViewLayoutStyle = this.n.LIZ) == ItemViewLayoutStyle.TwoButtonLayout || itemViewLayoutStyle == ItemViewLayoutStyle.InRowTwoButton || itemViewLayoutStyle == ItemViewLayoutStyle.InRowSingleButton)) {
            layoutParams.leftMargin = 0;
            layoutParams.setMarginStart(0);
            layoutParams.rightMargin = 0;
            layoutParams.setMarginEnd(0);
            View view6 = this.q;
            if (view6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams);
            }
        }
        this.w = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.dzw);
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.dzk);
        this.y = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.dzv);
        this.z = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id._2wu_res_0x7f0abba3);
        ImmediatePlayBtnConfig immediatePlayBtnConfig = new ImmediatePlayBtnConfig(ImmediatePlayBtnConfig.Type.CloudGame, this.o);
        View view7 = this.q;
        if (view7 != null) {
            view7.setBackgroundResource(immediatePlayBtnConfig.LIZIZ.LIZ(immediatePlayBtnConfig.LIZ));
        }
        View view8 = this.x;
        if (view8 != null) {
            view8.setBackgroundResource(immediatePlayBtnConfig.LIZIZ.LIZ(immediatePlayBtnConfig.LIZ));
        }
        TextView textView3 = this.r;
        if (textView3 != null) {
            textView3.setTextColor(C826900WPd.LIZJ(immediatePlayBtnConfig.LIZ()));
        }
        TextView textView4 = this.w;
        if (textView4 != null) {
            textView4.setTextColor(C826900WPd.LIZJ(immediatePlayBtnConfig.LIZ()));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.setImageResource(immediatePlayBtnConfig.LIZIZ.LIZJ(immediatePlayBtnConfig.LIZ));
        }
        TextView textView5 = this.z;
        if (textView5 != null) {
            textView5.setTextColor(C826900WPd.LIZJ(immediatePlayBtnConfig.LIZ()));
        }
        if (this.p) {
            TextView textView6 = this.r;
            if (textView6 != null && (paint3 = textView6.getPaint()) != null) {
                paint3.setFakeBoldText(true);
            }
            TextView textView7 = this.z;
            if (textView7 != null && (paint2 = textView7.getPaint()) != null) {
                paint2.setFakeBoldText(true);
            }
            TextView textView8 = this.w;
            if (textView8 != null && (paint = textView8.getPaint()) != null) {
                paint.setFakeBoldText(true);
            }
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void J4(C19630811kV props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        try {
            k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.cloudplaybutton.CloudPlayButtonWidget$onUpdate$1$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C19630811kV) obj).LIZJ;
                }
            }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 29));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.clo12.clo24", "ou", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.cloudplaybutton.CloudPlayButtonWidget$onUpdate$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19630811kV) obj).LIZIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 30));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.cloudplaybutton.CloudPlayButtonWidget$onUpdate$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19630811kV) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 99));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final String Kh(String str, C19630911kW c19630911kW) throws JSONException {
        String strLJFF;
        String strLJI;
        IGameCpCloudGameService iGameCpCloudGameService = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
        if (iGameCpCloudGameService != null) {
            C19619511ig c19619511ig = (C19619511ig) useConstant(C19634211l3.LIZIZ);
            JSONObject jSONObject = new JSONObject();
            String str2 = "";
            if (c19630911kW == null || (strLJFF = c19630911kW.LJFF()) == null) {
                strLJFF = "";
            }
            jSONObject.put("map_id", strLJFF);
            if (c19630911kW != null && (strLJI = c19630911kW.LJI()) != null) {
                str2 = strLJI;
            }
            jSONObject.put("map_name", str2);
            jSONObject.put("unified_game_id", c19619511ig.LIZ);
            String strAppendOrReplaceData = iGameCpCloudGameService.appendOrReplaceData(iGameCpCloudGameService.appendOrReplaceData(str, "anchor_data", jSONObject), "enter_method", "promote_detail");
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            return iGameCpCloudGameService.appendOrReplaceData(strAppendOrReplaceData, "enter_from", ((HashMap) GamecpTracker.LJIIJ(null, null)).get("traffic_source"));
        }
        return str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudPlayButtonWidget(C19629711kK itemLayoutStyle, InterfaceC19625111ja buttonUIStyle, boolean z, Function1<? super RecyclerViewItemWidget<C19630811kV>, ? extends Object> function1) {
        super(null, function1, null, 4);
        Intrinsics.checkNotNullParameter(itemLayoutStyle, "itemLayoutStyle");
        Intrinsics.checkNotNullParameter(buttonUIStyle, "buttonUIStyle");
        this.n = itemLayoutStyle;
        this.o = buttonUIStyle;
        this.p = z;
        this.A = "now_play";
        this.B = "same_style_btn";
        this.C = "download_play";
        this.D = "teamplay";
        this.E = "live_interaction";
        this.F = !C0WPS.LIZ();
    }
}
