package com.bytedance.android.live.browser;

import X.C1482800oa3;
import X.C1527080pjT;
import X.C1538050q1A;
import X.InterfaceC1931107ac;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTraceSchemaMonitor;
import com.bytedance.android.live.core.utils.UriUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.jsb.IExternalBrowserService;
import com.bytedance.android.livesdkapi.jsb.IExternalLiveAnnieComponent;
import com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent;
import com.bytedance.android.livesdkapi.jsb.IExternalLiveLynxCallback;
import com.bytedance.android.livesdkapi.jsb.IExternalLiveWebCallback;
import com.bytedance.android.livesdkapi.jsb.IOuterAnnieCardCallback;
import com.bytedance.android.livesdkapi.jsb.IOuterAnnieCardComponent;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class ExternalBrowserService implements IExternalBrowserService {
    @Override // com.bytedance.android.livesdkapi.jsb.IExternalBrowserService
    public void initAnnie() {
        if (!C1482800oa3.LJI) {
            ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).initAnnie();
        }
    }

    @Override // com.bytedance.android.livesdkapi.jsb.IExternalBrowserService
    public boolean initAnnieXCardLiveEnv() {
        return ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).initAnnieXCardLiveEnv();
    }

    @Override // com.bytedance.android.livesdkapi.jsb.IExternalBrowserService
    public void enqueueEvent(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        EventCenter.enqueueEvent(new Event(eventName, System.currentTimeMillis(), new DefaultXReadableMapImpl(params)));
    }

    @Override // com.bytedance.android.livesdkapi.jsb.IExternalBrowserService
    public <T> void sendEventToAllJsBridges(String event, T t2) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).sendEventToAllJsBridges(event, t2);
    }

    private final Uri handleUrl(String str, boolean z) {
        Uri.Builder builderBuildUpon;
        if (z) {
            builderBuildUpon = Uri.parse("sslocal://webcast_lynxview?hybrid_type=lynx").buildUpon();
            Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
        } else {
            builderBuildUpon = Uri.parse("sslocal://webcast_webview?hybrid_type=h5").buildUpon();
            Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
        }
        Uri uriBuild = Uri.parse(str).buildUpon().build();
        Set<String> queryParameterNames = uriBuild.getQueryParameterNames();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNull(queryParameterNames);
        for (String str2 : queryParameterNames) {
            Intrinsics.checkNotNull(str2);
            String queryParameter = uriBuild.getQueryParameter(str2);
            Intrinsics.checkNotNull(queryParameter, "null cannot be cast to non-null type kotlin.Any");
            linkedHashMap.put(str2, queryParameter);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), entry.getValue().toString());
        }
        builderBuildUpon.appendQueryParameter("url", uriBuild.toString());
        Uri uriBuild2 = builderBuildUpon.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild2, "build(...)");
        return uriBuild2;
    }

    @Override // com.bytedance.android.livesdkapi.jsb.IExternalBrowserServiceForSaas
    public IExternalLiveHybridComponent createLynxComponent(Activity activity, String url, IExternalLiveLynxCallback iExternalLiveLynxCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(url, "url");
        return createLynxComponent(activity, url, iExternalLiveLynxCallback, true);
    }

    @Override // com.bytedance.android.livesdkapi.jsb.IExternalBrowserServiceForSaas
    public IExternalLiveHybridComponent createWebViewRecord(Activity activity, String url, IExternalLiveWebCallback iExternalLiveWebCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(url, "url");
        return createWebViewRecord(activity, url, iExternalLiveWebCallback, true);
    }

    @Override // com.bytedance.android.livesdkapi.jsb.IExternalBrowserService
    public String conversionUrlToGeckoUrl(String pageUrl, String channel, String configName) {
        String filePath;
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(configName, "configName");
        ResourceInfo resourceInfoLIZ = C1527080pjT.LIZ(pageUrl, channel, configName);
        if (resourceInfoLIZ == null || (filePath = resourceInfoLIZ.getFilePath()) == null) {
            return "";
        }
        return filePath;
    }

    @Override // com.bytedance.android.livesdkapi.jsb.IExternalBrowserService
    public JSONObject readGeckoFromChannel(String pageUrl, String channel, String configName) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(configName, "configName");
        return C1527080pjT.LIZLLL(pageUrl, channel, configName);
    }

    @Override // com.bytedance.android.livesdkapi.jsb.IExternalBrowserService
    public IOuterAnnieCardComponent createAnnieCardComponent(Context context, Uri uri, final IOuterAnnieCardCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final HybridCard hybridCard = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).getHybridCard(context, uri, new CommonLifecycle() { // from class: X.0oYx
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                callback.onLoadSuccess(view);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareTemplateEnd(boolean z, String resFrom) {
                Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                callback.onPrepareTemplateEnd(z, resFrom);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str, String str2) {
                callback.onLoadFail(view, str, str2);
            }
        });
        if (hybridCard == null) {
            return null;
        }
        return new IOuterAnnieCardComponent() { // from class: X.0oYt
            public final HybridCard LIZ;

            @Override // com.bytedance.android.livesdkapi.jsb.IOuterAnnieCardComponent
            public final View getMView() {
                return this.LIZ;
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IOuterAnnieCardComponent
            public final View getHybridView() {
                return this.LIZIZ.getHybridView();
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IOuterAnnieCardComponent
            public final void registerCrashMonitor() {
                this.LIZIZ.registerCrashMonitor();
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IOuterAnnieCardComponent
            public final void release() {
                this.LIZIZ.release();
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IOuterAnnieCardComponent
            public final void unRegisterCrashMonitor() {
                this.LIZIZ.unRegisterCrashMonitor();
            }

            {
                this.LIZ = this.LIZIZ;
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IOuterAnnieCardComponent
            public final void updateData(Map<String, ? extends Object> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZIZ.updateData(data);
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IOuterAnnieCardComponent
            public final void load(String str, Map<String, ? extends Object> map) {
                this.LIZIZ.load(str, map);
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IOuterAnnieCardComponent
            public final <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(method, "method");
                this.LIZIZ.registerMethod(name, method);
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IOuterAnnieCardComponent
            public final void registerStatefulMethod(String name, BaseStatefulMethod.Provider provider) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(provider, "provider");
                this.LIZIZ.registerMethod(name, provider);
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IOuterAnnieCardComponent
            public final <T> void sendJsEvent(String name, T data) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZIZ.sendJsEvent(name, data);
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.jsb.IExternalBrowserService
    public IExternalLiveAnnieComponent createHybrideCard(Context context, Uri uri, InterfaceC1931107ac lifecycle) {
        final HybridCard hybridCard;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService == null || (hybridCard = iBaseBrowserService.getHybridCard(context, uri, new CommonLifecycle() { // from class: X.0n9x
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onAttachView(View view, IHybridComponent.HybridType hybridType, String str) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(hybridType, "hybridType");
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onBeforeCreateRenderData(View hybridView) {
                Intrinsics.checkNotNullParameter(hybridView, "hybridView");
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onBeforeGlobalPropsInitialize() {
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onBeforeInitialPropsInitialize() {
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onBeforeJsbRegister() {
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onBeforeLynxEnvInitialize(boolean z) {
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onBeforeOpenContainer() {
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onContainerInitEnd() {
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onContainerInitStart() {
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onCreateRenderData(View hybridView, Set<String> stateKeys) {
                Intrinsics.checkNotNullParameter(hybridView, "hybridView");
                Intrinsics.checkNotNullParameter(stateKeys, "stateKeys");
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onGlobalPropsInitialized() {
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onInitialPropsInitialized() {
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onJsbRegistered() {
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLynxEnvInitialized() {
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareComponentEnd() {
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareComponentStart() {
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareInitDataEnd() {
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareTemplateEnd(boolean z) {
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareTemplateStart() {
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onRelease() throws JSONException {
                C944840aaN.LJIIZILJ(null, "AnnieLifecycleProxy.onRelease()", 0, null, null, 102);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) throws JSONException {
                BaseMonitor.MonitorEventModule monitorEventModule = BaseMonitor.MonitorEventModule.HYBRID;
                LiveTraceSchemaMonitor.Status status = LiveTraceSchemaMonitor.Status.SUCCESS;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("hybrid_type", LiveTraceSchemaMonitor.HybridType.ANNIE);
                LiveTraceSchemaMonitor.LJIIZILJ(monitorEventModule, status, "Annie页面加载成功", "", "AnnieLifecycleProxy", jSONObject);
                C944840aaN.LJIIZILJ(null, "AnnieLifecycleProxy.onLoadSuccess()", 0, null, null, 102);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadStart(View view, boolean z) throws JSONException {
                C944840aaN.LJIIZILJ(null, "AnnieLifecycleProxy.onLoadStart()", 0, null, null, 102);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onInnerFallback(int i, String errorMessage) throws JSONException {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("errorCode", i);
                C944840aaN.LJIIZILJ(null, "AnnieLifecycleProxy#onInnerFallback()", 1, errorMessage, jSONObject, 6);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final boolean onFallback(int i, String errorMessage) throws JSONException {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                BaseMonitor.MonitorEventModule monitorEventModule = BaseMonitor.MonitorEventModule.HYBRID;
                LiveTraceSchemaMonitor.Status status = LiveTraceSchemaMonitor.Status.HYBRID_ANNIE_LOAD_FAIL;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("hybrid_type", LiveTraceSchemaMonitor.HybridType.ANNIE);
                LiveTraceSchemaMonitor.LJIIZILJ(monitorEventModule, status, "Annie页面加载失败：onFallback", "", "AnnieLifecycleProxy", jSONObject);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("errorCode", i);
                C944840aaN.LJIIZILJ(null, "AnnieLifecycleProxy.onFallback()", 1, errorMessage, jSONObject2, 6);
                return false;
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onContainerError(View view, int i, String errorMessage) throws JSONException {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("errorCode", i);
                C944840aaN.LJIIZILJ(null, "AnnieLifecycleProxy.onFallback()", 1, errorMessage, jSONObject, 6);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str, String str2) throws JSONException {
                String str3 = str2;
                if (str3 == null) {
                    str3 = "";
                }
                JSONObject jSONObject = new JSONObject();
                if (str == null) {
                    str = "";
                }
                jSONObject.put("url", str);
                C944840aaN.LJIIZILJ(null, "AnnieLifecycleProxy.onLoadFail()", 1, str3, jSONObject, 6);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareInitDataStart(String scheme, String fallbackUrl, boolean z) throws JSONException {
                Intrinsics.checkNotNullParameter(scheme, "scheme");
                Intrinsics.checkNotNullParameter(fallbackUrl, "fallbackUrl");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("fallbackUrl", fallbackUrl);
                jSONObject.put("isFallback", z);
                C944840aaN.LJIIZILJ(scheme, "AnnieLifecycleProxy.onPrepareInitDataStart()", z ? 1 : 0, null, jSONObject, 36);
            }
        })) == null) {
            return null;
        }
        return new IExternalLiveAnnieComponent(hybridCard) { // from class: X.0oYs
            public final HybridCard LIZ;

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveAnnieComponent
            public final View getHybridView() {
                return this.LIZ;
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveAnnieComponent
            public final void release() {
                this.LIZ.release();
            }

            {
                Intrinsics.checkNotNullParameter(hybridCard, "hybridCard");
                this.LIZ = hybridCard;
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveAnnieComponent
            public final void updateData(Map<String, ? extends Object> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZ.updateData(data);
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveAnnieComponent
            public final void load(String url, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(url, "url");
                this.LIZ.load(url, map);
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveAnnieComponent
            public final <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(method, "method");
                this.LIZ.registerMethod(name, method);
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveAnnieComponent
            public final <T> void sendJsEvent(String event, T params) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZ.sendJsEvent(event, params);
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveAnnieComponent
            public final void registerMethod(String name, BaseStatefulMethod.Provider provider) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(provider, "provider");
                this.LIZ.registerMethod(name, provider);
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.jsb.IExternalBrowserService
    public IExternalLiveHybridComponent createLynxComponent(Activity activity, final String url, final IExternalLiveLynxCallback iExternalLiveLynxCallback, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(url, "url");
        if (!z) {
            return null;
        }
        final HybridCard hybridCard = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).getHybridCard(activity, handleUrl(url, true), new CommonLifecycle() { // from class: X.1Is9
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                IExternalLiveLynxCallback iExternalLiveLynxCallback2;
                if (view != null && (iExternalLiveLynxCallback2 = iExternalLiveLynxCallback) != null) {
                    iExternalLiveLynxCallback2.onLoadSuccess(view);
                    iExternalLiveLynxCallback2.onRuntimeReady(view);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareTemplateEnd(boolean z2) {
                IExternalLiveLynxCallback iExternalLiveLynxCallback2 = iExternalLiveLynxCallback;
                if (iExternalLiveLynxCallback2 != null) {
                    iExternalLiveLynxCallback2.onTemplateLoaded(null, z2);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final boolean onFallback(int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                IExternalLiveLynxCallback iExternalLiveLynxCallback2 = iExternalLiveLynxCallback;
                if (iExternalLiveLynxCallback2 != null) {
                    return iExternalLiveLynxCallback2.onFallback(i, errorMessage);
                }
                return false;
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onInnerFallback(int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                IExternalLiveLynxCallback iExternalLiveLynxCallback2 = iExternalLiveLynxCallback;
                if (iExternalLiveLynxCallback2 != null) {
                    iExternalLiveLynxCallback2.onInnerFallback(i, errorMessage);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadStart(View view, boolean z2) {
                IExternalLiveLynxCallback iExternalLiveLynxCallback2;
                if (view != null && (iExternalLiveLynxCallback2 = iExternalLiveLynxCallback) != null) {
                    iExternalLiveLynxCallback2.onPageStart(view, null);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareTemplateEnd(boolean z2, String resFrom) {
                Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                IExternalLiveLynxCallback iExternalLiveLynxCallback2 = iExternalLiveLynxCallback;
                if (iExternalLiveLynxCallback2 != null) {
                    iExternalLiveLynxCallback2.onTemplateLoaded(null, z2, resFrom);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle
            public final boolean enableInvoke(String str, JSONObject jSONObject, String str2) {
                IExternalLiveLynxCallback iExternalLiveLynxCallback2 = iExternalLiveLynxCallback;
                if (iExternalLiveLynxCallback2 != null) {
                    return iExternalLiveLynxCallback2.enableInvoke(str, jSONObject, str2);
                }
                return true;
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onContainerError(View view, int i, String errorMessage) {
                IExternalLiveLynxCallback iExternalLiveLynxCallback2;
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                if (view != null && (iExternalLiveLynxCallback2 = iExternalLiveLynxCallback) != null) {
                    iExternalLiveLynxCallback2.onReceivedError(view, errorMessage);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str, String str2) {
                IExternalLiveLynxCallback iExternalLiveLynxCallback2;
                if (view != null && (iExternalLiveLynxCallback2 = iExternalLiveLynxCallback) != null) {
                    iExternalLiveLynxCallback2.onLoadFailed(view, str2);
                }
            }
        });
        if (hybridCard == null) {
            return null;
        }
        hybridCard.registerLynxLifecycleCallback(new C1538050q1A() { // from class: X.0q47
            {
                super(null);
            }

            @Override // X.C1538050q1A
            public final void LJIILIIL(LynxView lynxView, LynxViewClient.ScrollInfo scrollInfo) {
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                IExternalLiveLynxCallback.ExternalLiveLynxScrollInfo externalLiveLynxScrollInfo = null;
                if (scrollInfo != null && (str = scrollInfo.mTagName) != null && (str2 = scrollInfo.mScrollMonitorTag) != null) {
                    externalLiveLynxScrollInfo = new IExternalLiveLynxCallback.ExternalLiveLynxScrollInfo(str, str2);
                }
                IExternalLiveLynxCallback iExternalLiveLynxCallback2 = iExternalLiveLynxCallback;
                if (iExternalLiveLynxCallback2 != null) {
                    iExternalLiveLynxCallback2.onScrollStart(lynxView, externalLiveLynxScrollInfo);
                }
            }

            @Override // X.C1538050q1A
            public final void LJIILJJIL(LynxView lynxView, LynxViewClient.ScrollInfo scrollInfo) {
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                IExternalLiveLynxCallback.ExternalLiveLynxScrollInfo externalLiveLynxScrollInfo = null;
                if (scrollInfo != null && (str = scrollInfo.mTagName) != null && (str2 = scrollInfo.mScrollMonitorTag) != null) {
                    externalLiveLynxScrollInfo = new IExternalLiveLynxCallback.ExternalLiveLynxScrollInfo(str, str2);
                }
                IExternalLiveLynxCallback iExternalLiveLynxCallback2 = iExternalLiveLynxCallback;
                if (iExternalLiveLynxCallback2 != null) {
                    iExternalLiveLynxCallback2.onScrollStop(lynxView, externalLiveLynxScrollInfo);
                }
            }
        });
        return new IExternalLiveHybridComponent(url, hybridCard) { // from class: X.0oYu
            public final String LIZ;
            public final HybridCard LIZIZ;
            public final /* synthetic */ HybridCard LIZJ;

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final void reload() {
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final void updateData(Map<String, ? extends Object> data, boolean z2, String str) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final View getHybridView() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final String getUrl() {
                return this.LIZ;
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final void registerCrashMonitor() {
                this.LIZJ.registerCrashMonitor();
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final void release() {
                this.LIZJ.release();
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final void unRegisterCrashMonitor() {
                this.LIZJ.unRegisterCrashMonitor();
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final void updateData(Map<String, ? extends Object> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZJ.updateData(data);
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponentForSaas
            public final void loadUrl(String url2) {
                Intrinsics.checkNotNullParameter(url2, "url");
                this.LIZJ.load(url2, null);
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final void updateBusinessGlobalProps(Map<String, ? extends Object> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                HybridCard hybridCard2 = this.LIZJ;
                Intrinsics.checkNotNullParameter(hybridCard2, "<this>");
                HashMap map = new HashMap();
                map.put("initialBusinessProps", data);
                hybridCard2.updateGlobalProps(map);
            }

            {
                this.LIZJ = hybridCard;
                this.LIZ = url;
                this.LIZIZ = hybridCard;
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final void loadUrl(String url2, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(url2, "url");
                this.LIZJ.load(url2, map);
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(method, "method");
                this.LIZJ.registerMethod(name, method);
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final void renderTemplate(String url2, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(url2, "url");
                this.LIZJ.load(url2, map);
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final <T> void sendJsEvent(String event, T params) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZJ.sendJsEvent(event, params);
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final void registerMethod(String name, BaseStatefulMethod.Provider provider) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(provider, "provider");
                this.LIZJ.registerMethod(name, provider);
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.jsb.IExternalBrowserService
    public IExternalLiveHybridComponent createWebViewRecord(Activity activity, final String url, final IExternalLiveWebCallback iExternalLiveWebCallback, boolean z) {
        String strOptString;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt__StringsJVMKt.startsWith$default(url, "http", false, 2, null)) {
            strOptString = url;
        } else {
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            strOptString = UriUtils.optString(uri, "url", "");
        }
        if (!z) {
            return null;
        }
        Intrinsics.checkNotNull(strOptString);
        final HybridCard hybridCard = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).getHybridCard(activity, handleUrl(strOptString, false), new CommonLifecycle() { // from class: X.0oYw
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                IExternalLiveWebCallback iExternalLiveWebCallback2;
                if (view != null && (iExternalLiveWebCallback2 = iExternalLiveWebCallback) != null) {
                    iExternalLiveWebCallback2.onPageFinished((WebView) view, null);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadStart(View view, boolean z2) {
                IExternalLiveWebCallback iExternalLiveWebCallback2;
                if (view != null && (iExternalLiveWebCallback2 = iExternalLiveWebCallback) != null) {
                    iExternalLiveWebCallback2.onPageStarted((WebView) view, null);
                }
            }
        });
        if (hybridCard == null) {
            return null;
        }
        return new IExternalLiveHybridComponent(url, hybridCard) { // from class: X.0oYv
            public final String LIZ;
            public final HybridCard LIZIZ;
            public final /* synthetic */ HybridCard LIZJ;

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final void reload() {
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final void updateData(Map<String, ? extends Object> data, boolean z2, String str) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final View getHybridView() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final String getUrl() {
                return this.LIZ;
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final void registerCrashMonitor() {
                this.LIZJ.registerCrashMonitor();
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final void release() {
                this.LIZJ.release();
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final void unRegisterCrashMonitor() {
                this.LIZJ.unRegisterCrashMonitor();
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final void updateData(Map<String, ? extends Object> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZJ.updateData(data);
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponentForSaas
            public final void loadUrl(String url2) {
                Intrinsics.checkNotNullParameter(url2, "url");
                this.LIZJ.load(url2, null);
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final void updateBusinessGlobalProps(Map<String, ? extends Object> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                HybridCard hybridCard2 = this.LIZJ;
                Intrinsics.checkNotNullParameter(hybridCard2, "<this>");
                HashMap map = new HashMap();
                map.put("initialBusinessProps", data);
                hybridCard2.updateGlobalProps(map);
            }

            {
                this.LIZJ = hybridCard;
                this.LIZ = url;
                this.LIZIZ = hybridCard;
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final void loadUrl(String url2, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(url2, "url");
                this.LIZJ.load(url2, map);
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(method, "method");
                this.LIZJ.registerMethod(name, method);
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final void renderTemplate(String url2, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(url2, "url");
                this.LIZJ.load(url2, map);
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final <T> void sendJsEvent(String event, T params) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZJ.sendJsEvent(event, params);
            }

            @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent
            public final void registerMethod(String name, BaseStatefulMethod.Provider provider) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(provider, "provider");
                this.LIZJ.registerMethod(name, provider);
            }
        };
    }
}
