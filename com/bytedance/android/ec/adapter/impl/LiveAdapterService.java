package com.bytedance.android.ec.adapter.impl;

import X.AbstractC2271091Do8;
import X.C1486130ofQ;
import X.C1606010rmm;
import X.C904880ZVb;
import X.C934580aJp;
import X.InterfaceC2339661GbR;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.bridge.method.abs.PrerenderParamModel;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.android.annie.ng.config.PrerenderConfig;
import com.bytedance.android.annie.resource.ResourceLoaderHelper;
import com.bytedance.android.annie.service.prerender.OnPrerenderCallBack;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.ec.adapter.api.FloatExtra;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IECCommodityNoFilterUploadCallBack;
import com.bytedance.android.ec.adapter.api.IFloatLiveWindow;
import com.bytedance.android.ec.adapter.api.IFragmentDispatcher;
import com.bytedance.android.ec.adapter.api.ILIvePerformanceAdapter;
import com.bytedance.android.ec.adapter.api.IUxTracerAdapter;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.adapter.api.auth.IECNewAuthReport;
import com.bytedance.android.ec.adapter.api.browser.IECActivityResultListener;
import com.bytedance.android.ec.adapter.api.browser.IExternalAnnieComponent;
import com.bytedance.android.ec.adapter.api.browser.IExternalAnnieLifecycleAdapter;
import com.bytedance.android.ec.adapter.api.browser.IExternalAnnieOnPrerenderCallback;
import com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter;
import com.bytedance.android.ec.adapter.api.browser.IExternalJsBridgeMethodInjectorAdapter;
import com.bytedance.android.ec.adapter.api.browser.IExternalLiveHybridComponentAdapter;
import com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter;
import com.bytedance.android.ec.adapter.api.browser.IExternalLiveWebCallbackAdapter;
import com.bytedance.android.ec.adapter.api.browser.IExternalLynxComponentAdapter;
import com.bytedance.android.ec.adapter.api.browser.IOuterAnnieCardCallbackAdapter;
import com.bytedance.android.ec.adapter.api.browser.IOuterAnnieCardComponentAdapter;
import com.bytedance.android.ec.adapter.api.controller.IECLiveRoomControllerProvider;
import com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub;
import com.bytedance.android.ec.adapter.api.messagev2.IMessageManagerService;
import com.bytedance.android.ec.adapter.api.model.ECLiveMode;
import com.bytedance.android.ec.adapter.api.model.msg.AbsECLiveMessage;
import com.bytedance.android.ec.adapter.api.performance.ECBasePerformanceStrategyTask;
import com.bytedance.android.ec.adapter.api.player.ECLiveRequest;
import com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient;
import com.bytedance.android.ec.adapter.api.player.IECPlayerView;
import com.bytedance.android.ec.adapter.api.player.IECPlayerViewService;
import com.bytedance.android.ec.adapter.api.strategy.IStrategyService;
import com.bytedance.android.ec.adapter.impl.adapters.UxTracerAdapter;
import com.bytedance.android.ec.adapter.impl.adapters.VideoFloatWindowAdapter;
import com.bytedance.android.ec.adapter.impl.converter.LiveRoomControllerProviderImpl;
import com.bytedance.android.ec.adapter.impl.messagev2.MessageManagerService;
import com.bytedance.android.ec.adapter.impl.strategy.ECStrategyService;
import com.bytedance.android.ec.adapter.impl.utils.MessageUtil;
import com.bytedance.android.ec.core.address.AddressSDK;
import com.bytedance.android.ec.core.utils.ECLiveEntranceMonitor;
import com.bytedance.android.ec.model.hybrid.IECBridgeMethod;
import com.bytedance.android.ec.sdk.helper.ECLocalError;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.live.platformplayer.model.LivePanelEvent;
import com.bytedance.android.live.platformplayer.model.LivePanelType;
import com.bytedance.android.live.platformplayer.service.IStreamAutoAdapterService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.browse.ILiveBrowserService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.jsb.ExternalJsBridgeMethodInjector;
import com.bytedance.android.livesdkapi.jsb.IExternalBrowserService;
import com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent;
import com.bytedance.android.livesdkapi.jsb.IExternalLiveLynxCallback;
import com.bytedance.android.livesdkapi.jsb.IExternalLiveWebCallback;
import com.bytedance.android.livesdkapi.jsb.IOuterAnnieCardCallback;
import com.bytedance.android.livesdkapi.jsb.IOuterAnnieCardComponent;
import com.bytedance.android.livesdkapi.model.AbsLiveMessage;
import com.bytedance.android.livesdkapi.model.LiveStreamType;
import com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyMonitor;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.service.ICommodityNoFilterUploadCallBack;
import com.bytedance.android.livesdkapi.service.ICurrentInteractionUiAction;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS182S1100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LiveAdapterService implements IAdapterService {
    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void doDouyinAuth(Activity activity, String source, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final MutableLiveData<Boolean> getAppEnterBackgroundOb() {
        return null;
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final IECNewAuthReport getAuthReport() {
        return null;
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void getCurrentAccountPhoneNumber(Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void isPhoneNumberUsedInDouyin(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void loginUserAgreeAuth(Activity activity, String enterFrom, String enterMethod, String source, boolean z, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final Dialog showProtocolConfirmDialog(Context context, String source, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        return null;
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final IFragmentDispatcher getFragmentDispatcher() {
        return new IFragmentDispatcher() { // from class: X.1Il7
            public static final C2396611Il6 LIZIZ = C2396611Il6.LIZ;

            @Override // com.bytedance.android.ec.adapter.api.IFragmentDispatcher
            public final void onActivityCreated(DialogFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                LIZIZ.onActivityCreated(fragment);
            }

            @Override // com.bytedance.android.ec.adapter.api.IFragmentDispatcher
            public final void onCreate(DialogFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                LIZIZ.onCreate(fragment);
            }

            @Override // com.bytedance.android.ec.adapter.api.IFragmentDispatcher
            public final void onDestroy(DialogFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                LIZIZ.onDestroy(fragment);
            }

            @Override // com.bytedance.android.ec.adapter.api.IFragmentDispatcher
            public final void onDestroyView(DialogFragment fragment, FrameLayout rootView) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                LIZIZ.onDestroyView(fragment, rootView);
            }

            @Override // com.bytedance.android.ec.adapter.api.IFragmentDispatcher
            public final void onDismiss(DialogFragment fragment, FrameLayout rootView) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                LIZIZ.onDismiss(fragment, rootView);
            }

            @Override // com.bytedance.android.ec.adapter.api.IFragmentDispatcher
            public final void onPause(DialogFragment fragment, FrameLayout rootView) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                LIZIZ.onPause(fragment, rootView);
            }

            @Override // com.bytedance.android.ec.adapter.api.IFragmentDispatcher
            public final void onResume(DialogFragment fragment, FrameLayout rootView) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                LIZIZ.onResume(fragment, rootView);
            }

            @Override // com.bytedance.android.ec.adapter.api.IFragmentDispatcher
            public final void onStart(DialogFragment fragment, FrameLayout rootView) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                LIZIZ.onStart(fragment, rootView);
            }

            @Override // com.bytedance.android.ec.adapter.api.IFragmentDispatcher
            public final void onStop(DialogFragment fragment, FrameLayout rootView) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                LIZIZ.onStop(fragment, rootView);
            }

            @Override // com.bytedance.android.ec.adapter.api.IFragmentDispatcher
            public final void onViewCreated(DialogFragment fragment, FrameLayout rootView) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                LIZIZ.onViewCreated(fragment, rootView);
            }
        };
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final IExternalHybridServiceAdapter getIExternaHybridService() {
        return new IExternalHybridServiceAdapter() { // from class: X.0q42
            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter
            public final IExternalAnnieComponent createAnnieComponent(Context context, String url, IExternalAnnieLifecycleAdapter lifecycle) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                return null;
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter
            public final boolean isAnnieInit() {
                return C1482800oa3.LJI;
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter
            public final IExternalJsBridgeMethodInjectorAdapter getExternalJsBridgeMethodInjectorAdapter() {
                return new IExternalJsBridgeMethodInjectorAdapter() { // from class: X.0q43
                    @Override // com.bytedance.android.ec.adapter.api.browser.IExternalJsBridgeMethodInjectorAdapter
                    public final void addStatefulMethodsForFragmentScene(Function0<? extends Map<String, ? extends BaseStatefulMethod.Provider>> methods) {
                        Intrinsics.checkNotNullParameter(methods, "methods");
                        ExternalJsBridgeMethodInjector.LIZ.getStatefulMethodsProvidersForFragmentScene().add(methods);
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IExternalJsBridgeMethodInjectorAdapter
                    public final BaseStatefulMethod<JSONObject, Object> liveBridgeMethodAdapter(final IECBridgeMethod bridgeMethod) {
                        Intrinsics.checkNotNullParameter(bridgeMethod, "bridgeMethod");
                        return new BaseStatefulMethod<JSONObject, Object>() { // from class: X.0qHY
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void onTerminate() {
                                bridgeMethod.release();
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseMethod
                            public final PermissionGroup getPermissionGroup() {
                                int i = C1548310qHi.LIZ[bridgeMethod.getAccess().ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i == 3) {
                                            return PermissionGroup.PRIVATE;
                                        }
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    return PermissionGroup.PROTECTED;
                                }
                                return PermissionGroup.PUBLIC;
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(JSONObject jSONObject, final CallContext context) {
                                JSONObject params = jSONObject;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                bridgeMethod.handle(context.getContext(), params, new IECBridgeMethod.ICallback() { // from class: X.0qHb
                                    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod.ICallback
                                    public final void onError(int i, String message, JSONObject data) {
                                        Intrinsics.checkNotNullParameter(message, "message");
                                        Intrinsics.checkNotNullParameter(data, "data");
                                    }

                                    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod.ICallback
                                    public final void onComplete(JSONObject data) {
                                        Intrinsics.checkNotNullParameter(data, "data");
                                        finishWithResult(data);
                                    }

                                    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod.ICallback
                                    public final void onError(int i, String message) {
                                        Intrinsics.checkNotNullParameter(message, "message");
                                        finishWithFailure(new Throwable(message));
                                    }
                                }, new IECBridgeMethod.IEventSender() { // from class: X.0qHf
                                    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod.IEventSender
                                    public final void sendEvent(String name, JSONObject params2) {
                                        Intrinsics.checkNotNullParameter(name, "name");
                                        Intrinsics.checkNotNullParameter(params2, "params");
                                        context.sendJsEvent(name, params2);
                                    }
                                }, context);
                            }
                        };
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IExternalJsBridgeMethodInjectorAdapter
                    public final BaseStatefulMethod<JSONObject, Object> liveBridgeMethodNeedActivityResultAdapter(final IECBridgeMethod bridgeMethod) {
                        Intrinsics.checkNotNullParameter(bridgeMethod, "bridgeMethod");
                        return new AbstractC1421500mzB<JSONObject, Object>() { // from class: X.0qHZ
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void onTerminate() {
                                bridgeMethod.release();
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseMethod
                            public final PermissionGroup getPermissionGroup() {
                                int i = C1548320qHj.LIZ[bridgeMethod.getAccess().ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i == 3) {
                                            return PermissionGroup.PRIVATE;
                                        }
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    return PermissionGroup.PROTECTED;
                                }
                                return PermissionGroup.PUBLIC;
                            }

                            @Override // X.InterfaceC1421450mz6
                            public final void LJII(HybridFragment fragment) {
                                Intrinsics.checkNotNullParameter(fragment, "fragment");
                                setFragment(fragment);
                            }

                            @Override // X.InterfaceC1421440mz5
                            public final void setFragment(Fragment fragment) {
                                IECActivityResultListener iECActivityResultListener;
                                Intrinsics.checkNotNullParameter(fragment, "fragment");
                                IECBridgeMethod iECBridgeMethod = bridgeMethod;
                                if ((iECBridgeMethod instanceof IECActivityResultListener) && (iECActivityResultListener = (IECActivityResultListener) iECBridgeMethod) != null) {
                                    iECActivityResultListener.setFragment(fragment);
                                }
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(JSONObject jSONObject, final CallContext context) {
                                JSONObject params = jSONObject;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                bridgeMethod.handle(context.getContext(), params, new IECBridgeMethod.ICallback() { // from class: X.0qHc
                                    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod.ICallback
                                    public final void onError(int i, String message, JSONObject data) {
                                        Intrinsics.checkNotNullParameter(message, "message");
                                        Intrinsics.checkNotNullParameter(data, "data");
                                    }

                                    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod.ICallback
                                    public final void onComplete(JSONObject data) {
                                        Intrinsics.checkNotNullParameter(data, "data");
                                        finishWithResult(data);
                                    }

                                    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod.ICallback
                                    public final void onError(int i, String message) {
                                        Intrinsics.checkNotNullParameter(message, "message");
                                        finishWithFailure(new Throwable(message));
                                    }
                                }, new IECBridgeMethod.IEventSender() { // from class: X.0qHg
                                    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod.IEventSender
                                    public final void sendEvent(String name, JSONObject params2) {
                                        Intrinsics.checkNotNullParameter(name, "name");
                                        Intrinsics.checkNotNullParameter(params2, "params");
                                        context.sendJsEvent(name, params2);
                                    }
                                }, context);
                            }

                            @Override // X.InterfaceC1421440mz5
                            public final void onActivityResult(int i, int i2, Intent intent) {
                                IECActivityResultListener iECActivityResultListener;
                                IECBridgeMethod iECBridgeMethod = bridgeMethod;
                                if ((iECBridgeMethod instanceof IECActivityResultListener) && (iECActivityResultListener = (IECActivityResultListener) iECBridgeMethod) != null) {
                                    iECActivityResultListener.onActivityResult(i, i2, intent);
                                }
                            }
                        };
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IExternalJsBridgeMethodInjectorAdapter
                    public final void addStatefulMethods(Function0<? extends Map<String, ? extends BaseStatefulMethod.Provider>> methods) {
                        Intrinsics.checkNotNullParameter(methods, "methods");
                        ExternalJsBridgeMethodInjector.LIZ.getClass();
                        ((CopyOnWriteArrayList) ExternalJsBridgeMethodInjector.LIZJ).add(methods);
                    }
                };
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter
            public final boolean initAnnie() {
                if (ServiceManager.getService(IExternalBrowserService.class) == null) {
                    return false;
                }
                IExternalBrowserService iExternalBrowserService = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class);
                if (iExternalBrowserService != null) {
                    iExternalBrowserService.initAnnie();
                    return true;
                }
                return true;
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter
            public final boolean initAnnieXCardLiveEnv() {
                IExternalBrowserService iExternalBrowserService;
                if (ServiceManager.getService(IExternalBrowserService.class) == null || (iExternalBrowserService = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class)) == null) {
                    return false;
                }
                return iExternalBrowserService.initAnnieXCardLiveEnv();
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter
            public final void enqueueEvent(String eventName, JSONObject params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                IExternalBrowserService iExternalBrowserService = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class);
                if (iExternalBrowserService != null) {
                    iExternalBrowserService.enqueueEvent(eventName, params);
                }
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter
            public final <T> void sendEventToAllJsBridges(String event, T t2) {
                Intrinsics.checkNotNullParameter(event, "event");
                IExternalBrowserService iExternalBrowserService = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class);
                if (iExternalBrowserService != null) {
                    iExternalBrowserService.sendEventToAllJsBridges(event, t2);
                }
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter
            public final void preloadResourceForLynx(String str, boolean z) {
                IHybridComponent.HybridType hybridType;
                IExternalBrowserService iExternalBrowserService;
                if (!C1482800oa3.LJI && (iExternalBrowserService = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class)) != null) {
                    iExternalBrowserService.initAnnie();
                }
                if (z) {
                    hybridType = IHybridComponent.HybridType.LYNX;
                } else {
                    hybridType = IHybridComponent.HybridType.H5;
                }
                ResourceLoaderHelper.preload$default(str, null, "json", "", null, null, hybridType, 48, null);
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter
            public final void releasePrerender(String schema, String bizKey) {
                boolean z;
                Object objValueOf;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(bizKey, "bizKey");
                ((ILiveBrowserService) ServiceManager.LJIIJ(ILiveBrowserService.class)).initAnnie();
                if (!Intrinsics.areEqual(AnnieConfigSettingKeys.ANNIEX_ENABLE_PRE_RENDER_FIX.LIZ(), Boolean.FALSE)) {
                    C1538730q2G.LIZLLL = null;
                    Uri uri = Uri.parse(schema);
                    String queryParameter = uri.getQueryParameter("url");
                    if (queryParameter != null && queryParameter.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("releasePrerender ：url == null schema is: ");
                        sb.append(schema);
                        C1484260ocP.LIZIZ("Annie", StringBuilderCache.release(sb), false);
                        return;
                    }
                    String queryParameter2 = uri.getQueryParameter("prerender_cache_key");
                    if (queryParameter2 != null && queryParameter2.length() != 0) {
                        try {
                            Uri uri2 = Uri.parse(queryParameter);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(uri2.getScheme());
                            sb2.append(':');
                            if (uri2.getPort() == -1) {
                                objValueOf = "";
                            } else {
                                objValueOf = Integer.valueOf(uri2.getPort());
                            }
                            sb2.append(objValueOf);
                            sb2.append("//");
                            sb2.append(uri2.getHost());
                            sb2.append(uri2.getPath());
                            String strRelease = StringBuilderCache.release(sb2);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(strRelease);
                            sb3.append('_');
                            sb3.append(queryParameter2);
                            String strRelease2 = StringBuilderCache.release(sb3);
                            if (!C1538730q2G.LIZLLL(bizKey, strRelease2)) {
                                return;
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("releasePrerender ：当前缓存中已存在指定card schema is: ");
                            sb4.append(schema);
                            C1484260ocP.LIZIZ("Annie", StringBuilderCache.release(sb4), false);
                            C1538730q2G.LJFF(strRelease2, bizKey, true);
                            ConcurrentHashMap<String, WeakReference<Disposable>> concurrentHashMap = C1538730q2G.LIZIZ;
                            WeakReference<Disposable> weakReference = concurrentHashMap.get(strRelease2);
                            if (weakReference == null) {
                                return;
                            }
                            concurrentHashMap.remove(strRelease2);
                            Disposable disposable = weakReference.get();
                            if (disposable == null || disposable.isDisposed()) {
                                return;
                            }
                            disposable.dispose();
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.ann.se.pre7.ann14", "relpre16", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("releasePrerender ：解析schema种的url失败:");
                            sb5.append(schema);
                            C1484260ocP.LIZIZ("Annie", StringBuilderCache.release(sb5), false);
                            return;
                        }
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("releasePrerender ：prerenderCacheKey == null schema is: ");
                    sb6.append(schema);
                    C1484260ocP.LIZIZ("Annie", StringBuilderCache.release(sb6), false);
                }
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter
            public final JSONObject readGeckoFromChannel(String pageUrl, String channel, String configName) {
                Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
                Intrinsics.checkNotNullParameter(channel, "channel");
                Intrinsics.checkNotNullParameter(configName, "configName");
                IExternalBrowserService iExternalBrowserService = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class);
                if (iExternalBrowserService != null) {
                    return iExternalBrowserService.readGeckoFromChannel(pageUrl, channel, configName);
                }
                return null;
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter
            public final String tranceUrlToGeckoUrl(String url, String channel, String bundle) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(channel, "channel");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                return ((IExternalBrowserService) ServiceManager.LJIIJ(IExternalBrowserService.class)).conversionUrlToGeckoUrl(url, channel, bundle);
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter
            public final IOuterAnnieCardComponentAdapter createAnnieCardComponent(Context context, Uri uri, final IOuterAnnieCardCallbackAdapter callback) {
                final IOuterAnnieCardComponent iOuterAnnieCardComponentCreateAnnieCardComponent;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(callback, "callback");
                IExternalBrowserService iExternalBrowserService = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class);
                if (iExternalBrowserService == null || (iOuterAnnieCardComponentCreateAnnieCardComponent = iExternalBrowserService.createAnnieCardComponent(context, uri, new IOuterAnnieCardCallback() { // from class: X.0q46
                    @Override // com.bytedance.android.livesdkapi.jsb.IOuterAnnieCardCallback
                    public final void onLoadSuccess(View view) {
                        callback.onLoadSuccess(view);
                    }

                    @Override // com.bytedance.android.livesdkapi.jsb.IOuterAnnieCardCallback
                    public final void onPrepareTemplateEnd(boolean z, String resFrom) {
                        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                        callback.onPrepareTemplateEnd(z, resFrom);
                    }

                    @Override // com.bytedance.android.livesdkapi.jsb.IOuterAnnieCardCallback
                    public final void onLoadFail(View view, String str, String str2) {
                        callback.onLoadFail(view, str, str2);
                    }
                })) == null) {
                    return null;
                }
                return new IOuterAnnieCardComponentAdapter() { // from class: X.0quF
                    @Override // com.bytedance.android.ec.adapter.api.browser.IOuterAnnieCardComponentAdapter
                    public final void registerCrashMonitor() {
                        IOuterAnnieCardComponentAdapter.DefaultImpls.registerCrashMonitor(this);
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IOuterAnnieCardComponentAdapter
                    public final void unRegisterCrashMonitor() {
                        IOuterAnnieCardComponentAdapter.DefaultImpls.unRegisterCrashMonitor(this);
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IOuterAnnieCardComponentAdapter
                    public final View getHybridView() {
                        return iOuterAnnieCardComponentCreateAnnieCardComponent.getHybridView();
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IOuterAnnieCardComponentAdapter
                    public final View getMView() {
                        return iOuterAnnieCardComponentCreateAnnieCardComponent.getMView();
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IOuterAnnieCardComponentAdapter
                    public final void release() {
                        iOuterAnnieCardComponentCreateAnnieCardComponent.release();
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IOuterAnnieCardComponentAdapter
                    public final void injectCrashMonitor(LifecycleOwner lifecycleOwner) {
                        IOuterAnnieCardComponentAdapter.DefaultImpls.injectCrashMonitor(this, lifecycleOwner);
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IOuterAnnieCardComponentAdapter
                    public final void updateData(Map<String, ? extends Object> data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        iOuterAnnieCardComponentCreateAnnieCardComponent.updateData(data);
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IOuterAnnieCardComponentAdapter
                    public final void load(String str, Map<String, ? extends Object> map) {
                        iOuterAnnieCardComponentCreateAnnieCardComponent.load(str, map);
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IOuterAnnieCardComponentAdapter
                    public final <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
                        Intrinsics.checkNotNullParameter(name, "name");
                        Intrinsics.checkNotNullParameter(method, "method");
                        iOuterAnnieCardComponentCreateAnnieCardComponent.registerMethod(name, method);
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IOuterAnnieCardComponentAdapter
                    public final <T> void sendJsEvent(String name, T data) {
                        Intrinsics.checkNotNullParameter(name, "name");
                        Intrinsics.checkNotNullParameter(data, "data");
                        iOuterAnnieCardComponentCreateAnnieCardComponent.sendJsEvent(name, data);
                    }

                    @Override // com.bytedance.android.ec.adapter.api.browser.IOuterAnnieCardComponentAdapter
                    public final void registerMethod(String name, BaseStatefulMethod.Provider provider) {
                        Intrinsics.checkNotNullParameter(name, "name");
                        Intrinsics.checkNotNullParameter(provider, "provider");
                        iOuterAnnieCardComponentCreateAnnieCardComponent.registerStatefulMethod(name, provider);
                    }
                };
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter
            public final IExternalLynxComponentAdapter createLynxComponent(Activity activity, String url, final IExternalLiveLynxCallbackAdapter iExternalLiveLynxCallbackAdapter, boolean z) {
                final IExternalLiveHybridComponent iExternalLiveHybridComponentCreateLynxComponent;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(url, "url");
                IExternalBrowserService iExternalBrowserService = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class);
                if (iExternalBrowserService != null && (iExternalLiveHybridComponentCreateLynxComponent = iExternalBrowserService.createLynxComponent(activity, url, new IExternalLiveLynxCallback() { // from class: X.1IsA
                    @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveLynxCallback
                    public final void onFirstScreen(View lynxView) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        IExternalLiveLynxCallbackAdapter iExternalLiveLynxCallbackAdapter2 = iExternalLiveLynxCallbackAdapter;
                        if (iExternalLiveLynxCallbackAdapter2 != null) {
                            iExternalLiveLynxCallbackAdapter2.onFirstScreen(lynxView);
                        }
                    }

                    @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveLynxCallback
                    public final void onLoadSuccess(View lynxView) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        IExternalLiveLynxCallbackAdapter iExternalLiveLynxCallbackAdapter2 = iExternalLiveLynxCallbackAdapter;
                        if (iExternalLiveLynxCallbackAdapter2 != null) {
                            iExternalLiveLynxCallbackAdapter2.onLoadSuccess(lynxView);
                        }
                    }

                    @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveLynxCallback
                    public final void onRuntimeReady(View lynxView) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        IExternalLiveLynxCallbackAdapter iExternalLiveLynxCallbackAdapter2 = iExternalLiveLynxCallbackAdapter;
                        if (iExternalLiveLynxCallbackAdapter2 != null) {
                            iExternalLiveLynxCallbackAdapter2.onRuntimeReady(lynxView);
                        }
                    }

                    @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveLynxCallback
                    public final void onTemplateLoaded(View view, boolean z2) {
                        IExternalLiveLynxCallbackAdapter iExternalLiveLynxCallbackAdapter2 = iExternalLiveLynxCallbackAdapter;
                        if (iExternalLiveLynxCallbackAdapter2 != null) {
                            iExternalLiveLynxCallbackAdapter2.onTemplateLoaded(view, z2);
                        }
                    }

                    @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveLynxCallback
                    public final boolean onFallback(int i, String errorMessage) {
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        IExternalLiveLynxCallbackAdapter iExternalLiveLynxCallbackAdapter2 = iExternalLiveLynxCallbackAdapter;
                        if (iExternalLiveLynxCallbackAdapter2 != null) {
                            return iExternalLiveLynxCallbackAdapter2.onFallback(i, errorMessage);
                        }
                        return false;
                    }

                    @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveLynxCallback
                    public final void onInnerFallback(int i, String errorMessage) {
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        IExternalLiveLynxCallbackAdapter iExternalLiveLynxCallbackAdapter2 = iExternalLiveLynxCallbackAdapter;
                        if (iExternalLiveLynxCallbackAdapter2 != null) {
                            iExternalLiveLynxCallbackAdapter2.onInnerFallback(i, errorMessage);
                        }
                    }

                    @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveLynxCallback
                    public final void onLoadFailed(View lynxView, String str) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        IExternalLiveLynxCallbackAdapter iExternalLiveLynxCallbackAdapter2 = iExternalLiveLynxCallbackAdapter;
                        if (iExternalLiveLynxCallbackAdapter2 != null) {
                            iExternalLiveLynxCallbackAdapter2.onLoadFailed(lynxView, str);
                        }
                    }

                    @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveLynxCallback
                    public final void onPageStart(View lynxView, String str) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        IExternalLiveLynxCallbackAdapter iExternalLiveLynxCallbackAdapter2 = iExternalLiveLynxCallbackAdapter;
                        if (iExternalLiveLynxCallbackAdapter2 != null) {
                            iExternalLiveLynxCallbackAdapter2.onPageStart(lynxView, str);
                        }
                    }

                    @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveLynxCallback
                    public final void onReceivedError(View lynxView, String str) {
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        IExternalLiveLynxCallbackAdapter iExternalLiveLynxCallbackAdapter2 = iExternalLiveLynxCallbackAdapter;
                        if (iExternalLiveLynxCallbackAdapter2 != null) {
                            iExternalLiveLynxCallbackAdapter2.onReceivedError(lynxView, str);
                        }
                    }

                    @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveLynxCallback
                    public final void onScrollStart(View lynxView, IExternalLiveLynxCallback.ExternalLiveLynxScrollInfo externalLiveLynxScrollInfo) {
                        IExternalLiveLynxCallbackAdapter iExternalLiveLynxCallbackAdapter2;
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        if (externalLiveLynxScrollInfo != null && (iExternalLiveLynxCallbackAdapter2 = iExternalLiveLynxCallbackAdapter) != null) {
                            iExternalLiveLynxCallbackAdapter2.onScrollStart(lynxView, new IExternalLiveLynxCallbackAdapter.LiveLynxScrollInfo(externalLiveLynxScrollInfo.getTagName(), externalLiveLynxScrollInfo.getScrollMonitorTag()));
                        }
                    }

                    @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveLynxCallback
                    public final void onScrollStop(View lynxView, IExternalLiveLynxCallback.ExternalLiveLynxScrollInfo externalLiveLynxScrollInfo) {
                        IExternalLiveLynxCallbackAdapter iExternalLiveLynxCallbackAdapter2;
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        if (externalLiveLynxScrollInfo != null && (iExternalLiveLynxCallbackAdapter2 = iExternalLiveLynxCallbackAdapter) != null) {
                            iExternalLiveLynxCallbackAdapter2.onScrollStop(lynxView, new IExternalLiveLynxCallbackAdapter.LiveLynxScrollInfo(externalLiveLynxScrollInfo.getTagName(), externalLiveLynxScrollInfo.getScrollMonitorTag()));
                        }
                    }

                    @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveLynxCallback
                    public final boolean enableInvoke(String str, JSONObject jSONObject, String str2) {
                        IExternalLiveLynxCallbackAdapter iExternalLiveLynxCallbackAdapter2 = iExternalLiveLynxCallbackAdapter;
                        if (iExternalLiveLynxCallbackAdapter2 != null) {
                            return iExternalLiveLynxCallbackAdapter2.enableInvoke(str, jSONObject, str2);
                        }
                        return true;
                    }

                    @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveLynxCallback
                    public final void onTemplateLoaded(View view, boolean z2, String resFrom) {
                        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                        IExternalLiveLynxCallbackAdapter iExternalLiveLynxCallbackAdapter2 = iExternalLiveLynxCallbackAdapter;
                        if (iExternalLiveLynxCallbackAdapter2 != null) {
                            iExternalLiveLynxCallbackAdapter2.onTemplateLoaded(view, z2, resFrom);
                        }
                    }
                }, z)) != null) {
                    return new IExternalLynxComponentAdapter() { // from class: X.1HF5
                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLynxComponentAdapter
                        public final void updateData(Map<String, ? extends Object> args, boolean z2, String str) {
                            Intrinsics.checkNotNullParameter(args, "args");
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLynxComponentAdapter
                        public final void registerCrashMonitor() {
                            IExternalLynxComponentAdapter.DefaultImpls.registerCrashMonitor(this);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLynxComponentAdapter
                        public final void unRegisterCrashMonitor() {
                            IExternalLynxComponentAdapter.DefaultImpls.unRegisterCrashMonitor(this);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLynxComponentAdapter
                        public final View getHybridView() {
                            return iExternalLiveHybridComponentCreateLynxComponent.getHybridView();
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLynxComponentAdapter
                        public final void release() {
                            iExternalLiveHybridComponentCreateLynxComponent.release();
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLynxComponentAdapter
                        public final void reload() {
                            iExternalLiveHybridComponentCreateLynxComponent.reload();
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLynxComponentAdapter
                        public final View getImplView() {
                            HybridCard hybridCard;
                            IHybridComponent mCurrentHybridComponent;
                            View hybridView = getHybridView();
                            if (!(hybridView instanceof HybridCard) || (hybridCard = (HybridCard) hybridView) == null || (mCurrentHybridComponent = hybridCard.getMCurrentHybridComponent()) == null) {
                                return null;
                            }
                            return mCurrentHybridComponent.getHybridView();
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLynxComponentAdapter
                        public final void injectCrashMonitor(LifecycleOwner lifecycleOwner) {
                            IExternalLynxComponentAdapter.DefaultImpls.injectCrashMonitor(this, lifecycleOwner);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLynxComponentAdapter
                        public final void loadUrl(String url2) {
                            Intrinsics.checkNotNullParameter(url2, "url");
                            iExternalLiveHybridComponentCreateLynxComponent.loadUrl(url2);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLynxComponentAdapter
                        public final void updateBusinessGlobalProps(Map<String, ? extends Object> data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            iExternalLiveHybridComponentCreateLynxComponent.updateBusinessGlobalProps(data);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLynxComponentAdapter
                        public final void updateData(Map<String, ? extends Object> args) {
                            Intrinsics.checkNotNullParameter(args, "args");
                            iExternalLiveHybridComponentCreateLynxComponent.updateData(args);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLynxComponentAdapter
                        public final void registerStatefulMethod(String name, BaseStatefulMethod.Provider method) {
                            Intrinsics.checkNotNullParameter(name, "name");
                            Intrinsics.checkNotNullParameter(method, "method");
                            iExternalLiveHybridComponentCreateLynxComponent.registerMethod(name, method);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLynxComponentAdapter
                        public final <P, R> void registerStatelessMethod(String name, BaseStatelessMethod<P, R> method) {
                            Intrinsics.checkNotNullParameter(name, "name");
                            Intrinsics.checkNotNullParameter(method, "method");
                            iExternalLiveHybridComponentCreateLynxComponent.registerMethod(name, method);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLynxComponentAdapter
                        public final void renderTemplate(String url2, Map<String, ? extends Object> map) {
                            Intrinsics.checkNotNullParameter(url2, "url");
                            iExternalLiveHybridComponentCreateLynxComponent.renderTemplate(url2, map);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLynxComponentAdapter
                        public final <T> void sendJsEvent(String event, T params) {
                            Intrinsics.checkNotNullParameter(event, "event");
                            Intrinsics.checkNotNullParameter(params, "params");
                            iExternalLiveHybridComponentCreateLynxComponent.sendJsEvent(event, params);
                        }
                    };
                }
                return null;
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter
            public final IExternalLiveHybridComponentAdapter createWebViewRecord(Activity activity, String url, final IExternalLiveWebCallbackAdapter iExternalLiveWebCallbackAdapter, boolean z) {
                final IExternalLiveHybridComponent iExternalLiveHybridComponentCreateWebViewRecord;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(url, "url");
                IExternalBrowserService iExternalBrowserService = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class);
                if (iExternalBrowserService != null && (iExternalLiveHybridComponentCreateWebViewRecord = iExternalBrowserService.createWebViewRecord(activity, url, new IExternalLiveWebCallback() { // from class: X.0q44
                    @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveWebCallback
                    public final void onPageFinished(WebView webView, String str) {
                        Intrinsics.checkNotNullParameter(webView, "webView");
                        IExternalLiveWebCallbackAdapter iExternalLiveWebCallbackAdapter2 = iExternalLiveWebCallbackAdapter;
                        if (iExternalLiveWebCallbackAdapter2 != null) {
                            iExternalLiveWebCallbackAdapter2.onPageFinished(webView, str);
                        }
                    }

                    @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveWebCallback
                    public final void onPageStarted(WebView webView, String str) {
                        Intrinsics.checkNotNullParameter(webView, "webView");
                        IExternalLiveWebCallbackAdapter iExternalLiveWebCallbackAdapter2 = iExternalLiveWebCallbackAdapter;
                        if (iExternalLiveWebCallbackAdapter2 != null) {
                            iExternalLiveWebCallbackAdapter2.onPageStarted(webView, str);
                        }
                    }

                    @Override // com.bytedance.android.livesdkapi.jsb.IExternalLiveWebCallback
                    public final void onReceivedError(WebView webView, String str, String str2) {
                        Intrinsics.checkNotNullParameter(webView, "webView");
                        IExternalLiveWebCallbackAdapter iExternalLiveWebCallbackAdapter2 = iExternalLiveWebCallbackAdapter;
                        if (iExternalLiveWebCallbackAdapter2 != null) {
                            iExternalLiveWebCallbackAdapter2.onReceivedError(webView, str, str2);
                        }
                    }
                }, z)) != null) {
                    return new IExternalLiveHybridComponentAdapter() { // from class: X.1HF4
                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveHybridComponentAdapter
                        public final void registerCrashMonitor() {
                            IExternalLiveHybridComponentAdapter.DefaultImpls.registerCrashMonitor(this);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveHybridComponentAdapter
                        public final void unRegisterCrashMonitor() {
                            IExternalLiveHybridComponentAdapter.DefaultImpls.unRegisterCrashMonitor(this);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveHybridComponentAdapter
                        public final View getHybridView() {
                            return iExternalLiveHybridComponentCreateWebViewRecord.getHybridView();
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveHybridComponentAdapter
                        public final String getUrl() {
                            return iExternalLiveHybridComponentCreateWebViewRecord.getUrl();
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveHybridComponentAdapter
                        public final void release() {
                            iExternalLiveHybridComponentCreateWebViewRecord.release();
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveHybridComponentAdapter
                        public final void reload() {
                            iExternalLiveHybridComponentCreateWebViewRecord.reload();
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveHybridComponentAdapter
                        public final View getImplView() {
                            HybridCard hybridCard;
                            IHybridComponent mCurrentHybridComponent;
                            View hybridView = getHybridView();
                            if (!(hybridView instanceof HybridCard) || (hybridCard = (HybridCard) hybridView) == null || (mCurrentHybridComponent = hybridCard.getMCurrentHybridComponent()) == null) {
                                return null;
                            }
                            return mCurrentHybridComponent.getHybridView();
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveHybridComponentAdapter
                        public final void injectCrashMonitor(LifecycleOwner lifecycleOwner) {
                            IExternalLiveHybridComponentAdapter.DefaultImpls.injectCrashMonitor(this, lifecycleOwner);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveHybridComponentAdapter
                        public final void updateBusinessGlobalProps(Map<String, ? extends Object> data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            iExternalLiveHybridComponentCreateWebViewRecord.updateBusinessGlobalProps(data);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveHybridComponentAdapter
                        public final void updateData(Map<String, ? extends Object> data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            iExternalLiveHybridComponentCreateWebViewRecord.updateData(data);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveHybridComponentAdapter
                        public final void loadUrl(String url2, Map<String, ? extends Object> map) {
                            Intrinsics.checkNotNullParameter(url2, "url");
                            iExternalLiveHybridComponentCreateWebViewRecord.loadUrl(url2, map);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveHybridComponentAdapter
                        public final <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
                            Intrinsics.checkNotNullParameter(name, "name");
                            Intrinsics.checkNotNullParameter(method, "method");
                            iExternalLiveHybridComponentCreateWebViewRecord.registerMethod(name, method);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveHybridComponentAdapter
                        public final void renderTemplate(String url2, Map<String, ? extends Object> map) {
                            Intrinsics.checkNotNullParameter(url2, "url");
                            iExternalLiveHybridComponentCreateWebViewRecord.renderTemplate(url2, map);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveHybridComponentAdapter
                        public final <T> void sendJsEvent(String event, T params) {
                            Intrinsics.checkNotNullParameter(event, "event");
                            Intrinsics.checkNotNullParameter(params, "params");
                            iExternalLiveHybridComponentCreateWebViewRecord.sendJsEvent(event, params);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveHybridComponentAdapter
                        public final void registerMethod(String name, BaseStatefulMethod.Provider provider) {
                            Intrinsics.checkNotNullParameter(name, "name");
                            Intrinsics.checkNotNullParameter(provider, "provider");
                            iExternalLiveHybridComponentCreateWebViewRecord.registerMethod(name, provider);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveHybridComponentAdapter
                        public final void updateData(Map<String, ? extends Object> data, boolean z2, String str) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            iExternalLiveHybridComponentCreateWebViewRecord.updateData(data, z2, str);
                        }
                    };
                }
                return null;
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter
            public final void prerenderAnnieWithSchema(Context context, String schema, String bizKey, Integer num, String str, final IExternalAnnieOnPrerenderCallback iExternalAnnieOnPrerenderCallback) {
                int expiredTime;
                PrerenderConfig mPrerenderConfig;
                PrerenderParamModel.Strategy strategy;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(bizKey, "bizKey");
                if (num != null) {
                    expiredTime = num.intValue();
                } else {
                    AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(bizKey);
                    if (annieBizConfig != null && (mPrerenderConfig = annieBizConfig.getMPrerenderConfig()) != null) {
                        expiredTime = mPrerenderConfig.getExpiredTime();
                    } else {
                        expiredTime = 10;
                    }
                }
                if (StringsKt__StringsJVMKt.equals(str, "immediately", true)) {
                    strategy = PrerenderParamModel.Strategy.Immediately;
                } else if (StringsKt__StringsJVMKt.equals(str, "onidle", true)) {
                    strategy = PrerenderParamModel.Strategy.Onidle;
                } else {
                    strategy = PrerenderParamModel.Strategy.Onidle;
                }
                ((ILiveBrowserService) ServiceManager.LJIIJ(ILiveBrowserService.class)).initAnnie();
                Annie.prerenderWithSchema(context, schema, bizKey, expiredTime, strategy, new OnPrerenderCallBack() { // from class: X.0q45
                    @Override // com.bytedance.android.annie.service.prerender.OnPrerenderCallBack
                    public final void onSuccess(String schema2) {
                        Intrinsics.checkNotNullParameter(schema2, "schema");
                        IExternalAnnieOnPrerenderCallback iExternalAnnieOnPrerenderCallback2 = iExternalAnnieOnPrerenderCallback;
                        if (iExternalAnnieOnPrerenderCallback2 != null) {
                            iExternalAnnieOnPrerenderCallback2.onSuccess(schema2);
                        }
                    }

                    @Override // com.bytedance.android.annie.service.prerender.OnPrerenderCallBack
                    public final void onFailed(String schema2, String reason) {
                        Intrinsics.checkNotNullParameter(schema2, "schema");
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        IExternalAnnieOnPrerenderCallback iExternalAnnieOnPrerenderCallback2 = iExternalAnnieOnPrerenderCallback;
                        if (iExternalAnnieOnPrerenderCallback2 != null) {
                            iExternalAnnieOnPrerenderCallback2.onFailed(schema2, reason);
                        }
                    }
                });
            }
        };
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final IVideoFloatWindowAdapter getLiveWindowService() {
        return VideoFloatWindowAdapter.LIZ;
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final IUxTracerAdapter getUxTracerService() {
        return UxTracerAdapter.LIZ;
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void injectMessage() {
        MessageUtil.injectMessage();
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final ILIvePerformanceAdapter getLivePerformanceManager() {
        return new ILIvePerformanceAdapter() { // from class: X.0AuN
            @Override // com.bytedance.android.ec.adapter.api.ILIvePerformanceAdapter
            public final void onModuleStop(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                if (iPerformanceManager != null) {
                    iPerformanceManager.onModuleStop(name);
                }
            }

            @Override // com.bytedance.android.ec.adapter.api.ILIvePerformanceAdapter
            public final void onModuleStart(String name, Map<String, String> extra) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(extra, "extra");
                IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                if (iPerformanceManager != null) {
                    iPerformanceManager.onModuleStart(name, extra);
                }
            }
        };
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final IECPlayerViewService getPlayerViewService() {
        return new IECPlayerViewService() { // from class: X.0ZR1
            @Override // com.bytedance.android.ec.adapter.api.player.IECPlayerViewService
            public final IECPlayerView getPlayView(Context context, AttributeSet attributeSet, int i, String roomId, String str, boolean z, boolean z2, IECPlayerViewService.RenderViewType renderViewType, Long l) {
                IRenderView.RenderViewType renderViewType2;
                String playerScene = str;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                Intrinsics.checkNotNullParameter(playerScene, "playerScene");
                if (playerScene.length() == 0) {
                    ECLocalError.INSTANCE.e("EC_LIVE_PLAYER_VIEW_WARNING", "当前场景直播播放器未设置染色信息（use_scene），请设置染色信息并联系@chenpan.julian.0224进行登记", null, null);
                }
                if (!StringsKt__StringsJVMKt.startsWith$default(playerScene, "ec_", false, 2, null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ec_");
                    sb.append(playerScene);
                    playerScene = StringBuilderCache.release(sb);
                }
                C0ZP5 c0zp5 = C0ZP4.LIZ;
                C903750ZQs c903750ZQs = new C903750ZQs(C0ZP6.LIZ(playerScene), roomId, null, z, z2, false, null, false, 2004);
                if (l != null) {
                    c903750ZQs.LJIIJ = l.longValue();
                }
                if (renderViewType != null) {
                    int i2 = C0ZR0.LIZ[renderViewType.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                renderViewType2 = IRenderView.RenderViewType.KEEP_TEXTURE_RENDER_VIEW;
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            renderViewType2 = IRenderView.RenderViewType.SURFACE_VIEW;
                        }
                    } else {
                        renderViewType2 = IRenderView.RenderViewType.TEXTURE_VIEW;
                    }
                    Intrinsics.checkNotNullParameter(renderViewType2, "<set-?>");
                    c903750ZQs.LJII = renderViewType2;
                }
                final LivePlayerView livePlayerView = new LivePlayerView(context, attributeSet, i, c903750ZQs);
                return new IECPlayerView(livePlayerView) { // from class: X.0ZR2
                    public final LivePlayerView LIZ;
                    public C0ZVV LIZIZ;

                    @Override // com.bytedance.android.ec.adapter.api.player.IECPlayerView
                    public final FrameLayout getView() {
                        return this.LIZ;
                    }

                    /* JADX WARN: Type inference failed for: r1v0, types: [X.0ZVV] */
                    @Override // com.bytedance.android.ec.adapter.api.player.IECPlayerView
                    public final IECLivePlayerClient getPlayerClient() {
                        if (this.LIZIZ == null) {
                            final LivePlayerView livePlayerView2 = this.LIZ;
                            this.LIZIZ = new IECLivePlayerClient(livePlayerView2) { // from class: X.0ZVV
                                public final LivePlayerView LIZ;
                                public final ILivePlayerClient LIZIZ;

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void blur() {
                                    this.LIZIZ.blur();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final float curPlayerVolume() {
                                    return this.LIZIZ.curPlayerVolume();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final long getAudioLostFocusTime() {
                                    return this.LIZIZ.getAudioLostFocusTime();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final Bitmap getBitmap() {
                                    return this.LIZIZ.getBitmap();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final boolean getBufferFull() {
                                    return this.LIZIZ.getBufferFull();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final String getCurrentResolution() {
                                    return this.LIZIZ.getCurrentResolution();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final boolean getEnableBackgroundStop() {
                                    return this.LIZIZ.getEnableBackgroundStop();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final LifecycleOwner getLifecycleOwner() {
                                    return this.LIZIZ.getLifecycleOwner();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final String getPullStreamData() {
                                    return this.LIZIZ.getPullStreamData();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final boolean getShouldDestroy() {
                                    return this.LIZIZ.getShouldDestroy();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final JSONObject getStatsLog() {
                                    return this.LIZIZ.getStatsLog();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final boolean getStopBarrier() {
                                    return this.LIZIZ.getStopBarrier();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final String getStreamFormat() {
                                    return this.LIZIZ.getStreamFormat();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final Pair<Integer, Integer> getVideoSize() {
                                    return this.LIZIZ.getVideoSize();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final int getVoiceDB() {
                                    return this.LIZIZ.getVoiceDB();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final String identifier() {
                                    return this.LIZIZ.identifier();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final boolean isMute() {
                                    return this.LIZIZ.isMute();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final boolean isPlaying() {
                                    return this.LIZIZ.isPlaying();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final boolean isVideoHorizontal() {
                                    return this.LIZIZ.isVideoHorizontal();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void mute() {
                                    this.LIZIZ.mute("ECLivePlayerClient.mute");
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void pause() {
                                    this.LIZIZ.pause();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void resume() {
                                    this.LIZIZ.resume();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void resumePlay() {
                                    this.LIZ.resumePlay(null);
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void stop() {
                                    this.LIZ.stop();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void unblur() {
                                    this.LIZIZ.unblur();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void unmute() {
                                    this.LIZIZ.unmute("ECLivePlayerClient.unmute");
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void bindRenderView() {
                                    IRenderView renderView = this.LIZIZ.getRenderView();
                                    if (renderView != null) {
                                        this.LIZIZ.bindRenderView(renderView);
                                    }
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final IECRoomEventHub getEventHub() {
                                    IRoomEventHub eventHub = this.LIZIZ.getEventHub();
                                    Intrinsics.checkNotNullParameter(eventHub, "<this>");
                                    return C0ZVX.LIZIZ.LIZ(eventHub);
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void release() {
                                    this.LIZ.release();
                                    Boolean bool = Boolean.TRUE;
                                    C904880ZVb c904880ZVb = C904880ZVb.LIZ;
                                    ALambdaS182S1100000_6 aLambdaS182S1100000_6 = new ALambdaS182S1100000_6("ec_live_player_clear_room_event_hub_convertor_cache_on_release", (String) bool, 2);
                                    c904880ZVb.getClass();
                                    if (((Boolean) C904880ZVb.LIZ("ec_live_player_clear_room_event_hub_convertor_cache_on_release", bool, aLambdaS182S1100000_6)).booleanValue()) {
                                        C0ZVX.LIZIZ.clear();
                                    }
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void disableVideoRender(boolean z3) {
                                    this.LIZIZ.disableVideoRender(z3);
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void seekBy(int i3) {
                                    this.LIZIZ.seekBy(i3);
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void setEnableBackgroundStop(boolean z3) {
                                    this.LIZIZ.setEnableBackgroundStop(z3);
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void setImageLayout(int i3) {
                                    this.LIZIZ.setImageLayout(i3);
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void setPlayerVolume(float f) {
                                    this.LIZIZ.setPlayerVolume(f);
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void setShouldDestroy(boolean z3) {
                                    this.LIZIZ.setShouldDestroy(z3);
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void setStopBarrier(boolean z3) {
                                    this.LIZIZ.setStopBarrier(z3);
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void getBitmap(Function1<? super Bitmap, Unit> callback) {
                                    Intrinsics.checkNotNullParameter(callback, "callback");
                                    this.LIZIZ.getBitmap(callback);
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final boolean preCreateSurface(Context activity) {
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                    return this.LIZIZ.preCreateSurface(activity);
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void saveFrame(Function1<? super Bitmap, Unit> callback) {
                                    Intrinsics.checkNotNullParameter(callback, "callback");
                                    this.LIZIZ.saveFrame(callback);
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void saveFrameV2(Function2<? super Map<String, ? extends Object>, ? super Bitmap, Unit> callback) {
                                    Intrinsics.checkNotNullParameter(callback, "callback");
                                    this.LIZIZ.saveFrameV2(callback);
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void setVideoSize(Pair<Integer, Integer> value) {
                                    Intrinsics.checkNotNullParameter(value, "value");
                                    this.LIZIZ.setVideoSize(value);
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void switchResolution(String resolutionKey) {
                                    Intrinsics.checkNotNullParameter(resolutionKey, "resolutionKey");
                                    this.LIZIZ.switchResolution(resolutionKey);
                                }

                                {
                                    Intrinsics.checkNotNullParameter(livePlayerView2, "livePlayerView");
                                    this.LIZ = livePlayerView2;
                                    this.LIZIZ = livePlayerView2.getClient();
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void clipRenderViewVertical(int i3, int i4) {
                                    this.LIZIZ.clipRenderViewVertical(i3, i4);
                                }

                                @Override // com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient
                                public final void stream(ECLiveRequest request, Function1<? super LifecycleOwner, Unit> function1) {
                                    LiveStreamType liveStreamType;
                                    boolean z3;
                                    Intrinsics.checkNotNullParameter(request, "request");
                                    String strLIZ = this.LIZ.getConfig().LIZ.LIZ();
                                    List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ec_mall_homepage_live_card_preview_native", "ec_mall_homepage_live_card_preview", "ec_feed_window", "ec_feed_shop"});
                                    C904880ZVb c904880ZVb = C904880ZVb.LIZ;
                                    ALambdaS182S1100000_6 aLambdaS182S1100000_6 = new ALambdaS182S1100000_6("ec_live_player_resolution_check_white_list", (String) listListOf, 2);
                                    c904880ZVb.getClass();
                                    if (!((List) C904880ZVb.LIZ("ec_live_player_resolution_check_white_list", listListOf, aLambdaS182S1100000_6)).contains(strLIZ)) {
                                        if (request.getResolution().length() == 0) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                            ALambdaS182S1100000_6 aLambdaS182S1100000_62 = new ALambdaS182S1100000_6("iesec_live_player_default_resolution", (String) linkedHashMap, 2);
                                            c904880ZVb.getClass();
                                            String str2 = (String) ((Map) C904880ZVb.LIZ("iesec_live_player_default_resolution", linkedHashMap, aLambdaS182S1100000_62)).get(strLIZ);
                                            if (str2 != null && str2.length() > 0) {
                                                request.setResolution(str2);
                                            } else {
                                                ECLocalError eCLocalError = ECLocalError.INSTANCE;
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("当前场景(");
                                                sb2.append(strLIZ);
                                                sb2.append(")直播播放器未设置清晰度档位（默认设为hd），请联系@chenpan.julian.0224");
                                                String strRelease = StringBuilderCache.release(sb2);
                                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                                linkedHashMap2.put("use_scene", strLIZ);
                                                eCLocalError.w("EC_LIVE_PLAYER_VIEW_WARNING", strRelease, linkedHashMap2, null);
                                                request.setResolution("hd");
                                            }
                                        } else if (Intrinsics.areEqual(request.getResolution(), "origin")) {
                                            ECLocalError eCLocalError2 = ECLocalError.INSTANCE;
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("当前场景(");
                                            sb3.append(strLIZ);
                                            sb3.append(")直播播放器清晰度档位过高，基于成本优化考虑，请联系@chenpan.julian.0224调整");
                                            String strRelease2 = StringBuilderCache.release(sb3);
                                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                            linkedHashMap3.put("use_scene", strLIZ);
                                            eCLocalError2.w("EC_LIVE_PLAYER_VIEW_WARNING", strRelease2, linkedHashMap3, null);
                                        }
                                    }
                                    ILivePlayerClient iLivePlayerClient = this.LIZIZ;
                                    LiveRequest.Builder builder = new LiveRequest.Builder();
                                    builder.mute(request.getMute());
                                    builder.LJIIIIZZ = request.getInBackground();
                                    builder.LJII = request.getOpenSei();
                                    builder.LJI = request.getPreview();
                                    builder.LIZIZ(request.getResolution());
                                    ECLiveMode streamType = request.getStreamType();
                                    Intrinsics.checkNotNullParameter(streamType, "<this>");
                                    if (C0ZVW.LIZ[streamType.ordinal()] == 1) {
                                        liveStreamType = LiveStreamType.AUDIO;
                                    } else {
                                        liveStreamType = LiveStreamType.VIDEO;
                                    }
                                    builder.LIZJ(liveStreamType);
                                    builder.streamData(request.getStreamData());
                                    String enterType = request.getEnterType();
                                    builder.getClass();
                                    Intrinsics.checkNotNullParameter(enterType, "enterType");
                                    builder.LJFF = enterType;
                                    builder.LIZ(request.getEnterLiveSource());
                                    builder.LJIIJJI = request.getBlurStrength();
                                    builder.LJIIJ = request.getBlur();
                                    iLivePlayerClient.stream(builder.build(), function1);
                                }
                            };
                        }
                        C0ZVV c0zvv = this.LIZIZ;
                        if (c0zvv == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("liveClient");
                            return null;
                        }
                        return c0zvv;
                    }

                    @Override // com.bytedance.android.ec.adapter.api.player.IECPlayerView
                    public final void setScaleType(int i3) {
                        this.LIZ.setScaleType(i3);
                    }

                    {
                        Intrinsics.checkNotNullParameter(livePlayerView, "liveView");
                        this.LIZ = livePlayerView;
                    }
                };
            }
        };
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void cancelMuteLiveRoom() {
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.unMuteLivePlayer();
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final IMessageManagerService getMessageManagerService() {
        Lazy<MessageManagerService> lazy = MessageManagerService.LIZ;
        return MessageManagerService.LIZ.getValue();
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final IStrategyService getStrategyService() {
        Lazy<ECStrategyService> lazy = ECStrategyService.LIZ;
        return ECStrategyService.LIZ.getValue();
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final Boolean hasLivePlayingMute() {
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            return liveService.hasLivePlayingMute();
        }
        return null;
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final boolean isLiveServiceReady() {
        if (TTLiveService.getLiveService() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void muteLiveRoom() {
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.muteLivePlayer();
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void notifyShowBubble() {
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.asyncCommerceFlashBubble();
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void unregisterPerformanceStrategyTask() {
        IPerformanceStrategyManager iPerformanceStrategyManager = (IPerformanceStrategyManager) ServiceManager.getService(IPerformanceStrategyManager.class);
        if (iPerformanceStrategyManager != null) {
            iPerformanceStrategyManager.unregisterPerformanceStrategyTask(110);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final String getIfClearModeValueWithClick() {
        ILiveRoomService iLiveRoomServiceRoomService;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (iLiveRoomServiceRoomService = liveService.roomService()) != null) {
            return iLiveRoomServiceRoomService.getIfClearModeValueWithClick();
        }
        return null;
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final String getIfClearModeValueWithIntroCardShow() {
        ILiveRoomService iLiveRoomServiceRoomService;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (iLiveRoomServiceRoomService = liveService.roomService()) != null) {
            return iLiveRoomServiceRoomService.getIfClearModeValueWithIntroCardShow();
        }
        return null;
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final String getWebcastAppId() {
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null) {
            return Integer.valueOf(iMiddleWareHostContext.appId()).toString();
        }
        return null;
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final boolean isLiving() {
        ILiveRoomService iLiveRoomServiceRoomService;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (iLiveRoomServiceRoomService = liveService.roomService()) != null && iLiveRoomServiceRoomService.getCurrentRoom() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void injectMessageOnSaas(Object obj) {
        IAdapterService.DefaultImpls.injectMessageOnSaas(this, obj);
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void forceResumePlayer(String str) {
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.forceResumeLivePlayController(str);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void notifyPushStream(int i) {
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.asyncCommerceGoodsPageStatus(i);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void setAutoUnmute(boolean z) {
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.setAutoUnmute(z);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void excActionBySetting(String roomId) {
        ICurrentInteractionUiAction currentInteractionUiAction;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(ILiveService.class);
        if (iMiddlewareLiveService != null && (currentInteractionUiAction = iMiddlewareLiveService.getCurrentInteractionUiAction()) != null) {
            currentInteractionUiAction.excActionBySetting(roomId);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void notifyMiniApp(int i) {
        ILiveMiniAppService iLiveMiniAppService;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (iLiveMiniAppService = (ILiveMiniAppService) liveService.liveMiniAppService(ILiveMiniAppService.class)) != null) {
            iLiveMiniAppService.updateCommerceCount(i);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void sendMessage(final AbsECLiveMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.sendMessage(new AbsLiveMessage(message) { // from class: X.1GbP
                public final int LIZ;
                public final String LIZIZ;
                public final JSONObject LIZJ;
                public final Function1<JSONObject, Unit> LIZLLL;

                @Override // com.bytedance.android.livesdkapi.model.AbsLiveMessage
                public final String getActionType() {
                    return this.LIZIZ;
                }

                @Override // com.bytedance.android.livesdkapi.model.AbsLiveMessage
                public final int getBusinessType() {
                    return this.LIZ;
                }

                @Override // com.bytedance.android.livesdkapi.model.AbsLiveMessage
                public final Function1<JSONObject, Unit> getCallback() {
                    return this.LIZLLL;
                }

                @Override // com.bytedance.android.livesdkapi.model.AbsLiveMessage
                public final JSONObject getExtra() {
                    return this.LIZJ;
                }

                {
                    this.LIZ = message.getBusinessType();
                    this.LIZIZ = message.getActionType();
                    this.LIZJ = message.getExtra();
                    this.LIZLLL = message.getCallback();
                }
            });
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void showInteractionAndEnterRoom(String roomId) {
        ICurrentInteractionUiAction currentInteractionUiAction;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(ILiveService.class);
        if (iMiddlewareLiveService != null && (currentInteractionUiAction = iMiddlewareLiveService.getCurrentInteractionUiAction()) != null) {
            currentInteractionUiAction.showInteractionAndEnterRoom(roomId);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void showInteractionMask(String roomId) {
        ICurrentInteractionUiAction currentInteractionUiAction;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(ILiveService.class);
        if (iMiddlewareLiveService != null && (currentInteractionUiAction = iMiddlewareLiveService.getCurrentInteractionUiAction()) != null) {
            currentInteractionUiAction.showInteractionMask(roomId);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void injectRoomControllerProvider(IECLiveRoomControllerProvider controllerProvider) {
        boolean z;
        Intrinsics.checkNotNullParameter(controllerProvider, "controllerProvider");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("injectRoomControllerProvider liveService not null: ");
        if (TTLiveService.getLiveService() != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(' ');
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "LiveAdapterService", false);
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.injectRoomControllerProvider(new AbstractC2271091Do8<IECLiveRoomControllerProvider, ILiveRoomControllerProvider>() { // from class: X.1DoB
                @Override // X.AbstractC2271081Do7
                public final Object LIZJ(Object obj) {
                    IECLiveRoomControllerProvider source = (IECLiveRoomControllerProvider) obj;
                    Intrinsics.checkNotNullParameter(source, "source");
                    return new LiveRoomControllerProviderImpl(source);
                }
            }.LIZ(controllerProvider));
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final <T> void injectRoomControllerProviderV2(T t2) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("injectRoomControllerProvider liveService not null: ");
        if (TTLiveService.getLiveService() != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(' ');
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "LiveAdapterService", false);
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider");
            liveService.injectRoomControllerProvider((ILiveRoomControllerProvider) t2);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void registerPerformanceStrategyTask(final ECBasePerformanceStrategyTask performanceStrategyTask) {
        Intrinsics.checkNotNullParameter(performanceStrategyTask, "performanceStrategyTask");
        final AFLambdaS390S0000000_32 aFLambdaS390S0000000_32 = AFLambdaS390S0000000_32.get$arr$(0);
        IPerformanceStrategyManager iPerformanceStrategyManager = (IPerformanceStrategyManager) ServiceManager.getService(IPerformanceStrategyManager.class);
        if (iPerformanceStrategyManager != null) {
            iPerformanceStrategyManager.registerPerformanceStrategyTask(110, new BasePerformanceStrategyTask() { // from class: X.0OWe
                @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
                public final void onTriggerOrigin(Map<String, String> basePerformanceInfo, IPerformanceStrategyMonitor monitor) {
                    Intrinsics.checkNotNullParameter(basePerformanceInfo, "basePerformanceInfo");
                    Intrinsics.checkNotNullParameter(monitor, "monitor");
                    ECLogService.INSTANCE.tag("IPerformanceStrategyManager").i("onTriggerOrigin");
                    performanceStrategyTask.onTriggerOrigin(basePerformanceInfo, aFLambdaS390S0000000_32.invoke(monitor));
                }

                @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
                public final boolean onTriggerDegrade(int i, Map<String, String> basePerformanceInfo, IPerformanceStrategyMonitor monitor) {
                    Intrinsics.checkNotNullParameter(basePerformanceInfo, "basePerformanceInfo");
                    Intrinsics.checkNotNullParameter(monitor, "monitor");
                    ECLogService.INSTANCE.tag("IPerformanceStrategyManager").i("onTriggerDegrade");
                    return performanceStrategyTask.onTriggerDegrade(i, basePerformanceInfo, aFLambdaS390S0000000_32.invoke(monitor));
                }

                @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
                public final boolean onTriggerEnhance(int i, Map<String, String> basePerformanceInfo, IPerformanceStrategyMonitor monitor) {
                    Intrinsics.checkNotNullParameter(basePerformanceInfo, "basePerformanceInfo");
                    Intrinsics.checkNotNullParameter(monitor, "monitor");
                    ECLogService.INSTANCE.tag("IPerformanceStrategyManager").i("onTriggerEnhance");
                    return performanceStrategyTask.onTriggerEnhance(i, basePerformanceInfo, aFLambdaS390S0000000_32.invoke(monitor));
                }
            });
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void preOperateNoFilterStatus(boolean z, Bundle noFilterStatus) {
        Intrinsics.checkNotNullParameter(noFilterStatus, "noFilterStatus");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.preOperateNoFilterStatus(z, noFilterStatus);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void ecAnnieLifeCallback(String uuid, final InterfaceC2339661GbR lifecycle) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
        if (iHostAction != null) {
            iHostAction.registerEcAnnieLifeCallback(uuid, new CommonLifecycle() { // from class: X.1GbQ
                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final void onLoadStart(View view, boolean z) {
                    lifecycle.LIZ(view);
                }

                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final void onAttachView(View view, IHybridComponent.HybridType hybridType, String str) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(hybridType, "hybridType");
                    lifecycle.LIZIZ(view);
                }
            });
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final <T> T getLiveSettingsValue(String key, T defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        C904880ZVb c904880ZVb = C904880ZVb.LIZ;
        ALambdaS182S1100000_6 aLambdaS182S1100000_6 = new ALambdaS182S1100000_6(key, (String) defaultValue, 1);
        c904880ZVb.getClass();
        return (T) C904880ZVb.LIZ(key, defaultValue, aLambdaS182S1100000_6);
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void requestForShoppingAccess(Context context, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null) {
            iHostBusiness.requestForShoppingAccess(context, enterFrom);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void sendLiveLogger(String key, HashMap<String, String> map) {
        ILiveRoomService iLiveRoomServiceRoomService;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(map, "map");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (iLiveRoomServiceRoomService = liveService.roomService()) != null) {
            iLiveRoomServiceRoomService.sendLiveLogger(key, map);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void notifyCommodityNoFilterStatus(boolean z, boolean z2, final IECCommodityNoFilterUploadCallBack iECCommodityNoFilterUploadCallBack) {
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.notifyCommodityNoFilterStatus(z, z2, new ICommodityNoFilterUploadCallBack() { // from class: X.1E8E
                @Override // com.bytedance.android.livesdkapi.service.ICommodityNoFilterUploadCallBack
                public final void onFail() {
                    IECCommodityNoFilterUploadCallBack iECCommodityNoFilterUploadCallBack2 = iECCommodityNoFilterUploadCallBack;
                    if (iECCommodityNoFilterUploadCallBack2 != null) {
                        iECCommodityNoFilterUploadCallBack2.onFail();
                    }
                }

                @Override // com.bytedance.android.livesdkapi.service.ICommodityNoFilterUploadCallBack
                public final void onSuccess() {
                    IECCommodityNoFilterUploadCallBack iECCommodityNoFilterUploadCallBack2 = iECCommodityNoFilterUploadCallBack;
                    if (iECCommodityNoFilterUploadCallBack2 != null) {
                        iECCommodityNoFilterUploadCallBack2.onSuccess();
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void onOffsetChanged(float f, int i, long j) {
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.onOffsetChanged(f, i, j);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final Fragment showFloatLiveWindow(FrameLayout rootView, FragmentManager fm, FloatExtra floatExtra, IFloatLiveWindow iFloatLiveWindow) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(floatExtra, "floatExtra");
        if (iFloatLiveWindow == null) {
            iFloatLiveWindow = new IFloatLiveWindow() { // from class: X.0aJq
                @Override // com.bytedance.android.ec.adapter.api.IFloatLiveWindow
                public final void finish() {
                    IFloatLiveWindow.DefaultImpls.finish(this);
                }

                @Override // com.bytedance.android.ec.adapter.api.IFloatLiveWindow
                public final boolean isAutoFloatEnable() {
                    return IFloatLiveWindow.DefaultImpls.isAutoFloatEnable(this);
                }
            };
        }
        C934580aJp c934580aJp = new C934580aJp(iFloatLiveWindow, floatExtra);
        FragmentTransaction fragmentTransactionBeginTransaction = fm.beginTransaction();
        fragmentTransactionBeginTransaction.add(rootView.getId(), c934580aJp);
        fragmentTransactionBeginTransaction.commit();
        VideoFloatWindowAdapter.LIZ.showFloatWindow(c934580aJp, rootView, floatExtra);
        return c934580aJp;
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final boolean handleSchemaWithLive(Context context, Uri uri, boolean z, Bundle bundle) {
        IHostAction iHostActionAction;
        Uri second;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Pair<Map<String, String>, Uri> pairLJIILIIL = AddressSDK.LIZ.LJIILIIL(uri);
        if (pairLJIILIIL != null && (second = pairLJIILIIL.getSecond()) != null) {
            uri = second;
        }
        if (z) {
            C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
            if (c1486130ofQ != null && (iHostActionAction = c1486130ofQ.action()) != null) {
                String string = uri.toString();
                if (bundle == null) {
                    bundle = new Bundle();
                }
                return iHostActionAction.handleSchema(context, string, bundle);
            }
            return false;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            return liveService.handleSchema(context, uri);
        }
        return false;
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void notifyPanelEventByLiveCard(boolean z, int i, long j, long j2, boolean z2) {
        String str;
        LivePanelEvent livePanelEvent = new LivePanelEvent();
        livePanelEvent.LIZ(LivePanelType.SHOPPING_CARD);
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        livePanelEvent.LIZIZ = str;
        livePanelEvent.LIZJ = i;
        livePanelEvent.LJFF = j;
        livePanelEvent.LJI = j2;
        livePanelEvent.LJII = z2;
        IStreamAutoAdapterService iStreamAutoAdapterService = (IStreamAutoAdapterService) ServiceManager.getService(IStreamAutoAdapterService.class);
        if (iStreamAutoAdapterService != null) {
            iStreamAutoAdapterService.notifyPanelEvent(livePanelEvent);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IAdapterService
    public final void notifyPanelEventByLiveList(boolean z, int i, long j, long j2, boolean z2) {
        String str;
        LivePanelEvent livePanelEvent = new LivePanelEvent();
        livePanelEvent.LIZ(LivePanelType.SHOPPING_CAT);
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        livePanelEvent.LIZIZ = str;
        livePanelEvent.LIZJ = i;
        livePanelEvent.LJFF = j;
        livePanelEvent.LJI = j2;
        livePanelEvent.LJII = z2;
        IStreamAutoAdapterService iStreamAutoAdapterService = (IStreamAutoAdapterService) ServiceManager.getService(IStreamAutoAdapterService.class);
        if (iStreamAutoAdapterService != null) {
            iStreamAutoAdapterService.notifyPanelEvent(livePanelEvent);
        }
    }
}
