package com.bytedance.android.live.broadcast.toolbar.item;

import X.C0C7G;
import X.C1441520nVT;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C289910BHu;
import X.InterfaceC1162204Zt;
import Y.ADListenerS714S0100000_30;
import android.content.Context;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.RecommendSourceLog;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes25.dex */
public final class PreviewInteractGiftToolbarItem extends PreviewSimpleToolbarItem {
    public final StartLiveViewModel L;
    public final Context M;
    public final PreviewWidgetContext N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f5646O;

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJJ() throws JSONException {
        String str;
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        super.LJJ();
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("anchor_id", C1441520nVT.LIZLLL());
        pairArr[1] = TuplesKt.to("enter_page", "live_take_page");
        if (LivePluginProperties.LIVE_INTERACT_GIFT_DOT_SHOW.LIZ().booleanValue()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[2] = TuplesKt.to("is_notice", str);
        StartLiveViewModel startLiveViewModel = this.L;
        if (startLiveViewModel != null && (interfaceC1162204ZtVl1 = startLiveViewModel.vl1()) != null) {
            value = interfaceC1162204ZtVl1.getValue();
        } else {
            value = null;
        }
        pairArr[3] = TuplesKt.to("live_type", C0C7G.LIZ(value));
        iLiveLoggerLIZLLL.sendLog("livesdk_interactive_gift_anchor_set_panel_click", MapsKt__MapsKt.mapOf(pairArr), C274780Aj3.class, LiveShareLog.class, RecommendSourceLog.class, LiveAdLog.inst());
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJJI() throws JSONException {
        String str;
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        super.LJJI();
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("anchor_id", C1441520nVT.LIZLLL());
        pairArr[1] = TuplesKt.to("enter_page", "live_take_page");
        if (LivePluginProperties.LIVE_INTERACT_GIFT_DOT_SHOW.LIZ().booleanValue()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[2] = TuplesKt.to("is_notice", str);
        StartLiveViewModel startLiveViewModel = this.L;
        if (startLiveViewModel != null && (interfaceC1162204ZtVl1 = startLiveViewModel.vl1()) != null) {
            value = interfaceC1162204ZtVl1.getValue();
        } else {
            value = null;
        }
        pairArr[3] = TuplesKt.to("live_type", C0C7G.LIZ(value));
        iLiveLoggerLIZLLL.sendLog("livesdk_interactive_gift_anchor_set_panel_show", MapsKt__MapsKt.mapOf(pairArr), C274780Aj3.class, LiveShareLog.class, RecommendSourceLog.class, LiveAdLog.inst());
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJJIFFI() {
        NextLiveData<Integer> nextLiveDataBl1;
        StartLiveEventViewModel startLiveEventViewModel = (StartLiveEventViewModel) this.f5646O.getValue();
        if (startLiveEventViewModel != null && (nextLiveDataBl1 = startLiveEventViewModel.bl1()) != null) {
            nextLiveDataBl1.postValue(2);
        }
        ((IGiftCoreService) ServiceManager.LJIIJ(IGiftCoreService.class)).openInteractGiftDialog(this.M, 1, null, "anchor_panel", new ALambdaS861S0100000_30(this, 233), new ADListenerS714S0100000_30(this, 6));
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_INTERACT_GIFT_DOT_SHOW;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        Boolean boolLIZ = pluginProperty.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        LJIILL(boolLIZ.booleanValue(), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewInteractGiftToolbarItem(Context context, RoomCreateInfo.ConfigItem config, PreviewWidgetContext dataContext, StartLiveViewModel startLiveViewModel) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.L = startLiveViewModel;
        this.M = context;
        this.N = dataContext;
        this.f5646O = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(176));
    }
}
