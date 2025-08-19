package com.bytedance.android.live.broadcast.widget;

import X.C0C7G;
import X.C1441490nVQ;
import X.C1441560nVX;
import X.C1441580nVZ;
import X.C1461850o2G;
import X.C1461910o2M;
import X.C18485075s;
import X.C2359291HGy;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.model.OpenPlatformMgInfoModel;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

@ToolAreaItem(key = "LITTLE_GAME")
/* loaded from: classes25.dex */
public final class PreviewLittleGameWidget extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final Lazy p = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    public final Lazy q = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveEventViewModel.class);

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewLittleGameWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3887;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final StartLiveViewModel zh() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.p, this, r[0]);
    }

    public final void Bh() {
        IOpenPlatformMgAnchorService iOpenPlatformMgAnchorService = (IOpenPlatformMgAnchorService) ServiceManager.getService(IOpenPlatformMgAnchorService.class);
        if (iOpenPlatformMgAnchorService != null) {
            Context context = this.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            iOpenPlatformMgAnchorService.previewItemClick(context);
        }
        C1441490nVQ c1441490nVQ = this.h;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIILL(false, true);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final Map<String, String> pc() {
        Map<String, String> miniGameAppCommonLogMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IOpenPlatformMgAnchorService iOpenPlatformMgAnchorService = (IOpenPlatformMgAnchorService) ServiceManager.getService(IOpenPlatformMgAnchorService.class);
        if (iOpenPlatformMgAnchorService != null && (miniGameAppCommonLogMap = iOpenPlatformMgAnchorService.getMiniGameAppCommonLogMap()) != null) {
            linkedHashMap.putAll(miniGameAppCommonLogMap);
        }
        linkedHashMap.putAll(Ah());
        return linkedHashMap;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final Map<String, String> qc() {
        Map<String, String> miniGameAppCommonLogMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IOpenPlatformMgAnchorService iOpenPlatformMgAnchorService = (IOpenPlatformMgAnchorService) ServiceManager.getService(IOpenPlatformMgAnchorService.class);
        if (iOpenPlatformMgAnchorService != null && (miniGameAppCommonLogMap = iOpenPlatformMgAnchorService.getMiniGameAppCommonLogMap()) != null) {
            linkedHashMap.putAll(miniGameAppCommonLogMap);
        }
        linkedHashMap.putAll(Ah());
        return linkedHashMap;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewLittleGameWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PreviewLittleGameWidget.class, "startLiveEventViewModel", "getStartLiveEventViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveEventViewModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void Ch() {
        Map<String, String> miniGameAppCommonLogMap;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IOpenPlatformMgAnchorService iOpenPlatformMgAnchorService = (IOpenPlatformMgAnchorService) ServiceManager.getService(IOpenPlatformMgAnchorService.class);
        if (iOpenPlatformMgAnchorService != null && (miniGameAppCommonLogMap = iOpenPlatformMgAnchorService.getMiniGameAppCommonLogMap()) != null) {
            linkedHashMap.putAll(miniGameAppCommonLogMap);
        }
        linkedHashMap.putAll(Ah());
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck("livesdk_takepage_micro_game_show", false, linkedHashMap, new Object[0]);
    }

    public final Map<String, String> Ah() {
        String string;
        String string2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        OpenPlatformMgInfoModel value = Jg().il1().getValue();
        if (value != null) {
            String appId = value.getAppId();
            String str = "";
            if (appId == null) {
                appId = "";
            }
            linkedHashMap.put("mp_id", appId);
            String appName = value.getAppName();
            if (appName == null) {
                appName = "";
            }
            linkedHashMap.put("mp_name", appName);
            String gameType = value.getGameType();
            if (gameType == null) {
                gameType = "";
            }
            linkedHashMap.put("game_type", gameType);
            String taskId = value.getTaskId();
            if (taskId == null) {
                taskId = "";
            }
            linkedHashMap.put("task_id", taskId);
            String panelFrom = value.getPanelFrom();
            if (panelFrom == null) {
                panelFrom = "";
            }
            linkedHashMap.put("panel_from", panelFrom);
            Integer entranceFrom = value.getEntranceFrom();
            if (entranceFrom == null || (string = entranceFrom.toString()) == null) {
                string = "";
            }
            linkedHashMap.put("entrance_from", string);
            Integer bidType = value.getBidType();
            if (bidType != null && (string2 = bidType.toString()) != null) {
                str = string2;
            }
            linkedHashMap.put("bid_type", str);
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        OpenPlatformMgInfoModel openPlatformMg;
        InterfaceC1162304Zu interfaceC1162304Zu;
        super.onCreate();
        PreviewSourceParam value = zh().Vl1().getValue();
        if (value != null) {
            openPlatformMg = value.getOpenPlatformMg();
        } else {
            openPlatformMg = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mgInfoModel=");
        sb.append(openPlatformMg);
        ALogger.d("PreviewLittleGameWidget", StringBuilderCache.release(sb));
        if (openPlatformMg == null) {
            ALogger.d("PreviewLittleGameWidget", "OpenPlatformMgInfoModel is null");
            if (!C1441560nVX.LIZ.getValue().booleanValue()) {
                ALogger.i("PreviewLittleGameWidget", "hide PreviewLittleGameWidget");
                dc();
                return;
            }
        }
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C1441580nVZ.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 404), 193), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(39), 193));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        IOpenPlatformMgAnchorService iOpenPlatformMgAnchorService = (IOpenPlatformMgAnchorService) ServiceManager.getService(IOpenPlatformMgAnchorService.class);
        if (iOpenPlatformMgAnchorService != null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            LifecycleObserver previewMiniGameWidgetLifecycleObserver = iOpenPlatformMgAnchorService.getPreviewMiniGameWidgetLifecycleObserver(context, this.containerView, zh().Vl1().getValue());
            if (previewMiniGameWidgetLifecycleObserver != null) {
                getLifecycle().addObserver(previewMiniGameWidgetLifecycleObserver);
                C1461850o2G.o.getClass();
                C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                if (c1461850o2GLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1461850o2GLIZ.c.LIZ(c1461850o2GLIZ, C1461850o2G.p[0])) != null) {
                    interfaceC1162304Zu.setValue(C0C7G.LIZ(Jg().gl1().getValue()));
                }
            }
        }
        this.k = new ALambdaS914S0100000_30(this, 405);
        this.l = new ALambdaS861S0100000_30(this, 296);
        IPreviewWidget.DefaultImpls.LJ(this, new ALambdaS555S0200000_30(openPlatformMg, this, 20));
        IPreviewWidget.DefaultImpls.LIZ(this, DataContextExtensionKt.LIZIZ(Jg().il1(), new ALambdaS914S0100000_30(this, 402)));
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IBrowserService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) iServiceLJIIJ;
        Observable<C18485075s> observableObserveOn = iBaseBrowserService.registerJsEventSubscriber("live_mg_mount_game").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        Disposable disposableLJII = RxUtilKt.LJII(observableObserveOn, new ALambdaS914S0100000_30(this, 406));
        Intrinsics.checkNotNullExpressionValue(disposableLJII, "subscribeOnErrorNoOp(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableLJII);
        Observable<C18485075s> observableObserveOn2 = iBaseBrowserService.registerJsEventSubscriber("live_mg_unmount_game").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn2, "observeOn(...)");
        Disposable disposableLJII2 = RxUtilKt.LJII(observableObserveOn2, new ALambdaS914S0100000_30(this, 407));
        Intrinsics.checkNotNullExpressionValue(disposableLJII2, "subscribeOnErrorNoOp(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableLJII2);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        C1461850o2G.o.getClass();
        C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
        if (c1461850o2GLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1461850o2GLIZ.c.LIZ(c1461850o2GLIZ, C1461850o2G.p[0])) != null) {
            interfaceC1162304Zu.setValue(C0C7G.LIZ(liveMode));
        }
        if (liveMode != null && cc() == 0) {
            if (liveMode == LiveMode.AUDIO || liveMode == LiveMode.SCREEN_RECORD || liveMode == LiveMode.VIDEO) {
                Ch();
            }
        }
    }

    public final void Dh(OpenPlatformMgInfoModel openPlatformMgInfoModel, boolean z) {
        String taskId;
        IOpenPlatformMgAnchorService iOpenPlatformMgAnchorService;
        InterfaceC1162704Zy<OpenPlatformMgInfoModel> interfaceC1162704ZyEl1;
        OpenPlatformMgInfoModel openPlatformMg;
        PreviewSourceParam value = zh().Vl1().getValue();
        String taskId2 = null;
        if (value != null && (openPlatformMg = value.getOpenPlatformMg()) != null) {
            taskId = openPlatformMg.getTaskId();
        } else {
            taskId = null;
        }
        Jg().il1().setValue(openPlatformMgInfoModel);
        PreviewSourceParam value2 = zh().Vl1().getValue();
        if (value2 != null) {
            value2.setOpenPlatformMg(openPlatformMgInfoModel);
        }
        C1461850o2G.o.getClass();
        C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
        if (c1461850o2GLIZ != null && (interfaceC1162704ZyEl1 = c1461850o2GLIZ.el1()) != null) {
            interfaceC1162704ZyEl1.setValue(openPlatformMgInfoModel);
        }
        if (!z && (iOpenPlatformMgAnchorService = (IOpenPlatformMgAnchorService) ServiceManager.getService(IOpenPlatformMgAnchorService.class)) != null) {
            if (openPlatformMgInfoModel != null) {
                taskId2 = openPlatformMgInfoModel.getTaskId();
            }
            iOpenPlatformMgAnchorService.previewSwitchTask(taskId, taskId2);
        }
        Ch();
    }
}
