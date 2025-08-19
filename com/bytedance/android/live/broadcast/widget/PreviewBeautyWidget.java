package com.bytedance.android.live.broadcast.widget;

import X.C06XQ;
import X.C07OV;
import X.C1139304Qy;
import X.C1424990n4o;
import X.C1430690nE0;
import X.C1431860nFt;
import X.C1434120nJX;
import X.C1434270nJm;
import X.C1435400nLb;
import X.C1436040nMd;
import X.C1436560nNT;
import X.C1441490nVQ;
import X.C1441520nVT;
import X.C1621630sBy;
import X.C280670AsY;
import X.C289910BHu;
import X.InterfaceC1432320nGd;
import X.InterfaceC1433310nIE;
import X.InterfaceC1433380nIL;
import X.InterfaceC1437960nPj;
import X.InterfaceC1445080nbD;
import Y.AConsumerS117S0100000_30;
import Y.ADListenerS714S0100000_30;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.broadcast.widget.PreviewBeautyWidget;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.effect.LiveBeautifyDialogFragment;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.beauty.feedback.PreviewBeautyFeedbackManager;
import com.bytedance.android.live.effect.template.BeautifyTemplate;
import com.bytedance.android.live.effect.view.EffectLivePreviewActivityProxy;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

@ToolAreaItem(key = "BEAUTY")
/* loaded from: classes25.dex */
public final class PreviewBeautyWidget extends AbsPreviewWidget implements InterfaceC1437960nPj {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f5675t;
    public EffectLivePreviewActivityProxy p;
    public final Lazy q = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveEventViewModel.class);
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 45));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(318));

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewBeautyWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d437d;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a142";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC1437960nPj
    public final void QL() {
        zh("live_take_preview");
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewBeautyWidget.class, "eventViewModel", "getEventViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveEventViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        f5675t = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C280670AsY c280670AsYLIZIZ;
        C1436560nNT<Integer> c1436560nNT;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type;
        Integer numLIZ;
        super.onCreate();
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PREVIEW_BEAUTY_SHOW_STATE;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_PREVIEW_MAKEUP_SHOW_STATE;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, bool);
        PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_PREVIEW_FILTER_SHOW_STATE;
        pluginProperty3.getClass();
        C289910BHu.LJ(pluginProperty3, bool);
        View view = (View) this.r.getValue();
        if (view != null) {
            Boolean boolLIZ = LivePluginProperties.LIVE_BEAUTIFY_ENTRY_DOT_SHOW.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "isDotVisible(...)");
            UtilityKotlinExtentionsKt.LJJII(view, boolLIZ.booleanValue());
        }
        this.k = new ALambdaS914S0100000_30(this, 365);
        IPreviewWidget.DefaultImpls.LJ(this, new ALambdaS861S0100000_30(this, 284));
        this.l = new ALambdaS861S0100000_30(this, 285);
        if (Intrinsics.areEqual(C1436040nMd.LIZ.getValue().LIZJ(), Boolean.TRUE) && (numLIZ = (c1436560nNT = InterfaceC1432320nGd.LJJJI).LIZ((liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT))) != null && numLIZ.intValue() == 2) {
            c1436560nNT.LIZJ(liveEffectContextFactoryDelegate$Type, 3);
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.0BlU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        HashMap map = new HashMap();
                        map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                        map.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
                        C2359291HGy.LIZLLL().sendLog("livesdk_no_filter_notice_show", map, new Object[0]);
                        InterfaceC1616790s4A<C1443250nYG> interfaceC1616790s4ANl1 = this.a.Jg().nl1();
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a7b0);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        interfaceC1616790s4ANl1.LIZ(new C1443250nYG("BEAUTY", true, strLJJIII));
                        final PreviewBeautyWidget previewBeautyWidget = this.a;
                        ViewGroup viewGroup2 = previewBeautyWidget.containerView;
                        if (viewGroup2 != null) {
                            TimonTransmit.android_view_View_postDelayed(viewGroup2, new Runnable() { // from class: X.0BlV
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    previewBeautyWidget.Jg().nl1().LIZ(new C1443250nYG("BEAUTY", false, ""));
                                }
                            }, 5000L);
                        }
                    }
                }, 2000L);
            }
        }
        getCompositeDisposable().add(RxBus.LIZJ().LIZIZ(C1430690nE0.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 366), 184)));
        Disposable disposableSubscribe = Jg().dl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(85), 184));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null && (c280670AsYLIZIZ = interfaceC1445080nbD.LIZIZ()) != null) {
            c280670AsYLIZIZ.LIZ(InterfaceC1437960nPj.class, this);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        int i;
        Sticker value;
        if (liveMode == null) {
            i = -1;
        } else {
            i = C1139304Qy.LIZ[liveMode.ordinal()];
        }
        if (i == 1) {
            PreviewWidgetContext previewWidgetContextJg = Jg();
            if (previewWidgetContextJg != null && (value = previewWidgetContextJg.el1().getValue()) != null) {
                List<String> list = LiveEffectContext.LJII;
                LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
                ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ();
                String str = C1431860nFt.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PreviewBeautyWidget");
                sb.append("_onLiveModeChange");
                iLiveEffectComposerManagerLIZ.removeCurrentPanelSticker(str, StringBuilderCache.release(sb));
                ILiveEffectComposerManager iLiveEffectComposerManagerLIZ2 = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PreviewBeautyWidget");
                sb2.append("_onLiveModeChange");
                iLiveEffectComposerManagerLIZ2.addCurrentSticker(str, value, StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        PreviewWidgetContext previewWidgetContextJg2 = Jg();
        if (previewWidgetContextJg2 == null || previewWidgetContextJg2.el1().getValue() == null) {
            return;
        }
        List<String> list2 = LiveEffectContext.LJII;
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ3 = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ();
        String str2 = C1431860nFt.LIZJ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("PreviewBeautyWidget");
        sb3.append("_onLiveModeChange");
        iLiveEffectComposerManagerLIZ3.removeCurrentPanelSticker(str2, StringBuilderCache.release(sb3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zh(String str) {
        PreviewBeautyFeedbackManager previewBeautyFeedbackManager;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        C1424990n4o.LIZ = str;
        if (!C06XQ.LIZ()) {
            return;
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_BEAUTIFY_ENTRY_DOT_SHOW;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        View view = (View) this.r.getValue();
        if (view != null) {
            Boolean boolLIZ = pluginProperty.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "isDotVisible(...)");
            UtilityKotlinExtentionsKt.LJJII(view, boolLIZ.booleanValue());
        }
        C1441490nVQ c1441490nVQ = this.h;
        if (c1441490nVQ != null) {
            Boolean boolLIZ2 = pluginProperty.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ2, "isDotVisible(...)");
            c1441490nVQ.LJIILL(boolLIZ2.booleanValue(), true);
        }
        if (!NetworkUtils.isNetworkAvailable(C1621630sBy.LJI())) {
            ToastUtil.centerToast(R.string.__res_0x7f11af72);
            return;
        }
        ((StartLiveEventViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.q, this, f5675t[0])).bl1().postValue(2);
        EffectLivePreviewActivityProxy effectLivePreviewActivityProxy = this.p;
        if (effectLivePreviewActivityProxy != null) {
            Map previewLogParamsMap = C1441520nVT.LJFF(this.g, str, Jg().gl1().getValue());
            ADListenerS714S0100000_30 aDListenerS714S0100000_30 = new ADListenerS714S0100000_30(this, 9);
            BeautifyTemplate template = C1434270nJm.LIZ(Jg().gl1().getValue());
            if (LiveEffectSettings.LIVE_EFFECT_BEAUTY_FEEDBACK_CONFIG.getValue().LIZ()) {
                previewBeautyFeedbackManager = (PreviewBeautyFeedbackManager) this.s.getValue();
            } else {
                previewBeautyFeedbackManager = null;
            }
            Intrinsics.checkNotNullParameter(previewLogParamsMap, "previewLogParamsMap");
            Intrinsics.checkNotNullParameter(template, "template");
            List<String> list = LiveEffectContext.LJII;
            LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
            C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LJII().sendLog("takepage_beauty_icon_click", new HashMap<>());
            if (C07OV.LIZ.getValue().booleanValue()) {
                InterfaceC1433380nIL interfaceC1433380nILLJII = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LJII();
                HashMap map = new HashMap();
                Object obj = previewLogParamsMap.get("event_page");
                if (obj == null) {
                    obj = "live_take_page";
                }
                map.put("event_page", obj);
                map.putAll(previewLogParamsMap);
                interfaceC1433380nILLJII.sendLog("livesdk_anchor_beauty_click", map);
            }
            effectLivePreviewActivityProxy.f = aDListenerS714S0100000_30;
            InterfaceC1433310nIE interfaceC1433310nIELIZIZ = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZIZ();
            FragmentActivity fragmentActivity = effectLivePreviewActivityProxy.a;
            template.LIZJ = new C1434120nJX(System.currentTimeMillis(), 0);
            LiveBeautifyDialogFragment liveBeautifyDialogFragmentLJIILJJIL = interfaceC1433310nIELIZIZ.LJIILJJIL(fragmentActivity, template, "live_take_page", previewBeautyFeedbackManager);
            if (liveBeautifyDialogFragmentLJIILJJIL != null) {
                liveBeautifyDialogFragmentLJIILJJIL.setOnDismissListener(new ADListenerS714S0100000_30(effectLivePreviewActivityProxy, 17));
            }
        }
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).monitorPerformance("beauty");
        ((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).justReportRoomEvent(9, 0L, 11, "");
    }
}
