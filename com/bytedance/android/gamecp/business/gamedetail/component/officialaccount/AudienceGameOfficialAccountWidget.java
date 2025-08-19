package com.bytedance.android.gamecp.business.gamedetail.component.officialaccount;

import X.C19680911sa;
import X.C19681111sc;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.base.track.GameDetailTrackV2;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class AudienceGameOfficialAccountWidget extends BaseGameDetailWidget<C19680911sa> {
    public Button n;
    public HSImageView o;
    public TextView p;
    public TextView q;
    public ImageView r;
    public C19681111sc s;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1359;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        this.n = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.be9);
        this.o = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.nc6);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.tv_name);
        this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id._1_r_res_0x7f0ab7af);
        this.r = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.mpe);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.n59);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 95));
        }
    }

    public AudienceGameOfficialAccountWidget(Function1<? super RecyclerViewItemWidget<C19680911sa>, ? extends Object> function1) {
        super(null, function1, null, 4);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19680911sa props) {
        String str;
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        Button button = this.n;
        if (button != null) {
            C19681111sc c19681111sc = this.s;
            String str2 = ProfileManager.VERSION;
            C19681111sc c19681111sc2 = null;
            if (c19681111sc == null) {
                C19681111sc c19681111sc3 = new C19681111sc();
                this.s = c19681111sc3;
                if (!Intrinsics.areEqual(props.LJI, Boolean.TRUE)) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                c19681111sc3.LIZ = str;
                C19681111sc c19681111sc4 = this.s;
                if (c19681111sc4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followStrategy");
                    c19681111sc4 = null;
                }
                String strValueOf = String.valueOf(props.LIZIZ);
                c19681111sc4.getClass();
                Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                c19681111sc4.LIZIZ = strValueOf;
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                ViewGroup containerView = this.containerView;
                Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
                Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
                C19681111sc c19681111sc5 = this.s;
                if (c19681111sc5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followStrategy");
                    c19681111sc5 = null;
                }
                GamecpTracker.LJIIZILJ(containerView, "game_account_card", mapEmptyMap, c19681111sc5, false, 48);
                GamecpTracker.LJIIZILJ(button, "follow", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.11sd
                    @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                    public final int getAutoReportStrategy() {
                        return 4;
                    }

                    @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                    public final Map<String, String> getClickTempExtraAttrs() {
                        C19681111sc c19681111sc6 = this.LIZ.s;
                        if (c19681111sc6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("followStrategy");
                            c19681111sc6 = null;
                        }
                        return c19681111sc6.getClickTempExtraAttrs();
                    }
                }, false, 48);
            }
            C19681111sc c19681111sc6 = this.s;
            if (c19681111sc6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followStrategy");
                c19681111sc6 = null;
            }
            if (!Intrinsics.areEqual(props.LJI, Boolean.TRUE)) {
                str2 = "0";
            }
            c19681111sc6.getClass();
            c19681111sc6.LIZ = str2;
            C19681111sc c19681111sc7 = this.s;
            if (c19681111sc7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followStrategy");
            } else {
                c19681111sc2 = c19681111sc7;
            }
            String strValueOf2 = String.valueOf(props.LIZIZ);
            c19681111sc2.getClass();
            Intrinsics.checkNotNullParameter(strValueOf2, "<set-?>");
            c19681111sc2.LIZIZ = strValueOf2;
        }
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.officialaccount.AudienceGameOfficialAccountWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19680911sa) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS489S0200000_16(this, props, 2));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.officialaccount.AudienceGameOfficialAccountWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19680911sa) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 76));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.officialaccount.AudienceGameOfficialAccountWidget$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19680911sa) obj).LJFF;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS913S0100000_29(this, 17));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.officialaccount.AudienceGameOfficialAccountWidget$onUpdate$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19680911sa) obj).LJI;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS489S0200000_16(this, props, 3));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.officialaccount.AudienceGameOfficialAccountWidget$onUpdate$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19680911sa) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 186));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        if (z) {
            Pair[] pairArr = new Pair[1];
            C19680911sa c19680911sa = (C19680911sa) props();
            if (c19680911sa == null || (str = c19680911sa.LIZIZ) == null) {
                str = null;
            }
            pairArr[0] = TuplesKt.to("official_account", str);
            GameDetailTrackV2.LJII("livesdk_game_promote_user_promote_offical_show", MapsKt__MapsKt.mutableMapOf(pairArr), null);
        }
    }
}
