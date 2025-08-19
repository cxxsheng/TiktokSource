package com.bytedance.android.live.broadcast.widget;

import X.C1441490nVQ;
import X.C1441520nVT;
import X.C1441540nVV;
import X.C2359291HGy;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

@ToolAreaItem(key = "ROOM_INTRO")
/* loaded from: classes25.dex */
public final class LiveSettingRoomIntroduceWidget extends AbsRecyclablePreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final Function0<Unit> o;
    public View p;
    public View q;
    public final Lazy r;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "LiveSettingRoomIntroduceWidget";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        C1441520nVT.LIZIZ();
        return R.layout.__res_0x7f0d3e6f;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LiveSettingRoomIntroduceWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        s = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        if (!LivePluginProperties.HAS_CLICKED_ROOM_INTRO_SETTING.LIZ().booleanValue()) {
            View view = this.q;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
                return;
            }
            return;
        }
        View view2 = this.q;
        if (view2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(view2);
    }

    public final void uh() {
        Long l;
        this.o.invoke();
        if (this.context instanceof FragmentActivity) {
            LiveMode value = Ig().gl1().getValue();
            Lazy lazy = this.r;
            KProperty<Object>[] kPropertyArr = s;
            CategoryNode value2 = ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(lazy, this, kPropertyArr[0])).kl1().getValue();
            if (value2 != null) {
                l = value2.categoryId;
            } else {
                l = null;
            }
            IMiddlewareBroadcastService iMiddlewareBroadcastService = (IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class);
            Context context = this.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            iMiddlewareBroadcastService.openRoomIntroDialog((FragmentActivity) context, null, value, l, ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.r, this, kPropertyArr[0])).Hl1().getValue(), new ALambdaS914S0100000_30(this, 342), new ALambdaS914S0100000_30(this, 343));
            C1441490nVQ c1441490nVQ = this.j;
            if (c1441490nVQ != null) {
                c1441490nVQ.LJIILL(!LivePluginProperties.HAS_CLICKED_ROOM_INTRO_SETTING.LIZ().booleanValue(), false);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("action_type", "click");
            linkedHashMap.put("request_page", "live_start");
            linkedHashMap.putAll(C1441520nVT.LJFF(this.i, "live_take_page", Ig().gl1().getValue()));
            if (C1441540nVV.LIZ().booleanValue()) {
                C2359291HGy.LIZLLL().sendLog("livesdk_room_detail_setting", linkedHashMap, new Object[0]);
            }
        }
    }

    public LiveSettingRoomIntroduceWidget(Function0<Unit> onShowPicker) {
        Intrinsics.checkNotNullParameter(onShowPicker, "onShowPicker");
        this.o = onShowPicker;
        this.r = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup = this.containerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wga);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.wf3);
        }
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C1441520nVT.LIZIZ();
        this.i = "setting_panel";
        IPreviewWidget.DefaultImpls.LJ(this, new ALambdaS861S0100000_30(this, 262));
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        super.onLoad(objArr);
        if (C1441540nVV.LIZIZ()) {
            if (C1441540nVV.LIZJ()) {
                th();
            }
            Lg(new ALambdaS914S0100000_30(this, 344));
            Kg(new ALambdaS861S0100000_30(this, 263));
            return;
        }
        View view = this.p;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 250));
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(0);
    }
}
