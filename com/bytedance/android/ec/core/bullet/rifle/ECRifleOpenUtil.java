package com.bytedance.android.ec.core.bullet.rifle;

import X.C0E51;
import X.C1548130qHQ;
import X.C363020E4z;
import X.C5802027x;
import X.C922303cI;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.bullet.monitor.MetricNames;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.monitor.ECBusinessMonitor;
import com.bytedance.android.ec.core.toolbox.utils.ScreenCompat;
import com.bytedance.android.ec.host.api.bullet.HostBulletBuilder;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerActivityStrategy;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.container.ContainerViewStubStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILynxBehaviorProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend;
import com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate;
import com.bytedance.ies.android.rifle.loader.BuiltPackageBundleType;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.lynx.LynxError;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ECRifleOpenUtil {
    public static final ECRifleOpenUtil INSTANCE = new ECRifleOpenUtil();

    @JvmStatic
    public static final boolean checkIsRifleUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!ECSettingKeys.getEC_LEGACY_CAN_USE_RIFLE() || !TextUtils.equals(Uri.parse(url).getQueryParameter("use_rifle"), ProfileManager.VERSION)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, java.lang.Object, java.lang.String] */
    @JvmStatic
    public static final void openWithActivity(final Context context, String url, Bundle bundle) {
        IResourceLoadDepend iResourceLoadDepend;
        String strLIZ;
        IAdapterService iAdapterService;
        IVideoFloatWindowAdapter liveWindowService;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        if (!ECSettingKeys.getEC_LEGACY_CAN_USE_RIFLE()) {
            ECRouterService.INSTANCE.openSchema(context, url);
            return;
        }
        ECBusinessMonitor.INSTANCE.monitorHybridSchemaFromOuter(url, true, true);
        if (Intrinsics.areEqual(Uri.parse(url).getQueryParameter("channel"), "fe_lynx_commerce_buynow") && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            liveWindowService.stopShowFloatInNextLifecycle();
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? LIZIZ = ECMegaUrlDataUtils.INSTANCE.LIZIZ(url, "", true, false);
        objectRef.element = LIZIZ;
        ?? url2 = C5802027x.LIZ(LIZIZ);
        objectRef.element = url2;
        Intrinsics.checkNotNullParameter(url2, "url");
        if (C363020E4z.LIZIZ(url2) && (strLIZ = C363020E4z.LIZ(url2)) != null) {
            HashMap map = (HashMap) C363020E4z.LIZ;
            if (map.get(url2) != null) {
                map.remove(url2);
            }
            C0E51 c0e51 = new C0E51(strLIZ);
            String metricName = MetricNames.DURATION.getMetricNames();
            Intrinsics.checkNotNullParameter(metricName, "metricName");
            ((HashMap) c0e51.LIZIZ).put(metricName, Long.valueOf(SystemClock.elapsedRealtime()));
            map.put(url2, c0e51);
        }
        C363020E4z.LIZJ((String) objectRef.element);
        RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with((String) objectRef.element, new ContainerActivityStrategy() { // from class: X.0qIT
            @Override // com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
            public final Context getContext() {
                return context;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerActivityStrategy
            public final BaseBulletActivityDelegate getActivityDelegate() {
                final Ref.ObjectRef<String> objectRef2 = objectRef;
                return new BaseBulletActivityDelegate() { // from class: X.0E50
                    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                    public final void onCreate(Activity activity, Bundle bundle2) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                    public final void onPause(Activity activity) {
                        String strLIZ2;
                        FpsTracer fpsTracer;
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        String url3 = objectRef2.element;
                        Intrinsics.checkNotNullParameter(url3, "url");
                        if (C363020E4z.LIZIZ(url3) && C363020E4z.LIZ(url3) != null && (fpsTracer = C363020E4z.LIZIZ.get(url3)) != null) {
                            fpsTracer.stop();
                        }
                        String url4 = objectRef2.element;
                        Intrinsics.checkNotNullParameter(url4, "url");
                        if (C363020E4z.LIZIZ(url4) && (strLIZ2 = C363020E4z.LIZ(url4)) != null) {
                            ApmAgent.removePerfTag("e_commerce", strLIZ2);
                            HashMap map2 = new HashMap();
                            map2.put("e_commerce", "e_commerce_exit");
                            Npth.addTags(map2);
                        }
                    }

                    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                    public final void onResume(Activity activity) {
                        String strLIZ2;
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        String url3 = objectRef2.element;
                        Intrinsics.checkNotNullParameter(url3, "url");
                        if (C363020E4z.LIZIZ(url3) && (strLIZ2 = C363020E4z.LIZ(url3)) != null) {
                            HashMap<String, FpsTracer> map2 = C363020E4z.LIZIZ;
                            if (map2.get(url3) == null) {
                                map2.put(url3, new FpsTracer(strLIZ2));
                            }
                            FpsTracer fpsTracer = map2.get(url3);
                            if (fpsTracer != null) {
                                fpsTracer.start();
                            }
                        }
                        C363020E4z.LIZJ(objectRef2.element);
                    }
                };
            }
        });
        rifleLoaderBuilderWith.params(bundle);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Float currentFontScale = ECAppInfoService.INSTANCE.getCurrentFontScale();
        if (currentFontScale != null) {
            linkedHashMap.put("font_scale", Float.valueOf(currentFontScale.floatValue()));
        }
        linkedHashMap.put("bottomBarHeight", Integer.valueOf(C922303cI.LIZ(Integer.valueOf(ScreenCompat.LIZIZ(context)))));
        rifleLoaderBuilderWith.lynxGlobalPropsMap(linkedHashMap);
        rifleLoaderBuilderWith.bridgeMethodProvider(C1548130qHQ.LIZ);
        rifleLoaderBuilderWith.lynxBehaviorProvider(new ILynxBehaviorProvider() { // from class: X.0qHO
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILynxBehaviorProvider
            public final List<Object> createBehaviors(ContextProviderFactory providerFactory) {
                List<Object> listInvoke;
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                ArrayList arrayList = new ArrayList();
                Function1<ContextProviderFactory, List<Object>> lynxBehaviorProvider = HostBulletBuilder.INSTANCE.getLynxBehaviorProvider();
                if (lynxBehaviorProvider != null && (listInvoke = lynxBehaviorProvider.invoke(providerFactory)) != null) {
                    arrayList.addAll(listInvoke);
                }
                return arrayList;
            }
        });
        Object rifleResourceLoadDepend = HostBulletBuilder.INSTANCE.getRifleResourceLoadDepend();
        if (rifleResourceLoadDepend instanceof IResourceLoadDepend) {
            iResourceLoadDepend = (IResourceLoadDepend) rifleResourceLoadDepend;
        } else {
            iResourceLoadDepend = null;
        }
        rifleLoaderBuilderWith.resourceLoaderDepend(iResourceLoadDepend);
        rifleLoaderBuilderWith.dependBuiltPackageBundle(BuiltPackageBundleType.SHOPPING);
        rifleLoaderBuilderWith.uriLoadDelegate(new BaseUriLoadDelegate() { // from class: X.0kai
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException {
                Intrinsics.checkNotNullParameter(uri, "uri");
                C363020E4z.LIZLLL(objectRef.element, true);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) throws JSONException {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLoadFail(uri, e);
                C363020E4z.LIZLLL(objectRef.element, false);
            }
        });
        rifleLoaderBuilderWith.lynxClientDelegate(new BaseLynxClientDelegate() { // from class: X.0qHN
            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onReceivedError(IKitViewService iKitViewService, LynxError lynxError) throws JSONException {
                IServiceToken context2;
                IMonitorReportService iMonitorReportService;
                if (lynxError != null) {
                    if ((lynxError.getCode() == 100 || lynxError.getCode() == 1201) && iKitViewService != null && (context2 = iKitViewService.getContext()) != null && (iMonitorReportService = (IMonitorReportService) context2.getService(IMonitorReportService.class)) != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("gecko_unzip_type", HostBulletBuilder.INSTANCE.getGeckoUnzipType());
                        jSONObject.put(PushMessageHelper.ERROR_MESSAGE, lynxError.getMsg());
                        jSONObject.put("error_code", lynxError.getCode());
                        jSONObject.put("template_url", lynxError.getTemplateFilePath());
                        jSONObject.put("template_from", lynxError.getTemplateLoadFrom());
                        jSONObject.put("trigger", "lynx_error");
                        iMonitorReportService.report(new ReportInfo("gecko_unzip_ab", null, null, jSONObject, null, Boolean.FALSE, null, null));
                    }
                }
            }
        });
        rifleLoaderBuilderWith.load();
    }

    @JvmStatic
    public static final IRifleContainerHandler openWithView(final Context context, final ViewStub viewStub, String url, Bundle bundle, BaseUriLoadDelegate baseUriLoadDelegate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        Intrinsics.checkNotNullParameter(url, "url");
        IResourceLoadDepend iResourceLoadDepend = null;
        if (!ECSettingKeys.getEC_LEGACY_CAN_USE_RIFLE()) {
            return null;
        }
        ECBusinessMonitor.INSTANCE.monitorHybridSchemaFromOuter(url, true, false);
        RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(url, new ContainerViewStubStrategy() { // from class: X.0kaj
            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStubStrategy, com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
            public final Context getContext() {
                return context;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStubStrategy
            public final ViewStub getViewStub() {
                return viewStub;
            }
        });
        rifleLoaderBuilderWith.params(bundle);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Float currentFontScale = ECAppInfoService.INSTANCE.getCurrentFontScale();
        if (currentFontScale != null) {
            linkedHashMap.put("font_scale", Float.valueOf(currentFontScale.floatValue()));
        }
        linkedHashMap.put("bottomBarHeight", Integer.valueOf(C922303cI.LIZ(Integer.valueOf(ScreenCompat.LIZIZ(context)))));
        rifleLoaderBuilderWith.lynxGlobalPropsMap(linkedHashMap);
        rifleLoaderBuilderWith.bridgeMethodProvider(C1548130qHQ.LIZ);
        Object rifleResourceLoadDepend = HostBulletBuilder.INSTANCE.getRifleResourceLoadDepend();
        if (rifleResourceLoadDepend instanceof IResourceLoadDepend) {
            iResourceLoadDepend = (IResourceLoadDepend) rifleResourceLoadDepend;
        }
        rifleLoaderBuilderWith.resourceLoaderDepend(iResourceLoadDepend);
        rifleLoaderBuilderWith.dependBuiltPackageBundle(BuiltPackageBundleType.SHOPPING);
        rifleLoaderBuilderWith.uriLoadDelegate(baseUriLoadDelegate);
        rifleLoaderBuilderWith.loadingViewSetter(new ILoadingViewSetter() { // from class: X.0qQw
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final int getGravity() {
                return 17;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final void onLoadStart() {
                ILoadingViewSetter.DefaultImpls.onLoadStart(this);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final FrameLayout.LayoutParams getLayoutParams() {
                return ILoadingViewSetter.DefaultImpls.getLayoutParams(this);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final int[] getMargin() {
                return ILoadingViewSetter.DefaultImpls.getMargin(this);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final View getLoadingView(Context context2) {
                return ILoadingViewSetter.DefaultImpls.getLoadingView(this, context2);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final void onWebProgressUpdate(WebView webView, int i) {
                ILoadingViewSetter.DefaultImpls.onWebProgressUpdate(this, webView, i);
            }
        });
        return rifleLoaderBuilderWith.load();
    }

    @JvmStatic
    public static final IRifleContainerHandler openWithView(final Context context, final ViewGroup viewGroup, String url, Bundle bundle, final ViewGroup.LayoutParams layoutParams, IBulletLifeCycle iBulletLifeCycle, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(url, "url");
        IResourceLoadDepend iResourceLoadDepend = null;
        if (!ECSettingKeys.getEC_LEGACY_CAN_USE_RIFLE()) {
            return null;
        }
        ECBusinessMonitor.INSTANCE.monitorHybridSchemaFromOuter(url, true, false);
        RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(url, new ContainerViewStrategy() { // from class: X.0qIV
            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
            public final boolean needAutoReleaseWhenDetached() {
                return false;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
            public final ViewGroup getContainerView() {
                return viewGroup;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy, com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
            public final Context getContext() {
                return context;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
            public final ViewGroup.LayoutParams getLayoutParams() {
                ViewGroup.LayoutParams layoutParams2 = layoutParams;
                if (layoutParams2 != null) {
                    return layoutParams2;
                }
                return new ViewGroup.LayoutParams(-1, -2);
            }
        });
        rifleLoaderBuilderWith.params(bundle);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Float currentFontScale = ECAppInfoService.INSTANCE.getCurrentFontScale();
        if (currentFontScale != null) {
            linkedHashMap.put("font_scale", Float.valueOf(currentFontScale.floatValue()));
        }
        linkedHashMap.put("bottomBarHeight", Integer.valueOf(C922303cI.LIZ(Integer.valueOf(ScreenCompat.LIZIZ(context)))));
        rifleLoaderBuilderWith.lynxGlobalPropsMap(linkedHashMap);
        rifleLoaderBuilderWith.bridgeMethodProvider(C1548130qHQ.LIZ);
        Object rifleResourceLoadDepend = HostBulletBuilder.INSTANCE.getRifleResourceLoadDepend();
        if (rifleResourceLoadDepend instanceof IResourceLoadDepend) {
            iResourceLoadDepend = (IResourceLoadDepend) rifleResourceLoadDepend;
        }
        rifleLoaderBuilderWith.resourceLoaderDepend(iResourceLoadDepend);
        rifleLoaderBuilderWith.dependBuiltPackageBundle(BuiltPackageBundleType.SHOPPING);
        rifleLoaderBuilderWith.uriLoadDelegate(iBulletLifeCycle);
        rifleLoaderBuilderWith.lynxClientDelegate(new BaseLynxClientDelegate() { // from class: X.0qIU
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onReceivedError(IKitViewService iKitViewService, String str) {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onReceivedError(IKitViewService iKitViewService, LynxError lynxError) {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        rifleLoaderBuilderWith.loadingViewSetter(new ILoadingViewSetter() { // from class: X.0qQx
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final int getGravity() {
                return 17;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final void onLoadStart() {
                ILoadingViewSetter.DefaultImpls.onLoadStart(this);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final FrameLayout.LayoutParams getLayoutParams() {
                return ILoadingViewSetter.DefaultImpls.getLayoutParams(this);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final int[] getMargin() {
                return ILoadingViewSetter.DefaultImpls.getMargin(this);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final View getLoadingView(Context context2) {
                return ILoadingViewSetter.DefaultImpls.getLoadingView(this, context2);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final void onWebProgressUpdate(WebView webView, int i) {
                ILoadingViewSetter.DefaultImpls.onWebProgressUpdate(this, webView, i);
            }
        });
        return rifleLoaderBuilderWith.load();
    }
}
