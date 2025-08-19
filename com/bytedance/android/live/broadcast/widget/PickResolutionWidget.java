package com.bytedance.android.live.broadcast.widget;

import X.C0WAJ;
import X.C1441490nVQ;
import X.C1441520nVT;
import X.C1441540nVV;
import X.C1566205xx;
import X.C1949407dZ;
import X.C2359291HGy;
import X.C289910BHu;
import Y.AConsumerS117S0100000_30;
import Y.AObjectS85S0200000_30;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.api.model.IMiddlewareAnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.api.model.IResolutionInfoService;
import com.bytedance.android.live.broadcast.preview.AnchorVideoResolutionImpl;
import com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.ui.ProbeResult;
import com.bytedance.android.livesdk.config.LiveAnchorOneOffKeys;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ToolAreaItem(key = "RESOLUTION_CHOOSE")
/* loaded from: classes25.dex */
public final class PickResolutionWidget extends AbsRecyclablePreviewWidget {
    public final Function0<Unit> o;
    public Disposable p;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PickResolutionWidget";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        C1441520nVT.LIZIZ();
        return R.layout.__res_0x7f0d3e8d;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final Map<String, String> pc() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("show_type", "icon"), TuplesKt.to("if_yellow_dot", vh()));
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final Map<String, String> qc() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("show_type", "icon"), TuplesKt.to("if_yellow_dot", vh()));
    }

    public final String vh() {
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.contentView;
        boolean z2 = true;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gaf)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        C1441490nVQ c1441490nVQ = this.j;
        if (c1441490nVQ == null || !c1441490nVQ.LJII()) {
            z2 = false;
        }
        if (!z && !z2) {
            return "0";
        }
        return ProfileManager.VERSION;
    }

    public final void xh() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.contentView;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gaf)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        C1441490nVQ c1441490nVQ = this.j;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIILL(false, true);
        }
        this.o.invoke();
        AnchorVideoResolutionManager.LJJ(this.context, null, false);
        wh("livesdk_anchor_definition_setting_button");
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        C1441520nVT.LIZIZ();
        this.i = "setting_panel";
    }

    public PickResolutionWidget(Function0<Unit> onShowPicker) {
        Intrinsics.checkNotNullParameter(onShowPicker, "onShowPicker");
        this.o = onShowPicker;
    }

    public static int uh(String str) {
        if (str == null) {
            return 0;
        }
        switch (str.hashCode()) {
            case -1934378067:
                if (!str.equals("超清 60帧")) {
                    return 0;
                }
                return R.drawable.__res_0x7f08660d;
            case 853726:
                if (!str.equals("标清")) {
                    return 0;
                }
                return R.drawable.__res_0x7f08660f;
            case 1075212:
                if (!str.equals("蓝光")) {
                    return 0;
                }
                return R.drawable.__res_0x7f086610;
            case 1151264:
                if (!str.equals("超清")) {
                    return 0;
                }
                return R.drawable.__res_0x7f08660d;
            case 1257005:
                if (!str.equals("高清")) {
                    return 0;
                }
                return R.drawable.__res_0x7f08660e;
            case 844446873:
                if (!str.equals("蓝光 60帧")) {
                    return 0;
                }
                return R.drawable.__res_0x7f086610;
            default:
                return 0;
        }
    }

    public final void wh(String str) {
        if (!C1441540nVV.LIZ().booleanValue()) {
            return;
        }
        Map<String, String> mapLJFF = C1441520nVT.LJFF(this.i, "live_take_page", Ig().gl1().getValue());
        mapLJFF.put("show_type", "icon");
        mapLJFF.put("if_yellow_dot", vh());
        C2359291HGy.LIZLLL().sendLog(str, mapLJFF, Room.class);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        AnchorVideoResolutionImpl anchorVideoResolutionImpl;
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onLoad(objArr);
        C0WAJ c0waj = C1566205xx.LIZ;
        Object objLIZIZ = c0waj.LIZIZ(IResolutionInfoService.class);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (objLIZIZ instanceof AnchorVideoResolutionImpl) {
            anchorVideoResolutionImpl = (AnchorVideoResolutionImpl) objLIZIZ;
        } else {
            anchorVideoResolutionImpl = null;
        }
        C1441520nVT.LIZIZ();
        if (C1441540nVV.LIZIZ()) {
            AnchorVideoResolutionManager.LIZ.getClass();
            AnchorVideoResolutionManager.LJIIZILJ("load PickResolutionWidget");
            IPreviewWidget.DefaultImpls.LJ(this, new ALambdaS861S0100000_30(this, 264));
            this.k = new ALambdaS861S0100000_30(this, 265);
            ((IMiddlewareAnchorVideoResolutionManager) c0waj.LIZIZ(IMiddlewareAnchorVideoResolutionManager.class)).LLILII().observe(this, new AObjectS85S0200000_30(anchorVideoResolutionImpl, this, 0));
            PluginProperty<LiveAnchorOneOffKeys> pluginProperty = LivePluginProperties.LIVE_ANCHOR_RESOLUTION_ONE_OFF_KEYS;
            LiveAnchorOneOffKeys liveAnchorOneOffKeysLIZ = pluginProperty.LIZ();
            C289910BHu.LJ(pluginProperty, liveAnchorOneOffKeysLIZ.copy(true, liveAnchorOneOffKeysLIZ.dot_in_room_used, liveAnchorOneOffKeysLIZ.popup_in_room_used));
            wh("livesdk_anchor_definition_setting_button_show");
            if (C1949407dZ.LIZ.getValue().getEnable()) {
                this.p = RxBus.LIZJ().LIZIZ(ProbeResult.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 347), 179));
                return;
            }
            return;
        }
        AnchorVideoResolutionManager.LIZ.getClass();
        List listLIZIZ = AnchorVideoResolutionManager.LIZIZ();
        if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        int i = 8;
        if (!(!z)) {
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
                return;
            }
            return;
        }
        if (anchorVideoResolutionImpl != null) {
            anchorVideoResolutionImpl.LJ("load PickResolutionWidget");
        }
        this.h = new ALambdaS914S0100000_30(this, 346);
        String value = ((IMiddlewareAnchorVideoResolutionManager) c0waj.LIZIZ(IMiddlewareAnchorVideoResolutionManager.class)).LLILII().getValue();
        if (anchorVideoResolutionImpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current selected resolution is ");
            sb.append(value);
            sb.append(" ; isEnable : ");
            sb.append(Boolean.valueOf(anchorVideoResolutionImpl.enable()));
            anchorVideoResolutionImpl.LJ(StringBuilderCache.release(sb));
        }
        View view = this.contentView;
        if (view != null) {
            if (anchorVideoResolutionImpl != null && anchorVideoResolutionImpl.enable() && value != null && !StringsKt__StringsKt.isBlank(value)) {
                i = 0;
            }
            view.setVisibility(i);
        }
        View view2 = this.contentView;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.x6s);
        }
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (textView != null) {
            textView.setText(value);
        }
        View view3 = this.contentView;
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.gaf)) != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, !LivePluginProperties.LIVE_ANCHOR_RESOLUTION_ONE_OFF_KEYS.LIZ().getDot_preview_used());
        }
        PluginProperty<LiveAnchorOneOffKeys> pluginProperty2 = LivePluginProperties.LIVE_ANCHOR_RESOLUTION_ONE_OFF_KEYS;
        LiveAnchorOneOffKeys liveAnchorOneOffKeysLIZ2 = pluginProperty2.LIZ();
        C289910BHu.LJ(pluginProperty2, liveAnchorOneOffKeysLIZ2.copy(true, liveAnchorOneOffKeysLIZ2.dot_in_room_used, liveAnchorOneOffKeysLIZ2.popup_in_room_used));
        wh("livesdk_anchor_definition_setting_button_show");
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(0);
    }
}
