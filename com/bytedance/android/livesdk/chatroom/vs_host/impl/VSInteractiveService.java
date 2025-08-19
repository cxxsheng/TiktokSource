package com.bytedance.android.livesdk.chatroom.vs_host.impl;

import X.AbstractC1625090sHY;
import X.C04YG;
import X.C06NX;
import X.C06XK;
import X.C06YB;
import X.C07VH;
import X.C07YC;
import X.C1587250rIW;
import X.C1615840s2d;
import X.C1624930sHI;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C1634230sWI;
import X.C1712706gU;
import X.C1712906gW;
import X.C1718006hL;
import X.C1906107Rw;
import X.C2359291HGy;
import X.C274770Aj2;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1684206bt;
import X.InterfaceC1923107Yk;
import X.InterfaceC918970Zue;
import Y.AConsumerS117S0100000_30;
import Y.AObjectS296S0100000_3;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.business.AnnieBusinessUtil;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.anniex.web.api.AnnieXWebApi;
import com.bytedance.android.anniex.web.api.AnnieXWebModelBuilder;
import com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle;
import com.bytedance.android.anniex.web.model.AnnieXWebModel;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.lynx.api.AbsJsb2MethodFinder;
import com.bytedance.android.live.lynx.api.Jsb2MethodFinder;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.utils.SafeGetPlayerClient;
import com.bytedance.android.live.room.api.messagewindow.builder.card.CardMountingsBuilder;
import com.bytedance.android.live.room.api.messagewindow.identity.CardTypeAndPriority;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.landscape.ILandscapeSpiltManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.LogValueMapUtil;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IBannerInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.sdk.xbridge.cn.platform.web.WebBDXBridge;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class VSInteractiveService implements C07VH, InterfaceC1923107Yk {
    @Override // X.InterfaceC1923107Yk
    public final void LJIILL() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1923107Yk
    public final boolean LJIIIIZZ() {
        return C07YC.LIZLLL();
    }

    @Override // X.InterfaceC1923107Yk
    public final Jsb2MethodFinder LJIILIIL() {
        return new Jsb2MethodFinder();
    }

    @Override // X.InterfaceC1923107Yk
    public final boolean LJIJ() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0oes
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @Override // X.InterfaceC1923107Yk
    public final MutableLiveData<String> getSeiUpdate() {
        IRoomEventHub eventHub;
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null && (eventHub = currentClient.getEventHub()) != null) {
            return eventHub.getSeiUpdate();
        }
        return null;
    }

    @Override // X.InterfaceC1923107Yk
    public final SSWebView LIZJ(Object obj) {
        AnnieXWebKit annieXWebKit;
        if (!(obj instanceof AnnieXWebKit) || (annieXWebKit = (AnnieXWebKit) obj) == null) {
            return null;
        }
        return annieXWebKit.getWebView();
    }

    @Override // X.InterfaceC1923107Yk
    public final void LJFF(final AObjectS296S0100000_3 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        LivePlatformPlayerManager.safeCurrentClient(new SafeGetPlayerClient() { // from class: X.0ZVl
            @Override // com.bytedance.android.live.platformplayer.utils.SafeGetPlayerClient
            public final void onGet(ILivePlayerClient iLivePlayerClient) {
                action.invoke(iLivePlayerClient.getEventHub());
            }
        });
    }

    @Override // X.InterfaceC1923107Yk
    public final void LJIJI(Object obj) {
        AnnieXWebKit annieXWebKit;
        if ((obj instanceof AnnieXWebKit) && (annieXWebKit = (AnnieXWebKit) obj) != null) {
            annieXWebKit.destroy();
        }
    }

    @Override // X.InterfaceC1923107Yk
    public final InterfaceC1162204Zt<Boolean> LJIIJJI(DataCenter dataCenter) {
        C06XK c06xkProvideVSPlayerViewControlService;
        C06YB c06ybProvideContext;
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(dataCenter)) != null && (c06ybProvideContext = c06xkProvideVSPlayerViewControlService.provideContext()) != null) {
            return c06ybProvideContext.cl1();
        }
        return null;
    }

    @Override // X.InterfaceC1923107Yk
    public final void LJIIZILJ(DataCenter dataCenter) {
        int iHashCode;
        if (dataCenter != null) {
            iHashCode = dataCenter.hashCode();
        } else {
            iHashCode = 0;
        }
        C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(iHashCode));
        if (c1631206KdLIZ != null) {
            c1631206KdLIZ.LIZIZ(new C1587250rIW(true, false, "activity_interactive"));
        }
    }

    @Override // X.InterfaceC1923107Yk
    public final void LJIJJ(Window window) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) | 2 | 512);
        }
    }

    @Override // X.InterfaceC1923107Yk
    public final InterfaceC1162204Zt<Boolean> LJII(DataCenter dataCenter) {
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        C1718006hL c1718006hLProvideContext;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(dataCenter)) != null && (c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(dataCenter)) != null) {
            return c1718006hLProvideContext.ql1();
        }
        return null;
    }

    @Override // X.InterfaceC1923107Yk
    public final Disposable LJIL(Function1<? super String, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C1712706gU.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS887S0100000_3(action, (Function1<? super C1906107Rw, Unit>) 689), 495));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // X.InterfaceC1923107Yk
    public final Map<String, String> LJJ(DataCenter dataCenter) {
        HashMap map = new HashMap();
        if (dataCenter == null) {
            return map;
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        ILiveLogFilter filter = iLiveLoggerLIZLLL.getFilter(C274770Aj2.class);
        if (filter != null) {
            filter.filter(map);
        }
        ILiveLogFilter filter2 = iLiveLoggerLIZLLL.getFilter(Room.class);
        if (filter2 != null) {
            filter2.filter(map);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) entry.getKey(), (CharSequence) "vs", false, 2, (Object) null)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return MapsKt__MapsKt.toMutableMap(linkedHashMap);
    }

    @Override // X.InterfaceC1923107Yk
    public final Uri LJIILJJIL(Uri uri, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return C1712906gW.LIZ(uri, dataCenter);
    }

    @Override // X.InterfaceC1923107Yk
    public final void LJIIIZ(Object obj, Object obj2) {
        WebBDXBridge webBdxBridge;
        if ((obj2 instanceof AbsJsb2MethodFinder) && (obj instanceof AnnieXWebKit) && (webBdxBridge = ((AnnieXWebKit) obj).getWebBdxBridge()) != null) {
            webBdxBridge.addCustomMethodFinder((MethodFinder) obj2, 0);
        }
    }

    @Override // X.InterfaceC1923107Yk
    public final void dataMapping(String str, String str2, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        LogValueMapUtil.dataMapping(str, str2, map);
    }

    @Override // X.InterfaceC1923107Yk
    public final void LIZ(Object obj, Object obj2, String eventName) {
        AnnieXWebKit annieXWebKit;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if ((obj instanceof AnnieXWebKit) && (annieXWebKit = (AnnieXWebKit) obj) != null) {
            annieXWebKit.sendEvent(eventName, obj2);
        }
    }

    @Override // X.InterfaceC1923107Yk
    public final void LJIILLIIL(BaseStatelessMethod method, Object obj, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        if (obj instanceof AbsJsb2MethodFinder) {
            AbsJsb2MethodFinder.registerMethod$default((AbsJsb2MethodFinder) obj, name, method, (ContextProviderFactory) null, 4, (Object) null);
        }
    }

    @Override // X.InterfaceC1923107Yk
    public final HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle lifeCycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        return ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).getHybridCard(context, uri, lifeCycle);
    }

    @Override // X.InterfaceC1923107Yk
    public final void LJIIJ(DataCenter dataCenter, CompositeDisposable compositeDisposable, Function0<Unit> action) {
        PropertyOwner state;
        Disposable disposableSubscribe;
        InterfaceC1162704Zy<ILandscapeSpiltManager> interfaceC1162704ZyLo1;
        Intrinsics.checkNotNullParameter(action, "action");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        ILandscapeSpiltManager value = null;
        if (roomContextLIZLLL != null && (interfaceC1162704ZyLo1 = roomContextLIZLLL.lo1()) != null) {
            value = interfaceC1162704ZyLo1.getValue();
        }
        if ((value instanceof ILandscapeSpiltManager) && value != null && (state = value.getState()) != null && (disposableSubscribe = state.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS887S0100000_3(action, (Function0<Unit>) 690), 495))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
    }

    @Override // X.InterfaceC1923107Yk
    public final AbstractC1625090sHY LIZLLL(final boolean z, final DataCenter dataCenter, final Function0 function0, final Function0 function02) {
        C06NX c06nxCardBuilder;
        C1624930sHI c1624930sHILIZ;
        IMsgWindowService iMsgWindowService = (IMsgWindowService) ServiceManager.getService(IMsgWindowService.class);
        if (iMsgWindowService != null && (c06nxCardBuilder = iMsgWindowService.cardBuilder()) != null && (c1624930sHILIZ = c06nxCardBuilder.LIZ(new Function1<CardMountingsBuilder, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.vs_host.impl.VSInteractiveService$getInteractiveCard$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CardMountingsBuilder cardMountingsBuilder) {
                CardTypeAndPriority cardTypeAndPriority;
                CardMountingsBuilder assemble = cardMountingsBuilder;
                Intrinsics.checkNotNullParameter(assemble, "$this$assemble");
                if (z) {
                    cardTypeAndPriority = CardTypeAndPriority.VSEpisodeInteract;
                } else {
                    cardTypeAndPriority = CardTypeAndPriority.PaidLiveInteract;
                }
                CardMountingsBuilder.LIZ(assemble, dataCenter, cardTypeAndPriority.getType(), cardTypeAndPriority.getPriority(), null, 24);
                assemble.LJI = new ALambdaS505S0200000_32(function0, function02, (Function0<Unit>) 87);
                return Unit.INSTANCE;
            }
        })) != null) {
            return c1624930sHILIZ.LIZIZ();
        }
        return null;
    }

    @Override // X.InterfaceC1923107Yk
    public final AnnieXWebKit LIZIZ(Context context, Uri uri, Object obj, Map commonGlobalProps, final Function1 function1, final Function2 function2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(commonGlobalProps, "commonGlobalProps");
        if (!(obj instanceof AbsJsb2MethodFinder)) {
            return null;
        }
        String queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri, "url");
        if (TextUtils.isEmpty(queryParameterSafely)) {
            return null;
        }
        ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).initAnnie();
        AnnieBusinessUtil.INSTANCE.initBulletSDK(context, uri, "LiveInteractiveHelper");
        AnnieX.INSTANCE.ensureLynxInitialized(context);
        AnnieXWebModel annieXWebModelLIZIZ = AnnieXWebModelBuilder.LIZIZ(new AnnieXWebModelBuilder(null, "webcast", null, 5, null), String.valueOf(queryParameterSafely), commonGlobalProps, 112);
        AnnieXWebKit annieXWebKitCreateWebView = AnnieXWebApi.INSTANCE.createWebView(context, "webcast");
        MethodFinder methodFinder = (MethodFinder) obj;
        WebBDXBridge webBdxBridge = annieXWebKitCreateWebView.getWebBdxBridge();
        if (webBdxBridge != null) {
            webBdxBridge.addCustomMethodFinder(methodFinder, 0);
        }
        annieXWebKitCreateWebView.loadUri(context, new IAnnieXWebLifecycle(function1, function2) { // from class: X.0N9a
            public final Function1<Object, Unit> LIZ;
            public final Function2<String, Throwable, Unit> LIZIZ;

            @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
            public final void onLoadStart(String str, WebView webView) {
            }

            @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
            public final void onRuntimeReady(String str, WebView webView) {
            }

            @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
            public final void onViewDestroy(String str, WebView webView, Throwable th) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZ = function1;
                this.LIZIZ = function2;
            }

            @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
            public final void onLoadUriSuccess(String str, WebView webView) {
                Function1<Object, Unit> function12 = this.LIZ;
                if (function12 != null) {
                    function12.invoke(webView);
                }
            }

            @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
            public final void onLoadFail(String str, WebView webView, Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function2<String, Throwable, Unit> function22 = this.LIZIZ;
                if (function22 != null) {
                    function22.invoke(str, e);
                }
            }
        }, annieXWebModelLIZIZ, new ContextProviderFactory());
        return annieXWebKitCreateWebView;
    }

    @Override // X.InterfaceC1923107Yk
    public final void LJJI(DataCenter dataCenter, IRoom room, C1615840s2d c1615840s2d, LifecycleOwner lifecycleOwner, Function1<? super IBannerInfo, Unit> onBannerData, final Function1<? super Throwable, Unit> onBannerDataError, Function0<Unit> onBannerObservableEmpty) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(onBannerData, "onBannerData");
        Intrinsics.checkNotNullParameter(onBannerDataError, "onBannerDataError");
        Intrinsics.checkNotNullParameter(onBannerObservableEmpty, "onBannerObservableEmpty");
        Intrinsics.checkNotNull(dataCenter);
        InterfaceC1684206bt interfaceC1684206bt = (InterfaceC1684206bt) dataCenter.get("data_in_room_banner_manager", (String) null);
        if (interfaceC1684206bt != null) {
            Observable observableLIZ = interfaceC1684206bt.LIZ(7, room.getRoomId());
            if (observableLIZ != null) {
                ((InterfaceC918970Zue) observableLIZ.as(C1634230sWI.LJFF(lifecycleOwner))).LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS505S0200000_32(c1615840s2d, (C1615840s2d) onBannerData, (Function1<? super IBannerInfo, Unit>) 88), 495), new AConsumerS117S0100000_30((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.vs_host.impl.VSInteractiveService$observeBannerDataChange$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        Throwable th2 = th;
                        Function1<Throwable, Unit> function1 = onBannerDataError;
                        Intrinsics.checkNotNull(th2);
                        function1.invoke(th2);
                        return Unit.INSTANCE;
                    }
                }, 495));
                return;
            }
            return;
        }
        onBannerObservableEmpty.invoke();
    }
}
