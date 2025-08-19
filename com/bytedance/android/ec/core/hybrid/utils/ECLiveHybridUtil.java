package com.bytedance.android.ec.core.hybrid.utils;

import X.C0D7T;
import X.C0OCO;
import X.C0OCQ;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.MutableContextWrapper;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.browser.IECActivityResultListener;
import com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter;
import com.bytedance.android.ec.adapter.api.browser.IExternalJsBridgeMethodInjectorAdapter;
import com.bytedance.android.ec.adapter.api.browser.IExternalLiveHybridComponentAdapter;
import com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter;
import com.bytedance.android.ec.adapter.api.browser.IExternalLiveWebCallbackAdapter;
import com.bytedance.android.ec.adapter.api.browser.IExternalLynxComponentAdapter;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.DebugTools;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.hybrid.ECBridgeProvider;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.MonitorSceneWrapper;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.host.api.hybrid.IECForestHostService;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.hybrid.data.gecko.HybridForestLoader;
import com.bytedance.android.ec.model.hybrid.IECBridgeMethod;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECLiveHybridUtil {
    public static final ECLiveHybridUtil INSTANCE = new ECLiveHybridUtil();
    public static final ConcurrentHashMap<IECJsEventSubscriber, JsEventSubscriber> LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class HybridType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HybridType[] $VALUES;
        public static final HybridType LYNX = new HybridType("LYNX", 0);
        public static final HybridType WEB = new HybridType("WEB", 1);

        public static final /* synthetic */ HybridType[] $values() {
            return new HybridType[]{LYNX, WEB};
        }

        public static EnumEntries<HybridType> getEntries() {
            return $ENTRIES;
        }

        public static HybridType[] values() {
            return (HybridType[]) $VALUES.clone();
        }

        static {
            HybridType[] hybridTypeArr$values = $values();
            $VALUES = hybridTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(hybridTypeArr$values);
        }

        public static HybridType valueOf(String str) {
            return (HybridType) Enum.valueOf(HybridType.class, str);
        }

        public HybridType(String str, int i) {
        }
    }

    static {
        DebugTools.INSTANCE.getTag("ECLiveHybridUtil");
        LIZ = new ConcurrentHashMap<>();
    }

    public final void injectECLiveBridges() {
        final IExternalJsBridgeMethodInjectorAdapter externalJsBridgeMethodInjectorAdapter;
        ECServiceManager eCServiceManager = ECServiceManager.INSTANCE;
        IExternalHybridServiceAdapter iExternaHybridService = ((IAdapterService) eCServiceManager.getService(IAdapterService.class)).getIExternaHybridService();
        if (iExternaHybridService != null && (externalJsBridgeMethodInjectorAdapter = iExternaHybridService.getExternalJsBridgeMethodInjectorAdapter()) != null) {
            externalJsBridgeMethodInjectorAdapter.addStatefulMethodsForFragmentScene(new Function0<Map<String, ? extends BaseStatefulMethod.Provider>>() { // from class: com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil.injectECLiveBridges.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Map<String, ? extends BaseStatefulMethod.Provider> invoke() {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ECBridgeProvider.LIZIZ.getClass();
                    List<IECBridgeMethod> listCreateLiveBridges = C0D7T.LIZ().createLiveBridges();
                    final IExternalJsBridgeMethodInjectorAdapter iExternalJsBridgeMethodInjectorAdapter = externalJsBridgeMethodInjectorAdapter;
                    Iterator it = ((ArrayList) listCreateLiveBridges).iterator();
                    while (it.hasNext()) {
                        final IECBridgeMethod iECBridgeMethod = (IECBridgeMethod) it.next();
                        if (iECBridgeMethod instanceof IECActivityResultListener) {
                            linkedHashMap.put(iECBridgeMethod.getName(), new BaseStatefulMethod.Provider() { // from class: X.0E3o
                                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                public final BaseStatefulMethod provideMethod() {
                                    return iExternalJsBridgeMethodInjectorAdapter.liveBridgeMethodNeedActivityResultAdapter(iECBridgeMethod);
                                }
                            });
                        }
                    }
                    return linkedHashMap;
                }
            });
            externalJsBridgeMethodInjectorAdapter.addStatefulMethods(new Function0<Map<String, ? extends BaseStatefulMethod.Provider>>() { // from class: com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil.injectECLiveBridges.2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Map<String, ? extends BaseStatefulMethod.Provider> invoke() {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ECBridgeProvider.LIZIZ.getClass();
                    List<IECBridgeMethod> listCreateLiveBridges = C0D7T.LIZ().createLiveBridges();
                    final IExternalJsBridgeMethodInjectorAdapter iExternalJsBridgeMethodInjectorAdapter = externalJsBridgeMethodInjectorAdapter;
                    Iterator it = ((ArrayList) listCreateLiveBridges).iterator();
                    while (it.hasNext()) {
                        final IECBridgeMethod iECBridgeMethod = (IECBridgeMethod) it.next();
                        if (!(iECBridgeMethod instanceof IECActivityResultListener)) {
                            linkedHashMap.put(iECBridgeMethod.getName(), new BaseStatefulMethod.Provider() { // from class: X.0E3q
                                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                public final BaseStatefulMethod provideMethod() {
                                    return iExternalJsBridgeMethodInjectorAdapter.liveBridgeMethodAdapter(iECBridgeMethod);
                                }
                            });
                        }
                    }
                    List<IECBridgeMethod> hostJsb = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getHostJsb();
                    if (hostJsb != null) {
                        final IExternalJsBridgeMethodInjectorAdapter iExternalJsBridgeMethodInjectorAdapter2 = externalJsBridgeMethodInjectorAdapter;
                        for (final IECBridgeMethod iECBridgeMethod2 : hostJsb) {
                            linkedHashMap.put(iECBridgeMethod2.getName(), new BaseStatefulMethod.Provider() { // from class: X.0E3r
                                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                public final BaseStatefulMethod provideMethod() {
                                    return iExternalJsBridgeMethodInjectorAdapter2.liveBridgeMethodAdapter(iECBridgeMethod2);
                                }
                            });
                        }
                    }
                    return linkedHashMap;
                }
            });
            ((IEShoppingHostService) eCServiceManager.getService(IEShoppingHostService.class)).injectMallPrefetchJsb();
        }
    }

    public final boolean isLiveHybridSchema(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!StringsKt__StringsJVMKt.startsWith$default(url, "sslocal://webcast_lynxview", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(url, "sslocal://webcast_webview", false, 2, null)) {
            return false;
        }
        return true;
    }

    public static void LJFF(String str, boolean z) {
        IAdapterService iAdapterService;
        IExternalHybridServiceAdapter iExternaHybridService;
        if (AnchorV3ParamKt.isNotNullOrEmpty(str) && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (iExternaHybridService = iAdapterService.getIExternaHybridService()) != null) {
            iExternaHybridService.preloadResourceForLynx(str, z);
        }
    }

    @JvmStatic
    public static final void LJII(String eventName, final IECJsEventSubscriber subscriber) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        ConcurrentHashMap<IECJsEventSubscriber, JsEventSubscriber> concurrentHashMap = LIZ;
        if (concurrentHashMap.containsKey(subscriber)) {
            return;
        }
        JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: X.0OCM
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                IECJsEventSubscriber iECJsEventSubscriber = subscriber;
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    map = params.toMap();
                } else {
                    map = null;
                }
                iECJsEventSubscriber.onReceiveJsEvent(C599702Fk.LIZIZ(map));
            }
        };
        concurrentHashMap.put(subscriber, jsEventSubscriber);
        EventCenter.registerJsEventSubscriber(eventName, jsEventSubscriber);
    }

    @JvmStatic
    public static final <T> void LJIIIIZZ(String event, T t2) {
        IExternalHybridServiceAdapter iExternaHybridService;
        Intrinsics.checkNotNullParameter(event, "event");
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (iExternaHybridService = iAdapterService.getIExternaHybridService()) != null) {
            iExternaHybridService.sendEventToAllJsBridges(event, t2);
        }
    }

    @JvmStatic
    public static final void enqueueEvent(String eventName, JSONObject params) {
        IExternalHybridServiceAdapter iExternaHybridService;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (iExternaHybridService = iAdapterService.getIExternaHybridService()) != null) {
            iExternaHybridService.enqueueEvent(eventName, params);
        }
    }

    @JvmStatic
    public static final void registerJsEventSubscriber(String eventName, final IECJsEventSubscriber subscriber) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: X.0OCL
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                IECJsEventSubscriber iECJsEventSubscriber = subscriber;
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    map = params.toMap();
                } else {
                    map = null;
                }
                iECJsEventSubscriber.onReceiveJsEvent(C599702Fk.LIZIZ(map));
            }
        };
        LIZ.put(subscriber, jsEventSubscriber);
        EventCenter.registerJsEventSubscriber(eventName, jsEventSubscriber);
    }

    @JvmStatic
    public static final void unregisterJsEventSubscriber(String eventName, IECJsEventSubscriber subscriber) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        JsEventSubscriber jsEventSubscriberRemove = LIZ.remove(subscriber);
        if (jsEventSubscriberRemove != null) {
            EventCenter.unregisterJsEventSubscriber(eventName, jsEventSubscriberRemove);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(String url, Function1 callback) {
        IECForestHostService eCForestHostService;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        Scene scene = null;
        Object[] objArr = 0;
        if (iECHostService != null && (eCForestHostService = iECHostService.getECForestHostService()) != null) {
            eCForestHostService.fetchLiveResourceAsync(url, callback);
            return;
        }
        Forest liveForest = HybridForestLoader.INSTANCE.getLiveForest();
        if (liveForest != null) {
            liveForest.fetchResourceAsync(url, new RequestParams(scene, 1, objArr == true ? 1 : 0), new ALambdaS898S0100000_14(callback, (Function1<? super byte[], Unit>) 2));
        }
    }

    public final String getLynxHeightRealUrl(Context context, String str) {
        boolean z;
        Uri uri;
        String queryParameter;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str != null) {
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                try {
                    if (UIUtils.getScreenHeight(context) < ScreenUtils.getScreenHeight(context) && (queryParameter = (uri = Uri.parse(str)).getQueryParameter("height_percent")) != null) {
                        double d = Double.parseDouble(queryParameter) * 0.01d;
                        Uri uriRemoveQueryParameterSafely = SchemaUtilsKt.removeQueryParameterSafely(uri, "height_percent");
                        ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
                        INSTANCE.getClass();
                        Uri uriReplaceOrAppendParameter = eCUrlUtil.replaceOrAppendParameter(uriRemoveQueryParameterSafely, "height", String.valueOf((int) (((int) (ScreenUtils.getScreenHeight(context) * d)) / context.getResources().getDisplayMetrics().density)));
                        if (uriReplaceOrAppendParameter == null) {
                            return null;
                        }
                        str = uriReplaceOrAppendParameter.toString();
                        return str;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.ut.ecl4", "glyherea1ur", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
                return str;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(android.content.Context r17, java.lang.String r18, android.os.Bundle r19, boolean r20, boolean r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1022
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil.LIZLLL(android.content.Context, java.lang.String, android.os.Bundle, boolean, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0OCO, java.lang.Object] */
    public static C0OCO LIZ(Activity activity, String str, Map map, ViewGroup viewGroup, final IECLiveHybridCallback iECLiveHybridCallback, boolean z, boolean z2, LifecycleOwner lifecycleOwner, Function1 function1) {
        IExternalHybridServiceAdapter iExternaHybridService;
        try {
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null && (iExternaHybridService = iAdapterService.getIExternaHybridService()) != null) {
                final IExternalLynxComponentAdapter iExternalLynxComponentAdapterCreateLynxComponent = iExternaHybridService.createLynxComponent(activity, str, new IExternalLiveLynxCallbackAdapter() { // from class: X.0OCR
                    @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
                    public final void onFirstScreen(View lynxView) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        IECLiveHybridCallback iECLiveHybridCallback2 = iECLiveHybridCallback;
                        if (iECLiveHybridCallback2 != null) {
                            iECLiveHybridCallback2.onFirstScreen(lynxView);
                        }
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
                    public final void onLoadSuccess(View lynxView) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        IECLiveHybridCallback iECLiveHybridCallback2 = iECLiveHybridCallback;
                        if (iECLiveHybridCallback2 != null) {
                            iECLiveHybridCallback2.onLoadSuccess(lynxView);
                        }
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
                    public final void onRuntimeReady(View lynxView) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        IECLiveHybridCallback iECLiveHybridCallback2 = iECLiveHybridCallback;
                        if (iECLiveHybridCallback2 != null) {
                            iECLiveHybridCallback2.onRuntimeReady(lynxView);
                        }
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
                    public final void onTemplateLoaded(View view, boolean z3) {
                        IECLiveHybridCallback iECLiveHybridCallback2 = iECLiveHybridCallback;
                        if (iECLiveHybridCallback2 != null) {
                            iECLiveHybridCallback2.onTemplateLoaded(view, z3);
                        }
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
                    public final boolean onFallback(int i, String errorMessage) {
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        IECLiveHybridCallback iECLiveHybridCallback2 = iECLiveHybridCallback;
                        if (iECLiveHybridCallback2 != null) {
                            return iECLiveHybridCallback2.onFallback(i, errorMessage);
                        }
                        return false;
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
                    public final void onInnerFallback(int i, String errorMessage) {
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        IECLiveHybridCallback iECLiveHybridCallback2 = iECLiveHybridCallback;
                        if (iECLiveHybridCallback2 != null) {
                            iECLiveHybridCallback2.onInnerFallback(i, errorMessage);
                        }
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
                    public final void onLoadFailed(View lynxView, String str2) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        IECLiveHybridCallback iECLiveHybridCallback2 = iECLiveHybridCallback;
                        if (iECLiveHybridCallback2 != null) {
                            iECLiveHybridCallback2.onLoadFailed(lynxView, str2);
                        }
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
                    public final void onPageStart(View lynxView, String str2) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        IECLiveHybridCallback iECLiveHybridCallback2 = iECLiveHybridCallback;
                        if (iECLiveHybridCallback2 != null) {
                            iECLiveHybridCallback2.onPageStart(lynxView, str2);
                        }
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
                    public final void onReceivedError(View lynxView, String str2) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        IECLiveHybridCallback iECLiveHybridCallback2 = iECLiveHybridCallback;
                        if (iECLiveHybridCallback2 != null) {
                            IECLiveHybridCallback.DefaultImpls.onReceivedError$default(iECLiveHybridCallback2, lynxView, str2, null, 4, null);
                        }
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
                    public final void onScrollStart(View lynxView, IExternalLiveLynxCallbackAdapter.LiveLynxScrollInfo info) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        Intrinsics.checkNotNullParameter(info, "info");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Django >> lynx scroll start ");
                        sb.append(lynxView);
                        sb.append(' ');
                        sb.append(info.getTagName());
                        sb.append(' ');
                        sb.append(info.getScrollMonitorTag());
                        System.out.println((Object) StringBuilderCache.release(sb));
                        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
                        MonitorSceneWrapper monitorSceneWrapper = new MonitorSceneWrapper(info.getScrollMonitorTag(), null);
                        companion.getClass();
                        FpsMonitorFactory.Companion.LIZJ(monitorSceneWrapper).start();
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
                    public final void onScrollStop(View lynxView, IExternalLiveLynxCallbackAdapter.LiveLynxScrollInfo info) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        Intrinsics.checkNotNullParameter(info, "info");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Django >> lynx scroll stop ");
                        sb.append(lynxView);
                        sb.append(' ');
                        sb.append(info.getTagName());
                        sb.append(' ');
                        sb.append(info.getScrollMonitorTag());
                        System.out.println((Object) StringBuilderCache.release(sb));
                        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
                        MonitorSceneWrapper monitorSceneWrapper = new MonitorSceneWrapper(info.getScrollMonitorTag(), null);
                        companion.getClass();
                        FpsMonitorFactory.Companion.LIZJ(monitorSceneWrapper).stop();
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
                    public final boolean enableInvoke(String str2, JSONObject jSONObject, String str3) {
                        IECLiveHybridCallback iECLiveHybridCallback2 = iECLiveHybridCallback;
                        if (iECLiveHybridCallback2 != null) {
                            return iECLiveHybridCallback2.enableInvoke(str2, jSONObject, str3);
                        }
                        return true;
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
                    public final void onTemplateLoaded(View view, boolean z3, String resFrom) {
                        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                        IECLiveHybridCallback iECLiveHybridCallback2 = iECLiveHybridCallback;
                        if (iECLiveHybridCallback2 != null) {
                            iECLiveHybridCallback2.onTemplateLoaded(view, z3, resFrom);
                        }
                    }
                }, z);
                if (iExternalLynxComponentAdapterCreateLynxComponent != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(iExternalLynxComponentAdapterCreateLynxComponent.getHybridView(), new FrameLayout.LayoutParams(-1, -1));
                    if (viewGroup != null) {
                        viewGroup.addView(iExternalLynxComponentAdapterCreateLynxComponent.getHybridView());
                    }
                    if (z2) {
                        if (lifecycleOwner == null) {
                            if (activity instanceof LifecycleOwner) {
                                lifecycleOwner = (LifecycleOwner) activity;
                            } else {
                                lifecycleOwner = null;
                            }
                        }
                        iExternalLynxComponentAdapterCreateLynxComponent.injectCrashMonitor(lifecycleOwner);
                    }
                    ?? r0 = new IECLiveHybridComponent() { // from class: X.0OCO
                        public final View LIZ;
                        public final View LIZIZ;

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void updateData(Map<String, ? extends Object> data, boolean z3, String str2) {
                            Intrinsics.checkNotNullParameter(data, "data");
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final View getHybridView() {
                            return this.LIZ;
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final View getImplView() {
                            return this.LIZIZ;
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void release() {
                            this.LIZJ.release();
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void reload() {
                            this.LIZJ.reload();
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void registerCrashMonitor() {
                            IECLiveHybridComponent.DefaultImpls.registerCrashMonitor(this);
                            this.LIZJ.registerCrashMonitor();
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void unRegisterCrashMonitor() {
                            IECLiveHybridComponent.DefaultImpls.unRegisterCrashMonitor(this);
                            this.LIZJ.unRegisterCrashMonitor();
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void registerAnnieXMethod(MethodFinder methodFinder) {
                            Intrinsics.checkNotNullParameter(methodFinder, "methodFinder");
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void loadUrl(String url) {
                            Intrinsics.checkNotNullParameter(url, "url");
                            this.LIZJ.loadUrl(url);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void updateBusinessGlobalProps(Map<String, ? extends Object> data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            this.LIZJ.updateBusinessGlobalProps(data);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void updateData(Map<String, ? extends Object> data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            this.LIZJ.updateData(data);
                        }

                        {
                            this.LIZ = this.LIZJ.getHybridView();
                            this.LIZIZ = this.LIZJ.getImplView();
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void registerMethod(String name, BaseStatefulMethod.Provider provider) {
                            Intrinsics.checkNotNullParameter(name, "name");
                            Intrinsics.checkNotNullParameter(provider, "provider");
                            this.LIZJ.registerStatefulMethod(name, provider);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void renderTemplate(String url, Map<String, ? extends Object> map2) {
                            Intrinsics.checkNotNullParameter(url, "url");
                            this.LIZJ.renderTemplate(url, map2);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final <T> void sendJsEvent(String event, T params) {
                            Intrinsics.checkNotNullParameter(event, "event");
                            Intrinsics.checkNotNullParameter(params, "params");
                            this.LIZJ.sendJsEvent(event, params);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
                            Intrinsics.checkNotNullParameter(name, "name");
                            Intrinsics.checkNotNullParameter(method, "method");
                            this.LIZJ.registerStatelessMethod(name, method);
                        }
                    };
                    if (function1 != null) {
                        function1.invoke(r0);
                    }
                    iExternalLynxComponentAdapterCreateLynxComponent.renderTemplate(str, map);
                    return r0;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.ut.ecl4", "clycom2", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0OCQ, java.lang.Object] */
    public static C0OCQ LIZIZ(Activity activity, String str, Map map, ViewGroup viewGroup, final IECLiveHybridCallback iECLiveHybridCallback, boolean z, boolean z2, LifecycleOwner lifecycleOwner, Function1 function1) {
        IExternalHybridServiceAdapter iExternaHybridService;
        LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        try {
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null && (iExternaHybridService = iAdapterService.getIExternaHybridService()) != null) {
                final IExternalLiveHybridComponentAdapter iExternalLiveHybridComponentAdapterCreateWebViewRecord = iExternaHybridService.createWebViewRecord(activity, str, new IExternalLiveWebCallbackAdapter() { // from class: X.0OCG
                    @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveWebCallbackAdapter
                    public final void onPageFinished(WebView webView, String str2) {
                        Intrinsics.checkNotNullParameter(webView, "webView");
                        IECLiveHybridCallback iECLiveHybridCallback2 = iECLiveHybridCallback;
                        if (iECLiveHybridCallback2 != null) {
                            iECLiveHybridCallback2.onPageFinished(webView, str2);
                        }
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveWebCallbackAdapter
                    public final void onPageStarted(WebView webView, String str2) {
                        Intrinsics.checkNotNullParameter(webView, "webView");
                        IECLiveHybridCallback iECLiveHybridCallback2 = iECLiveHybridCallback;
                        if (iECLiveHybridCallback2 != null) {
                            iECLiveHybridCallback2.onPageStart(webView, str2);
                        }
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveWebCallbackAdapter
                    public final void onReceivedError(WebView webView, String str2, String str3) {
                        Intrinsics.checkNotNullParameter(webView, "webView");
                        IECLiveHybridCallback iECLiveHybridCallback2 = iECLiveHybridCallback;
                        if (iECLiveHybridCallback2 != null) {
                            iECLiveHybridCallback2.onReceivedError(webView, str2, str3);
                        }
                    }
                }, z);
                if (iExternalLiveHybridComponentAdapterCreateWebViewRecord != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(iExternalLiveHybridComponentAdapterCreateWebViewRecord.getHybridView(), new FrameLayout.LayoutParams(-1, -1));
                    if (viewGroup != null) {
                        viewGroup.addView(iExternalLiveHybridComponentAdapterCreateWebViewRecord.getHybridView());
                    }
                    if (!StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
                        try {
                            Uri uri = Uri.parse(str);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            str = uri.getQueryParameter("url");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.ut.ecl4", "cwevcom2", "java/lang/Exception", ProfileManager.VERSION);
                            str = "";
                        }
                    }
                    if (z2) {
                        if (lifecycleOwner2 == null) {
                            if (activity instanceof LifecycleOwner) {
                                lifecycleOwner2 = (LifecycleOwner) activity;
                            } else {
                                lifecycleOwner2 = null;
                            }
                        }
                        iExternalLiveHybridComponentAdapterCreateWebViewRecord.injectCrashMonitor(lifecycleOwner2);
                    }
                    ?? r0 = new IECLiveHybridComponent() { // from class: X.0OCQ
                        public final View LIZ;
                        public final View LIZIZ;

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final View getHybridView() {
                            return this.LIZ;
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final View getImplView() {
                            return this.LIZIZ;
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void release() {
                            this.LIZJ.release();
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void reload() {
                            this.LIZJ.reload();
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void registerCrashMonitor() {
                            IECLiveHybridComponent.DefaultImpls.registerCrashMonitor(this);
                            this.LIZJ.registerCrashMonitor();
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void unRegisterCrashMonitor() {
                            IECLiveHybridComponent.DefaultImpls.unRegisterCrashMonitor(this);
                            this.LIZJ.unRegisterCrashMonitor();
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void registerAnnieXMethod(MethodFinder methodFinder) {
                            Intrinsics.checkNotNullParameter(methodFinder, "methodFinder");
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void loadUrl(String url) {
                            Intrinsics.checkNotNullParameter(url, "url");
                            IExternalLiveHybridComponentAdapter.DefaultImpls.loadUrl$default(this.LIZJ, url, null, 2, null);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void updateBusinessGlobalProps(Map<String, ? extends Object> data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            this.LIZJ.updateBusinessGlobalProps(data);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void updateData(Map<String, ? extends Object> data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            this.LIZJ.updateData(data);
                        }

                        {
                            this.LIZ = this.LIZJ.getHybridView();
                            this.LIZIZ = this.LIZJ.getImplView();
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void registerMethod(String name, BaseStatefulMethod.Provider provider) {
                            Intrinsics.checkNotNullParameter(name, "name");
                            Intrinsics.checkNotNullParameter(provider, "provider");
                            this.LIZJ.registerMethod(name, provider);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void renderTemplate(String url, Map<String, ? extends Object> map2) {
                            Intrinsics.checkNotNullParameter(url, "url");
                            this.LIZJ.renderTemplate(url, map2);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final <T> void sendJsEvent(String event, T params) {
                            Intrinsics.checkNotNullParameter(event, "event");
                            Intrinsics.checkNotNullParameter(params, "params");
                            this.LIZJ.sendJsEvent(event, params);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
                            Intrinsics.checkNotNullParameter(name, "name");
                            Intrinsics.checkNotNullParameter(method, "method");
                            this.LIZJ.registerMethod(name, method);
                        }

                        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
                        public final void updateData(Map<String, ? extends Object> data, boolean z3, String str2) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            this.LIZJ.updateData(data, z3, str2);
                        }
                    };
                    if (function1 != null) {
                        function1.invoke(r0);
                    }
                    if (str != null) {
                        iExternalLiveHybridComponentAdapterCreateWebViewRecord.loadUrl(str, map);
                    }
                    return r0;
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.co.hy.ut.ecl4", "cwevcom2", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e2);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [T, X.0OCQ] */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, X.0OCQ] */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, X.0OCO] */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, X.0OCO] */
    @JvmStatic
    public static final IECLiveHybridComponent createLiveHybridComponent(Context context, String url, Map<String, ? extends Object> map, ViewGroup viewGroup, IECLiveHybridCallback iECLiveHybridCallback, HybridType hybridType, final Lifecycle lifecycle, boolean z, boolean z2, LifecycleOwner lifecycleOwner, Function1<? super IECLiveHybridComponent, Unit> function1) {
        boolean z3;
        Context baseContext;
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        if (!ECSettingKeys.getEC_USE_ANNIE_COMPONENT() && !ECAppInfoService.INSTANCE.isDouyinAndDefault()) {
            z3 = false;
        } else {
            z3 = true;
        }
        INSTANCE.getClass();
        if (context instanceof MutableContextWrapper) {
            baseContext = context;
            while (!(baseContext instanceof Activity) && (baseContext instanceof ContextWrapper)) {
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
                Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
            }
        } else {
            baseContext = context;
        }
        if ((!(baseContext instanceof Activity) || (activity = (Activity) baseContext) == null) && (activity = PluginHelper.getActivity(context)) == null) {
            return null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (hybridType == HybridType.LYNX) {
            if (StringsKt__StringsJVMKt.startsWith$default(url, "http", false, 2, null)) {
                INSTANCE.getClass();
                objectRef.element = LIZ(activity, url, map, viewGroup, iECLiveHybridCallback, z3, z2, lifecycleOwner, function1);
            } else {
                Uri uri = Uri.parse(url);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                String host = uri.getHost();
                if (host != null && host.hashCode() == 469921128 && host.equals("webcast_lynxview")) {
                    INSTANCE.getClass();
                    objectRef.element = LIZ(activity, url, map, viewGroup, iECLiveHybridCallback, z3, z2, lifecycleOwner, function1);
                }
            }
        } else if (hybridType == HybridType.WEB) {
            if (StringsKt__StringsJVMKt.startsWith$default(url, "http", false, 2, null)) {
                INSTANCE.getClass();
                objectRef.element = LIZIZ(activity, url, map, viewGroup, iECLiveHybridCallback, z3, z2, lifecycleOwner, function1);
            } else {
                Uri uri2 = Uri.parse(url);
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                String host2 = uri2.getHost();
                if (host2 != null && host2.hashCode() == 1435311181 && host2.equals("webcast_webview")) {
                    INSTANCE.getClass();
                    objectRef.element = LIZIZ(activity, url, map, viewGroup, iECLiveHybridCallback, z3, z2, lifecycleOwner, function1);
                }
            }
        }
        if (objectRef.element != 0 && lifecycle != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0D53
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    objectRef.element.release();
                    lifecycle.removeObserver(this);
                }
            });
        }
        return (IECLiveHybridComponent) objectRef.element;
    }
}
