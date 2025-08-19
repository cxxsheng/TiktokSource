package com.bytedance.android.live.browser;

import X.C02Y2;
import X.C0KBI;
import X.C1420220mx7;
import X.C1426880n7r;
import X.C1478470oT4;
import X.C1503100p6n;
import X.C19CV;
import X.C525630Kcg;
import X.C525650Kci;
import X.C525730Kcq;
import X.C529090KiG;
import X.C529140KiL;
import X.C531230Kli;
import X.C531290Klo;
import X.C531360Klv;
import X.C534060KqH;
import X.C534560Kr5;
import X.InterfaceC1416290mqm;
import android.os.Bundle;
import com.bytedance.android.annie.xbridge.mix.IExternalMethodInjector;
import com.bytedance.android.annie.xbridge.mix.XBridgeConvertUtilsKt;
import com.bytedance.android.annie.xbridge.mix.XBridgeMixManager;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.live.browser.jsbridge.newmethods.MeasureTextMethod;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.browser.webview.fragment.WebDialogFragmentForAnnie;
import com.bytedance.android.livesdkapi.jsb.ExternalJsBridgeMethodInjector;
import com.bytedance.ies.bullet.base.bridge.IDLBridgeTransformer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.sdk.xbridge.cn.network.XRequestMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class H5AssistService implements IH5AssistService {
    @Override // com.bytedance.android.live.browser.IH5AssistService
    public InterfaceC1416290mqm createSaaSDeprecatedBrowserFragment(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return null;
    }

    @Override // com.bytedance.android.live.browser.IH5AssistService
    public BaseWebDialogFragment createWebDialogFragment() {
        return new WebDialogFragmentForAnnie();
    }

    @Override // com.bytedance.android.live.browser.IH5AssistService
    public IExternalMethodInjector getExternalMethodInjector() {
        XBridgeMixManager xBridgeMixManager = XBridgeMixManager.INSTANCE;
        xBridgeMixManager.registerDynamicMethod("fetch", new BaseStatefulMethod.Provider() { // from class: X.0n8W
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new FetchV3Method();
            }
        });
        xBridgeMixManager.registerDynamicMethod("measureText", new BaseStatefulMethod.Provider() { // from class: X.0Blv
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new MeasureTextMethod();
            }
        });
        xBridgeMixManager.registerDynamicMethod("__getCurrentState", C1426880n7r.class);
        return new IExternalMethodInjector() { // from class: X.0O1y
            @Override // com.bytedance.android.annie.xbridge.mix.IExternalMethodInjector
            public final Map<String, Object> getExternalMethodMap() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ExternalJsBridgeMethodInjector.LIZ.getClass();
                Iterator<Function0<Map<String, IJavaMethod>>> it = ExternalJsBridgeMethodInjector.LJ.iterator();
                while (it.hasNext()) {
                    linkedHashMap.putAll(it.next().invoke());
                }
                ExternalJsBridgeMethodInjector.LIZ.getClass();
                Iterator<Function0<Map<String, BaseStatelessMethod<?, ?>>>> it2 = ExternalJsBridgeMethodInjector.LIZIZ.iterator();
                while (it2.hasNext()) {
                    linkedHashMap.putAll(it2.next().invoke());
                }
                ExternalJsBridgeMethodInjector.LIZ.getClass();
                Iterator<Function0<Map<String, BaseStatefulMethod.Provider>>> it3 = ExternalJsBridgeMethodInjector.LIZJ.iterator();
                while (it3.hasNext()) {
                    linkedHashMap.putAll(it3.next().invoke());
                }
                if (!IConditionCallKt.enableECStatefulMethodsFragmentSceneFix()) {
                    Iterator<T> it4 = ExternalJsBridgeMethodInjector.LIZ.getStatefulMethodsProvidersForFragmentScene().iterator();
                    while (it4.hasNext()) {
                        linkedHashMap.putAll((Map) ((Function0) it4.next()).invoke());
                    }
                }
                return linkedHashMap;
            }
        };
    }

    @Override // com.bytedance.android.live.browser.IH5AssistService
    public Map<String, IDLXBridgeMethod> providerPreHandleMethod(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        IDLBridgeTransformer iDLBridgeTransformer = IDLBridgeTransformer.INSTANCE;
        linkedHashMap.put("appInfo", iDLBridgeTransformer.StateBridge2IDLXBridgeMethod(XBridgeConvertUtilsKt.getJSB2ToXBridge("appInfo", new C1478470oT4(contextProviderFactory), contextProviderFactory)));
        linkedHashMap.put("userInfo", iDLBridgeTransformer.StateBridge2IDLXBridgeMethod(XBridgeConvertUtilsKt.getJSB2ToXBridge("userInfo", new C1420220mx7(), contextProviderFactory)));
        return linkedHashMap;
    }

    @Override // com.bytedance.android.live.browser.IH5AssistService
    public Map<String, IDLXBridgeMethod> providerMethod(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("x.getAppInfo", new C19CV());
        linkedHashMap.put("x.getAPIParams", new C529090KiG());
        linkedHashMap.put("x.getUserInfo", new C529140KiL());
        linkedHashMap.put("x.getSettings", new C02Y2());
        linkedHashMap.put("x.setStorageItem", new C525650Kci());
        linkedHashMap.put("x.getStorageItem", new C525630Kcg());
        linkedHashMap.put("x.getStorageInfo", new C0KBI());
        linkedHashMap.put("x.removeStorageItem", new C525730Kcq());
        linkedHashMap.put("x.reportAppLog", new C534060KqH());
        linkedHashMap.put("x.reportMonitorLog", new C531230Kli());
        linkedHashMap.put("x.reportALog", new C1503100p6n());
        linkedHashMap.put("x.request", new XRequestMethod());
        IDLBridgeTransformer iDLBridgeTransformer = IDLBridgeTransformer.INSTANCE;
        linkedHashMap.put("x.subscribeEvent", iDLBridgeTransformer.xbridge2ToXBridge3(new C531290Klo()));
        linkedHashMap.put("x.unsubscribeEvent", iDLBridgeTransformer.xbridge2ToXBridge3(new C531360Klv()));
        linkedHashMap.put("x.publishEvent", iDLBridgeTransformer.xbridge2ToXBridge3(new C534560Kr5()));
        FetchV3Method fetchV3Method = new FetchV3Method();
        fetchV3Method.setPiaScene(true);
        linkedHashMap.put("fetch", iDLBridgeTransformer.StateBridge2IDLXBridgeMethod(XBridgeConvertUtilsKt.getJSB2ToXBridge("fetch", fetchV3Method, new ContextProviderFactory())));
        return linkedHashMap;
    }
}
