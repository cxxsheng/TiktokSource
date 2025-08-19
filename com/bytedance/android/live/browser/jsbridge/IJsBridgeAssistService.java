package com.bytedance.android.live.browser.jsbridge;

import X.AbstractC1419370mvk;
import X.C18485075s;
import X.InterfaceC1413200mln;
import X.InterfaceC1426180n6j;
import X.InterfaceC1426920n7v;
import X.InterfaceC945780abt;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.Fragment;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.api.bridge.FragmentStateFulProvider;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.bridge.RegisterPolicy;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.xbridge.XBridgeMethod;
import io.reactivex.Observable;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Unit;

/* loaded from: classes25.dex */
public interface IJsBridgeAssistService extends IService {
    InterfaceC945780abt createJsBridgeManager(InterfaceC1413200mln interfaceC1413200mln, WebView webView, WebViewClient webViewClient, WebChromeClient webChromeClient, int i);

    InterfaceC945780abt createJsBridgeManager(InterfaceC1413200mln interfaceC1413200mln, AbstractBridge abstractBridge, int i);

    InterfaceC945780abt createJsBridgeManager(Activity activity, WebView webView, WebViewClient webViewClient, WebChromeClient webChromeClient, int i);

    InterfaceC945780abt createJsBridgeManager(Activity activity, AbstractBridge abstractBridge, int i);

    Collection<AbstractC1419370mvk> getFactoryCollection();

    Map<String, Class<? extends XBridgeMethod>> getMethodList();

    InterfaceC1426920n7v getNewCurrentState(String str, IJSBridgeManager iJSBridgeManager);

    List<String> getSafeHostList();

    InterfaceC1426180n6j getStorageProcessor(Context context);

    void initPermissionCheck();

    void initTTLiveSdkJsb();

    INetworkExecutor newPrefetchNetworkExecutor();

    <T extends LiveRecyclableWidget> Class<T> provideBridgeSupportWidgetClass();

    BaseStatefulMethod<?, ?> provideClipMethod(View view);

    Map<String, BaseStatefulMethod.Provider> provideDefaultStatefulMethods(JsBridge2 jsBridge2, RegisterPolicy registerPolicy);

    Map<String, BaseStatelessMethod<?, ?>> provideDefaultStatelessMethods(JsBridge2 jsBridge2, RegisterPolicy registerPolicy);

    BaseStatefulMethod<?, ?> provideRegisterMessageLatchMethod(DataCenter dataCenter);

    Map<String, BaseStatefulMethod.Provider> provideRegisterMessageMethodInFeed(MessageHub messageHub);

    BaseStatefulMethod<?, ?> provideRegisterWRDSMethod(DataCenter dataCenter);

    Map<String, FragmentStateFulProvider<? extends BaseStatefulMethod<?, ?>>> provideStateFulFragmentMethods(Fragment fragment);

    List<Class<? extends Object>> provideStorageMethods();

    Observable<Unit> registerAnnieFactory(BaseJSBridgeMethodFactory baseJSBridgeMethodFactory);

    void registerDataShare();

    Observable<Unit> registerExternalMethodFactory(AbstractC1419370mvk abstractC1419370mvk);

    Observable<C18485075s> registerJsEventSubscriber(String str);

    void registerMatchShareMethods();

    void registerPayBaseMethod();

    void registerSpecialMethod(JSBridgeManager jSBridgeManager, IHybridComponent iHybridComponent);

    void registerState();

    void registerXBridgeMethods(IJSBridgeManager iJSBridgeManager, String str);

    <T> void sendEventToAllJsBridges(String str, T t2);
}
