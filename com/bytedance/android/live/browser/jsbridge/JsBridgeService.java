package com.bytedance.android.live.browser.jsbridge;

import X.AbstractC1419370mvk;
import X.C0QFR;
import X.C1417560msp;
import X.C1421140myb;
import X.C1421150myc;
import X.C1421400mz1;
import X.C1422770n1E;
import X.C1425590n5m;
import X.C1426570n7M;
import X.C1426970n80;
import X.C1744406lb;
import X.C18485075s;
import X.C1HF6;
import X.C296890Bdc;
import X.C297670Bes;
import X.C297680Bet;
import X.C297700Bev;
import X.C930250aCq;
import X.C937440aOR;
import X.InterfaceC1426180n6j;
import X.InterfaceC1426560n7L;
import X.InterfaceC1426920n7v;
import X.InterfaceC945780abt;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import com.bytedance.android.annie.api.bridge.FragmentStateFulProvider;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.bridge.RegisterPolicy;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.live.browser.jsbridge.newmethods.AlertMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.CallPhoneMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.DialogMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import io.reactivex.Observable;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class JsBridgeService implements InterfaceC1426560n7L {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(256));

    @Override // X.InterfaceC1426560n7L
    public final void initPermissionCheck() {
        LJ().initPermissionCheck();
    }

    @Override // X.InterfaceC1426560n7L
    public final void initTTLiveSdkJsb() {
        LJ().initTTLiveSdkJsb();
    }

    @Override // X.InterfaceC1426560n7L
    public final void registerDataShare() {
        LJ().registerDataShare();
    }

    public final IJsBridgeAssistService LJ() {
        return (IJsBridgeAssistService) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1426560n7L
    public final Collection<AbstractC1419370mvk> getFactoryCollection() {
        return LJ().getFactoryCollection();
    }

    @Override // X.InterfaceC1426560n7L
    public final List<String> getSafeHostList() {
        return LJ().getSafeHostList();
    }

    @Override // X.InterfaceC1426560n7L
    public final <T extends LiveRecyclableWidget> Class<T> provideBridgeSupportWidgetClass() {
        return LJ().provideBridgeSupportWidgetClass();
    }

    @Override // X.InterfaceC1426560n7L
    public final Observable LIZIZ(C1421400mz1 annieFactory) {
        Intrinsics.checkNotNullParameter(annieFactory, "annieFactory");
        return LJ().registerAnnieFactory(annieFactory);
    }

    @Override // X.InterfaceC1426560n7L
    public final C1421150myc LIZJ(HybridDialog dialogFragment) {
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        return new C1421150myc(dialogFragment);
    }

    @Override // X.InterfaceC1426560n7L
    public final C1421140myb LIZLLL(HybridDialog dialogFragment) {
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        return new C1421140myb(null, dialogFragment);
    }

    @Override // X.InterfaceC1426560n7L
    public final InterfaceC1426180n6j getStorageProcessor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJ().getStorageProcessor(context);
    }

    @Override // X.InterfaceC1426560n7L
    public final BaseStatefulMethod<?, ?> provideClipMethod(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return LJ().provideClipMethod(view);
    }

    @Override // X.InterfaceC1426560n7L
    public final C0QFR provideGetLiveNtpTimeMethod(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new C0QFR();
    }

    @Override // X.InterfaceC1426560n7L
    public final BaseStatefulMethod<?, ?> provideRegisterMessageLatchMethod(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return LJ().provideRegisterMessageLatchMethod(dataCenter);
    }

    @Override // X.InterfaceC1426560n7L
    public final Map<String, BaseStatefulMethod.Provider> provideRegisterMessageMethodInFeed(MessageHub messageHub) {
        return LJ().provideRegisterMessageMethodInFeed(messageHub);
    }

    @Override // X.InterfaceC1426560n7L
    public final BaseStatefulMethod<?, ?> provideRegisterWRDSMethod(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return LJ().provideRegisterWRDSMethod(dataCenter);
    }

    @Override // X.InterfaceC1426560n7L
    public final Map<String, FragmentStateFulProvider<? extends BaseStatefulMethod<?, ?>>> provideStateFulFragmentMethods(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return LJ().provideStateFulFragmentMethods(fragment);
    }

    @Override // X.InterfaceC1426560n7L
    public final Observable<Unit> registerExternalMethodFactory(AbstractC1419370mvk factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return LJ().registerExternalMethodFactory(factory);
    }

    @Override // X.InterfaceC1426560n7L
    public final Observable<C18485075s> registerJsEventSubscriber(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return LJ().registerJsEventSubscriber(eventName);
    }

    @Override // X.InterfaceC1426560n7L
    public final <T> void sendEventToAllJsBridges(String event, T t2) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJ().sendEventToAllJsBridges(event, t2);
    }

    @Override // X.InterfaceC1426560n7L
    public final InterfaceC1426920n7v LIZ(String url, JSBridgeManager jsBridgeManager) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(jsBridgeManager, "jsBridgeManager");
        return LJ().getNewCurrentState(url, jsBridgeManager);
    }

    @Override // X.InterfaceC1426560n7L
    public final InterfaceC945780abt createJsBridgeManager(Activity activity, AbstractBridge bridgeImpl) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bridgeImpl, "bridgeImpl");
        return LJ().createJsBridgeManager(activity, bridgeImpl, 1);
    }

    @Override // X.InterfaceC1426560n7L
    public final void registerXBridgeMethods(IJSBridgeManager jsBridgeManager, String xBridgeRegisterStrategy) {
        Intrinsics.checkNotNullParameter(jsBridgeManager, "jsBridgeManager");
        Intrinsics.checkNotNullParameter(xBridgeRegisterStrategy, "xBridgeRegisterStrategy");
        LJ().registerXBridgeMethods(jsBridgeManager, xBridgeRegisterStrategy);
    }

    @Override // X.InterfaceC1426560n7L
    public final Map<String, BaseStatelessMethod<?, ?>> provideDefaultStatelessMethods(JsBridge2 jsBridge2, RegisterPolicy registerPolicy) {
        WebView webView;
        Intrinsics.checkNotNullParameter(registerPolicy, "registerPolicy");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        RegisterPolicy registerPolicy2 = RegisterPolicy.DEFAULT;
        if (registerPolicy == registerPolicy2 || registerPolicy == RegisterPolicy.SPECIFIED) {
            Pair[] pairArr = new Pair[1];
            if (jsBridge2 != null) {
                webView = jsBridge2.LIZIZ;
            } else {
                webView = null;
            }
            pairArr[0] = TuplesKt.to("webviewNavigation", new C1426970n80(webView));
            linkedHashMap.putAll(MapsKt__MapsKt.mutableMapOf(pairArr));
        }
        if (registerPolicy == registerPolicy2 || registerPolicy == RegisterPolicy.CACHEABLE) {
            linkedHashMap.put("getStorage", new C297670Bes());
            linkedHashMap.put("removeStorage", new C297680Bet());
            linkedHashMap.put("toast", new C1422770n1E());
            linkedHashMap.put("handleSharedKv", new C296890Bdc());
            linkedHashMap.put("isTeenMode", new C1417560msp());
            linkedHashMap.put("sendMonitor", new C937440aOR());
            linkedHashMap.put("sendLogV1", new C1744406lb());
            linkedHashMap.put("reportADLog", new C930250aCq());
            linkedHashMap.put("monitorLynx", new C1HF6());
            linkedHashMap.put("setBottomBannerVisibility", new C1426570n7M());
        }
        if (!C1425590n5m.LIZ.getValue().booleanValue()) {
            linkedHashMap.put("setStorage", new C297700Bev());
        }
        linkedHashMap.putAll(LJ().provideDefaultStatelessMethods(jsBridge2, registerPolicy));
        return linkedHashMap;
    }

    @Override // X.InterfaceC1426560n7L
    public final Map<String, BaseStatefulMethod.Provider> provideDefaultStatefulMethods(final JsBridge2 jsBridge2, RegisterPolicy registerPolicy) {
        Intrinsics.checkNotNullParameter(registerPolicy, "registerPolicy");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        RegisterPolicy registerPolicy2 = RegisterPolicy.DEFAULT;
        if (registerPolicy == registerPolicy2 || registerPolicy == RegisterPolicy.SPECIFIED) {
            linkedHashMap.putAll(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("appInfo", new BaseStatefulMethod.Provider() { // from class: X.0n6t
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    WebView webView;
                    JsBridge2 jsBridge22 = jsBridge2;
                    if (jsBridge22 != null) {
                        webView = jsBridge22.LIZIZ;
                    } else {
                        webView = null;
                    }
                    return new C1478470oT4(webView);
                }
            }), TuplesKt.to("fetch", new BaseStatefulMethod.Provider() { // from class: X.0n8T
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    WebView webView;
                    if (C1408440me7.LIZ.getValue().booleanValue()) {
                        return new FetchV3Method();
                    }
                    if (C1427280n8V.LIZ.getValue().booleanValue()) {
                        return new C1429510nC6();
                    }
                    JsBridge2 jsBridge22 = jsBridge2;
                    if (jsBridge22 != null) {
                        webView = jsBridge22.LIZIZ;
                    } else {
                        webView = null;
                    }
                    return new C1429530nC8(webView);
                }
            })));
        }
        if (registerPolicy == registerPolicy2 || registerPolicy == RegisterPolicy.CACHEABLE) {
            linkedHashMap.put("callPhone", new BaseStatefulMethod.Provider() { // from class: X.0n7E
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new CallPhoneMethod();
                }
            });
            linkedHashMap.put("makePhoneCall", new BaseStatefulMethod.Provider() { // from class: X.0n7F
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new CallPhoneMethod();
                }
            });
            linkedHashMap.put("showLoading", new BaseStatefulMethod.Provider() { // from class: X.0Bt0
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C306400Bsx();
                }
            });
            linkedHashMap.put("hideLoading", new BaseStatefulMethod.Provider() { // from class: X.0Bt2
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C306370Bsu();
                }
            });
            linkedHashMap.put("imageToast", new BaseStatefulMethod.Provider() { // from class: X.0mgl
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1410060mgj();
                }
            });
            linkedHashMap.put("handleNotificationSettings", new BaseStatefulMethod.Provider() { // from class: X.0mrg
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1416830mre();
                }
            });
            linkedHashMap.put("changePpeEnv", new BaseStatefulMethod.Provider() { // from class: X.0Bp2
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C303930Boy();
                }
            });
            linkedHashMap.put("vibrate", new BaseStatefulMethod.Provider() { // from class: X.0n6G
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C07NF();
                }
            });
            linkedHashMap.put("checkPermission", new BaseStatefulMethod.Provider() { // from class: X.0n72
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1427210n8O();
                }
            });
            linkedHashMap.put("requestPermission", new BaseStatefulMethod.Provider() { // from class: X.0n74
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1427170n8K();
                }
            });
            linkedHashMap.put("screenShotLocalTest", new BaseStatefulMethod.Provider() { // from class: X.0BmN
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C302280BmJ();
                }
            });
            linkedHashMap.put("app.showModal", new BaseStatefulMethod.Provider() { // from class: X.0n6w
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new AlertMethod();
                }
            });
            linkedHashMap.put("showModal", new BaseStatefulMethod.Provider() { // from class: X.0n6x
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new AlertMethod();
                }
            });
            linkedHashMap.put("showLeaveRoomDialog", new BaseStatefulMethod.Provider() { // from class: X.0n6y
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1426630n7S();
                }
            });
            linkedHashMap.put("dialog", new BaseStatefulMethod.Provider() { // from class: X.0myQ
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new DialogMethod();
                }
            });
            linkedHashMap.put("openCommentPanel", new BaseStatefulMethod.Provider() { // from class: X.0n76
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1578380r4D();
                }
            });
            linkedHashMap.put("sendPublicScreenTextMessage", new BaseStatefulMethod.Provider() { // from class: X.0n78
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1426940n7x();
                }
            });
            linkedHashMap.put("inputActivityEmoji", new BaseStatefulMethod.Provider() { // from class: X.0mmj
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1413760mmh();
                }
            });
            linkedHashMap.put("inputFusionEmoji", new BaseStatefulMethod.Provider() { // from class: X.0mmm
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1413790mmk();
                }
            });
            linkedHashMap.put("openEmojiPanel", new BaseStatefulMethod.Provider() { // from class: X.0mmp
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1413820mmn();
                }
            });
            linkedHashMap.put(UGCMonitor.EVENT_COMMENT, new BaseStatefulMethod.Provider() { // from class: X.0n7A
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1578400r4F();
                }
            });
            linkedHashMap.put("getAppInfo", new BaseStatefulMethod.Provider(jsBridge2) { // from class: X.0mzX
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1483550obG();
                }
            });
            linkedHashMap.put("fetchPb", new BaseStatefulMethod.Provider() { // from class: X.0mze
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1429540nC9();
                }
            });
            linkedHashMap.put("getClientSetting", new BaseStatefulMethod.Provider() { // from class: X.0mqy
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1416350mqs();
                }
            });
            linkedHashMap.put("getStrategyFactor", new BaseStatefulMethod.Provider() { // from class: X.0n7C
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1439500nSD();
                }
            });
            linkedHashMap.put("shareItem", new BaseStatefulMethod.Provider() { // from class: X.0n6Z
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1426090n6a();
                }
            });
        }
        if (C1425590n5m.LIZ.getValue().booleanValue()) {
            linkedHashMap.put("setStorage", new BaseStatefulMethod.Provider() { // from class: X.0Bm5
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C297720Bex();
                }
            });
        }
        linkedHashMap.putAll(LJ().provideDefaultStatefulMethods(jsBridge2, registerPolicy));
        return linkedHashMap;
    }
}
