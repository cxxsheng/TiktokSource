package com.bytedance.android.ec.core.hybrid;

import X.C0D72;
import X.C0D73;
import X.C0D74;
import X.C0D75;
import X.C0D76;
import X.C0D7B;
import X.C0D7H;
import X.C0D7M;
import X.C0D7O;
import X.C0D7T;
import X.C0D7W;
import X.C0D7Y;
import X.C0DV2;
import X.C1H0Y;
import X.C1H0Z;
import X.C2354891H0a;
import X.C2354901H0b;
import X.C338070D7a;
import X.C338210D7o;
import X.C347800DdX;
import X.C539510Kz4;
import X.C592140N4f;
import X.C592150N4g;
import X.C613930Nvo;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.util.Pair;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.DebugTools;
import com.bytedance.android.ec.core.hybrid.bridges.ECBroadcastMethod;
import com.bytedance.android.ec.core.hybrid.bridges.ECMallDeliveryRecordMethod;
import com.bytedance.android.ec.core.hybrid.bridges.ECOpenQRCodeScanner;
import com.bytedance.android.ec.core.hybrid.bridges.ECReportCpsMethod;
import com.bytedance.android.ec.core.hybrid.bridges.ECVerifyReport;
import com.bytedance.android.ec.core.hybrid.events.ECStoreHeightChangeEvent;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.IMonitorService;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.UrlBuilder;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.hybrid.IECBridgeProvider;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import com.bytedance.android.ec.host.api.plugin.IECLivePluginService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.host.api.ttwebview.ITTWebWarmUpService;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.buynow.IDebugShoppingService;
import com.bytedance.android.ec.local.api.slice.ISliceDebugService;
import com.bytedance.android.ec.model.hybrid.IECBridgeMethod;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.helper.SearchVideoMemorySharer;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.api.host.IECPlayerHostService;
import com.bytedance.android.shopping.api.host.IECShareHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECBridgeProvider implements IECBridgeProvider {
    public static final C0D7T LIZIZ = new C0D7T();
    public static final Lazy<ECBridgeProvider> LIZJ = LazyKt__LazyJVMKt.lazy((ECBridgeProvider$Companion$INSTANCE$2) new Function0<ECBridgeProvider>() { // from class: com.bytedance.android.ec.core.hybrid.ECBridgeProvider$Companion$INSTANCE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ECBridgeProvider invoke() {
            return new ECBridgeProvider();
        }
    });
    public final String LIZ = DebugTools.INSTANCE.getTag("ECBridgeProvider");

    @Override // com.bytedance.android.ec.host.api.hybrid.IECBridgeProvider
    public final List<IECBridgeMethod> createBulletBridges() {
        LIZ("call createBulletBridges");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(ECBridgeProviderInjector.Companion.getINSTANCE().createBulletBridges());
        arrayList.add(new C0D72());
        arrayList.add(new C0D7H());
        arrayList.add(new C347800DdX());
        arrayList.add(new C0D7O());
        arrayList.add(new ECBaseBridgeMethod() { // from class: X.0D7Q
            public final String a = "toast";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                Context context = getContext();
                if (!params.has("text")) {
                    iReturn.onFailed(0, "no params found");
                    return;
                }
                String strOptString = params.optString("text");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                if (context != null) {
                    ECHostUIService.INSTANCE.showToast(context, strOptString, false, false);
                }
                iReturn.onSuccess(new JSONObject());
            }
        });
        arrayList.add(new C0D75());
        arrayList.add(new C0D74());
        arrayList.add(new C0D73());
        arrayList.add(new ECBroadcastMethod());
        arrayList.add(new ECOpenQRCodeScanner());
        arrayList.add(new C539510Kz4());
        arrayList.add(new ECBaseBridgeMethod() { // from class: X.0D7b
            public final String a = "isLivePluginInstall";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                boolean zIsLivePluginInstalled;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                IECLivePluginService iECLivePluginService = ECBaseHostService.INSTANCE.getIECLivePluginService();
                if (iECLivePluginService != null) {
                    zIsLivePluginInstalled = iECLivePluginService.isLivePluginInstalled();
                } else {
                    zIsLivePluginInstalled = false;
                }
                if (zIsLivePluginInstalled) {
                    iReturn.onSuccess(null);
                } else {
                    iReturn.onFailed(-1, null);
                }
            }
        });
        arrayList.add(new C0D7W());
        arrayList.add(new C338070D7a());
        arrayList.add(new C0D7Y());
        arrayList.add(new C0D7M());
        arrayList.add(new C592140N4f());
        arrayList.add(new C592150N4g());
        arrayList.add(new C613930Nvo());
        return arrayList;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECBridgeProvider
    public final List<IECBridgeMethod> createHostBridges() {
        LIZ("call createHostBridges");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(ECBridgeProviderInjector.Companion.getINSTANCE().createHostBridges());
        arrayList.add(new C347800DdX());
        arrayList.add(new C0D75());
        arrayList.add(new C0D74());
        arrayList.add(new C0D73());
        arrayList.add(new ECOpenQRCodeScanner());
        arrayList.add(new C539510Kz4());
        arrayList.add(new C0D76());
        arrayList.add(new C0D7W());
        arrayList.add(new C338070D7a());
        arrayList.add(new C0D7Y());
        arrayList.add(new C0D7M());
        arrayList.add(new C592140N4f());
        arrayList.add(new C592150N4g());
        arrayList.add(new C613930Nvo());
        return arrayList;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECBridgeProvider
    public final List<IECBridgeMethod> createLiveBridges() {
        ISliceDebugService iSliceDebugServiceSliceDebugShopping;
        List<Object> listLIZ;
        IDebugShoppingService iDebugShoppingServiceDebugShopping;
        List<Object> listLJ;
        IDebugShoppingService iDebugShoppingServiceDebugShopping2;
        List<Object> listLJI;
        LIZ("call createLiveBridges");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(ECBridgeProviderInjector.Companion.getINSTANCE().createLiveBridges());
        arrayList.add(new C0D72());
        arrayList.add(new C0D7H());
        arrayList.add(new C0D7O());
        arrayList.add(new C347800DdX());
        arrayList.add(new C0D75());
        arrayList.add(new C0D74());
        arrayList.add(new C0D73());
        arrayList.add(new ECOpenQRCodeScanner());
        arrayList.add(new C539510Kz4());
        arrayList.add(new ECBroadcastMethod());
        arrayList.add(new ECBaseBridgeMethod() { // from class: X.0D77
            public final String a = "shopAdjustHybridContainerHeight";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                Integer numValueOf = Integer.valueOf(params.optInt("height", 0));
                if (numValueOf.intValue() != 0) {
                    int iIntValue = numValueOf.intValue();
                    String strOptString = params.optString("targetContainer", "");
                    Intrinsics.checkNotNull(strOptString);
                    EventBusWrapper.post(new ECStoreHeightChangeEvent(iIntValue, strOptString));
                }
            }
        });
        arrayList.add(new ECBaseBridgeMethod() { // from class: X.0D7J
            public final String a = "ecOpenSystemSettings";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                Context context = getContext();
                if (context != null) {
                    ECBaseHostService.INSTANCE.openSystemSettingPage(context);
                }
                iReturn.onSuccess(null);
            }
        });
        arrayList.add(new C0DV2());
        arrayList.add(new ECBaseBridgeMethod() { // from class: X.0D8F
            public final C0D8H a = new IECSendJsEventCallBack() { // from class: X.0D8H
                @Override // com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack
                public final void sendJsEvent(String name, JSONObject params) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(params, "params");
                    sendEvent(name, params);
                }
            };

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return "ecSharePanel";
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                IECShareHostService iECHostShareService;
                IECShareHostService iECHostShareService2;
                BcmRawChain bcmChainByFinder;
                JSONObject json;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1);
                iReturn.onRawSuccess(jSONObject);
                String strOptString = params.optString("bcmChain");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() == 0 && (bcmChainByFinder = BtmSDK.INSTANCE.getBcmChainByFinder(PageFinder.via(getECBaseBridgeExtraParams().getHybridView()), 20, false)) != null && (json = bcmChainByFinder.toJSON()) != null) {
                    params.put("bcmChain", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json));
                }
                if (getContext() != null) {
                    ECSdk eCSdk = ECSdk.INSTANCE;
                    IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) eCSdk.getService(IEShoppingHostService.class);
                    if (iEShoppingHostService != null && (iECHostShareService2 = iEShoppingHostService.getIECHostShareService()) != null) {
                        iECHostShareService2.reportECShareClick(params, "click", params.optString("enterFrom"));
                    }
                    IEShoppingHostService iEShoppingHostService2 = (IEShoppingHostService) eCSdk.getService(IEShoppingHostService.class);
                    if (iEShoppingHostService2 != null && (iECHostShareService = iEShoppingHostService2.getIECHostShareService()) != null) {
                        iECHostShareService.openJsbPanel(params, this.a);
                    }
                }
            }
        });
        arrayList.add(new ECBaseBridgeMethod() { // from class: X.0D8E
            public final C0D8G a = new IECSendJsEventCallBack() { // from class: X.0D8G
                @Override // com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack
                public final void sendJsEvent(String name, JSONObject params) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(params, "params");
                    sendEvent(name, params);
                }
            };

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return "ecShareGoodsPanel";
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                IEShoppingHostService iEShoppingHostService;
                IECShareHostService iECHostShareService;
                IECShareHostService iECHostShareService2;
                BcmRawChain bcmChainByFinder;
                JSONObject json;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1);
                iReturn.onRawSuccess(jSONObject);
                String strOptString = params.optString("bcmChain");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() == 0 && (bcmChainByFinder = BtmSDK.INSTANCE.getBcmChainByFinder(PageFinder.via(getECBaseBridgeExtraParams().getHybridView()), 20, false)) != null && (json = bcmChainByFinder.toJSON()) != null) {
                    params.put("bcmChain", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json));
                }
                if (getContext() != null) {
                    ECSdk eCSdk = ECSdk.INSTANCE;
                    IEShoppingHostService iEShoppingHostService2 = (IEShoppingHostService) eCSdk.getService(IEShoppingHostService.class);
                    if (iEShoppingHostService2 != null && (iECHostShareService2 = iEShoppingHostService2.getIECHostShareService()) != null) {
                        iECHostShareService2.reportECShareClick(params, "click", params.optString("enterFrom"));
                    }
                    View hybridView = getECBaseBridgeExtraParams().getHybridView();
                    if (hybridView != null && (iEShoppingHostService = (IEShoppingHostService) eCSdk.getService(IEShoppingHostService.class)) != null && (iECHostShareService = iEShoppingHostService.getIECHostShareService()) != null) {
                        iECHostShareService.openGoodsJSBPanel(params, this.a, hybridView);
                    }
                }
            }
        });
        arrayList.add(new ECBaseBridgeMethod() { // from class: X.0OCI
            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return "getOrderPrefetchData";
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String requestId = params.optString("requestId");
                JSONObject jSONObject = C0OCH.LIZ;
                Intrinsics.checkNotNull(requestId);
                Intrinsics.checkNotNullParameter(requestId, "requestId");
                Map<String, C0OCK> map = C0OCH.LJIIIZ;
                if (map.containsKey(requestId)) {
                    C0OCK c0ockRemove = map.remove(requestId);
                    if (c0ockRemove == null) {
                        C0OCH.LJIIJ.put(requestId, iReturn);
                        return;
                    }
                    int i = c0ockRemove.LIZIZ;
                    if (i == 1) {
                        C0OCH.LJFF(c0ockRemove, iReturn);
                        return;
                    } else {
                        C0OCH.LIZIZ(i, iReturn);
                        return;
                    }
                }
                C0OCH.LIZIZ(3, iReturn);
            }
        });
        arrayList.add(new ECBaseBridgeMethod() { // from class: X.0D7j
            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return "mallTryPausePlayer";
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                IECPlayerHostService iECHostPlayerService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECHostPlayerService();
                if (iECHostPlayerService != null) {
                    iECHostPlayerService.pauseVideoPlaying();
                }
                iReturn.onSuccess(null);
            }
        });
        arrayList.add(new ECBaseBridgeMethod() { // from class: X.0D7l
            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return "mallTryResumePlayer";
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                IECPlayerHostService iECHostPlayerService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECHostPlayerService();
                if (iECHostPlayerService != null) {
                    iECHostPlayerService.recoverVideo();
                    iECHostPlayerService.recoverAudio();
                }
                iReturn.onSuccess(null);
            }
        });
        arrayList.add(new ECBaseBridgeMethod() { // from class: X.0D7k
            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return "mallPlayerIsPlaying";
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                JSONObject jSONObject = new JSONObject();
                boolean z = true;
                jSONObject.put("code", 1);
                IECPlayerHostService iECHostPlayerService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECHostPlayerService();
                if (iECHostPlayerService == null || !iECHostPlayerService.isPlaying()) {
                    z = false;
                }
                jSONObject.put("isPlaying", z);
                iReturn.onRawSuccess(jSONObject);
            }
        });
        arrayList.add(new C0D76());
        arrayList.add(new ECBaseBridgeMethod() { // from class: X.0D71
            public final String a = "ecOpenSchema";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            static {
                new Object() { // from class: X.0CPi
                };
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("url", "");
                JSONObject jSONObject = new JSONObject();
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() <= 0) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    Context context = getContext();
                    if (context != null) {
                        ECLiveHybridUtil.LIZLLL(context, strOptString, null, false, false);
                    }
                    jSONObject.put("code", 1);
                } else {
                    jSONObject.put("code", 0);
                }
                iReturn.onRawSuccess(jSONObject);
            }
        });
        arrayList.add(new ECReportCpsMethod());
        arrayList.add(new ECVerifyReport());
        arrayList.add(new ECBaseBridgeMethod() { // from class: X.0D79
            public final String a = "ecSchemaMonitor";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            static {
                new Object() { // from class: X.0CPX
                };
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                try {
                    String strOptString = params.optString(Scene.SCENE_SERVICE);
                    if (!StringUtilKt.isNotNullOrEmpty(strOptString)) {
                        strOptString = null;
                    }
                    String strOptString2 = params.optString("params");
                    if (!StringUtilKt.isNotNullOrEmpty(strOptString2)) {
                        strOptString2 = null;
                    }
                    Context context = getContext();
                    if (context != null && strOptString != null && strOptString2 != null) {
                        String strOptString3 = params.optString("contextProvider");
                        if (!StringUtilKt.isNotNullOrEmpty(strOptString3)) {
                            strOptString3 = null;
                        }
                        String strOptString4 = params.optString("scriptPath");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                        String string = StringsKt__StringsKt.trim((CharSequence) strOptString4).toString();
                        if (!StringUtilKt.isNotNullOrEmpty(string)) {
                            string = null;
                        }
                        IMonitorService iMonitorService = (IMonitorService) ECSdk.INSTANCE.getService(IMonitorService.class);
                        if (iMonitorService != null) {
                            iMonitorService.monitor(context, strOptString, strOptString2, strOptString3, string);
                        }
                        iReturn.onSuccess(null);
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.bri.ECSchemaMonitor", "h", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
                iReturn.onFailed(0, null);
            }
        });
        arrayList.add(new C2354891H0a());
        arrayList.add(new C1H0Z());
        arrayList.add(new C1H0Y());
        arrayList.add(new C2354901H0b());
        arrayList.add(new ECBaseBridgeMethod() { // from class: X.0D7g
            public final String a = "warmUpTTWeb";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            static {
                new Object() { // from class: X.0CPn
                };
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                ITTWebWarmUpService iTTWebWarmUpService;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
                if (iECHostService != null) {
                    iTTWebWarmUpService = iECHostService.getITTWebWarmUpService();
                } else {
                    iTTWebWarmUpService = null;
                }
                if (iTTWebWarmUpService == null) {
                    iReturn.onFailed(-1, "service is null");
                    return;
                }
                try {
                    int iOptInt = params.optInt("mode", 0);
                    if (iOptInt != 1) {
                        if (iOptInt != 2) {
                            iReturn.onFailed(-1, "mode " + iOptInt + " is invalid");
                            return;
                        }
                        iTTWebWarmUpService.warmUpRenderAndBrowserOnUI();
                        iReturn.onSuccess(new JSONObject());
                        return;
                    }
                    iTTWebWarmUpService.warmUpRenderAsync();
                    iReturn.onSuccess(new JSONObject());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.bri.ttw13", "h", "java/lang/Exception", ProfileManager.VERSION);
                    iReturn.onFailed(-1, "warmup failed on " + e.getMessage());
                }
            }
        });
        arrayList.add(new ECBaseBridgeMethod() { // from class: X.0D7A
            public final String a = "optShopSetting";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("key");
                Object objOptString = params.optString("defaultValue");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() > 0) {
                    Intrinsics.checkNotNull(objOptString);
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj = ExperimentEntityUtiilKt.setting(strOptString, String.class, objOptString, Setting.INSTANCE.isSticky());
                            if (obj == null) {
                                Intrinsics.throwNpe();
                            }
                            objOptString = OptSettingManager.getShopSetting(strOptString, obj, objOptString);
                        } else {
                            Object obj2 = ExperimentEntityUtiilKt.setting(strOptString, String.class, objOptString, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            objOptString = obj2;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.bri.ecs104", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    iReturn.onSuccess(objOptString);
                    return;
                }
                iReturn.onFailed(0, "key 不能为空");
            }
        });
        arrayList.add(new ECBaseBridgeMethod() { // from class: X.0D7r
            public final String a = "openSearchMerchandiseVideoDetail";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            static {
                new Object() { // from class: X.0CPh
                };
            }

            public final void LIZ(JSONObject jSONObject) {
                String strOptString;
                try {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("logExtra");
                    if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("btm")) != null) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("bcm");
                        if (jSONObjectOptJSONObject2 == null) {
                            jSONObjectOptJSONObject2 = new JSONObject();
                        }
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        BtmModel btmModel = new BtmModel();
                        btmModel.setBtm(strOptString);
                        PageFinder pageFinderVia = PageFinder.via(getECBaseBridgeExtraParams().getHybridView());
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        btmModel.setPageFinder(pageFinderVia);
                        btmModel.setBcm(BcmParams.Companion.fromJSON(jSONObjectOptJSONObject2));
                        jSONObjectOptJSONObject.put("source_btm_token", btmSDK.createJumpSourceBtmTokenForJSB(btmModel));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.bri.ope29", "pusobtmtok", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                Activity activity;
                Activity activity2;
                ActivityOptionsCompat activityOptionsCompatMakeSceneTransitionAnimation;
                Bundle bundle;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String str = "openSearchMerchandiseVideoDetail-" + System.currentTimeMillis();
                try {
                    LIZ(params);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    SearchVideoMemorySharer.INSTANCE.put(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    UrlBuilder urlBuilder = new UrlBuilder("//search/order_middle");
                    urlBuilder.addParam("key", str);
                    String strBuild = urlBuilder.build();
                    Context context = getContext();
                    if ((context instanceof Activity) && (activity2 = (Activity) context) != null && (activityOptionsCompatMakeSceneTransitionAnimation = ActivityOptionsCompat.makeSceneTransitionAnimation(activity2, new Pair[0])) != null && (bundle = activityOptionsCompatMakeSceneTransitionAnimation.toBundle()) != null) {
                        ECRouterService.INSTANCE.openSchemaWithAnimation(getContext(), strBuild, bundle);
                    } else {
                        ECRouterService.INSTANCE.openSchema(getContext(), strBuild);
                        Context context2 = getContext();
                        if ((context2 instanceof Activity) && (activity = (Activity) context2) != null) {
                            activity.overridePendingTransition(R.anim.__res_0x7f0102b5, R.anim.__res_0x7f0102b6);
                        }
                    }
                    iReturn.onSuccess(null);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.bri.ope29", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    iReturn.onFailed(-1, th.getMessage());
                    SearchVideoMemorySharer.INSTANCE.remove(str);
                }
            }
        });
        arrayList.add(new C338210D7o(0));
        arrayList.add(new ECBaseBridgeMethod() { // from class: X.0D7I
            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return "ecTabMallSupported";
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1);
                IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
                if (iEShoppingHostService != null) {
                    boolValueOf = Boolean.valueOf(iEShoppingHostService.isTabMallTabSupported());
                } else {
                    boolValueOf = null;
                }
                jSONObject.put("isSupported", boolValueOf);
                iReturn.onRawSuccess(jSONObject);
            }
        });
        arrayList.add(new C0D7B());
        arrayList.add(new C0D7W());
        arrayList.add(new ECBaseBridgeMethod() { // from class: X.0Dat
            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return "ec.imagePreload";
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(org.json.JSONObject r16, com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn r17) throws org.json.JSONException {
                /*
                    r15 = this;
                    java.lang.String r0 = "params"
                    r1 = r16
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    java.lang.String r0 = "iReturn"
                    r5 = r17
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    com.google.gson.Gson r2 = com.bytedance.android.ec.core.utils.GsonUtil.LIZ()     // Catch: java.lang.Throwable -> L97
                    java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1)     // Catch: java.lang.Throwable -> L97
                    java.lang.Class<X.0Dau> r0 = X.C346170Dau.class
                    java.lang.Object r1 = r2.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L97
                    X.0Dau r1 = (X.C346170Dau) r1     // Catch: java.lang.Throwable -> L97
                    r6 = 0
                    if (r1 == 0) goto L92
                    java.util.List r0 = r1.LIZIZ()     // Catch: java.lang.Throwable -> L97
                    if (r0 == 0) goto L93
                    java.util.Iterator r4 = r0.iterator()     // Catch: java.lang.Throwable -> L97
                L2b:
                    boolean r0 = r4.hasNext()     // Catch: java.lang.Throwable -> L97
                    if (r0 == 0) goto L93
                    java.lang.Object r9 = r4.next()     // Catch: java.lang.Throwable -> L97
                    java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L97
                    X.0z4z r8 = new X.0z4z     // Catch: java.lang.Throwable -> L97
                    java.lang.String r3 = r1.LIZ()     // Catch: java.lang.Throwable -> L97
                    java.lang.String r2 = ""
                    if (r3 != 0) goto L42
                    r3 = r2
                L42:
                    java.lang.String r0 = r1.LIZLLL()     // Catch: java.lang.Throwable -> L97
                    if (r0 == 0) goto L49
                    r2 = r0
                L49:
                    r8.<init>(r3, r2)     // Catch: java.lang.Throwable -> L97
                    java.lang.String r2 = r1.LIZJ()     // Catch: java.lang.Throwable -> L97
                    if (r2 == 0) goto L7b
                    int r0 = r2.hashCode()     // Catch: java.lang.Throwable -> L97
                    switch(r0) {
                        case -1078030475: goto L7d;
                        case 107348: goto L70;
                        case 3202466: goto L65;
                        case 1124382641: goto L5a;
                        default: goto L59;
                    }     // Catch: java.lang.Throwable -> L97
                L59:
                    goto L90
                L5a:
                    java.lang.String r0 = "immediate"
                    boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L97
                    if (r0 == 0) goto L90
                    com.facebook.imagepipeline.common.Priority r11 = com.facebook.imagepipeline.common.Priority.IMMEDIATE     // Catch: java.lang.Throwable -> L97
                    goto L87
                L65:
                    java.lang.String r0 = "high"
                    boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L97
                    if (r0 == 0) goto L90
                    com.facebook.imagepipeline.common.Priority r11 = com.facebook.imagepipeline.common.Priority.HIGH     // Catch: java.lang.Throwable -> L97
                    goto L87
                L70:
                    java.lang.String r0 = "low"
                    boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L97
                    if (r0 == 0) goto L90
                    com.facebook.imagepipeline.common.Priority r11 = com.facebook.imagepipeline.common.Priority.LOW     // Catch: java.lang.Throwable -> L97
                    goto L87
                L7b:
                    r11 = r6
                    goto L87
                L7d:
                    java.lang.String r0 = "medium"
                    boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L97
                    if (r0 == 0) goto L90
                    com.facebook.imagepipeline.common.Priority r11 = com.facebook.imagepipeline.common.Priority.MEDIUM     // Catch: java.lang.Throwable -> L97
                L87:
                    r14 = 1
                    r7 = r6
                    r10 = r6
                    r12 = r6
                    r13 = r6
                    com.bytedance.android.ec.core.imagex.ImageExtensionsKt.LJJIFFI(r6, r7, r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L97
                    goto L2b
                L90:
                    r11 = r6
                    goto L87
                L92:
                    r1 = r6
                L93:
                    kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L97
                    goto Laa
                L97:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.a.e.co.hy.bri.eci5"
                    java.lang.String r2 = "h"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                    kotlin.Result.m1866constructorimpl(r0)
                Laa:
                    org.json.JSONObject r2 = new org.json.JSONObject
                    r2.<init>()
                    r0 = 1
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    java.lang.String r0 = "code"
                    r2.putOpt(r0, r1)
                    r5.onRawSuccess(r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C346160Dat.handle(org.json.JSONObject, com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod$IReturn):void");
            }
        });
        arrayList.add(new C338070D7a());
        arrayList.add(new ECBaseBridgeMethod() { // from class: X.0D7R
            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return "ecMultiMallSupported";
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1);
                IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
                if (iEShoppingHostService != null) {
                    boolValueOf = Boolean.valueOf(iEShoppingHostService.isMultiMallSupported());
                } else {
                    boolValueOf = null;
                }
                jSONObject.put("isSupported", boolValueOf);
                iReturn.onRawSuccess(jSONObject);
            }
        });
        arrayList.add(new C0D7Y());
        arrayList.add(new ECBaseBridgeMethod() { // from class: X.0D7P
            public final String a = "ec.getSliceChannelVersion";

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("channel");
                JSONObject jSONObject = new JSONObject();
                Intrinsics.checkNotNull(strOptString);
                long jLIZ = C599240NVn.LIZ(strOptString);
                jSONObject.put("code", 1);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("gecko_channel_version", jLIZ);
                jSONObject.put("data", jSONObject2);
                iReturn.onRawSuccess(jSONObject);
            }
        });
        arrayList.add(new C0D7M());
        arrayList.add(new ECMallDeliveryRecordMethod());
        arrayList.add(new C592140N4f());
        arrayList.add(new C592150N4g());
        arrayList.add(new C613930Nvo());
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
            if (eCLocalService != null && (iDebugShoppingServiceDebugShopping2 = eCLocalService.debugShopping()) != null && (listLJI = iDebugShoppingServiceDebugShopping2.LJI()) != null) {
                for (Object obj : listLJI) {
                    if ((obj instanceof IECBridgeMethod) && obj != null) {
                        arrayList.add(obj);
                    }
                }
            }
            IECLocalService eCLocalService2 = ECLocalService.INSTANCE.getInstance();
            if (eCLocalService2 != null && (iDebugShoppingServiceDebugShopping = eCLocalService2.debugShopping()) != null && (listLJ = iDebugShoppingServiceDebugShopping.LJ()) != null) {
                for (Object obj2 : listLJ) {
                    if ((obj2 instanceof IECBridgeMethod) && obj2 != null) {
                        arrayList.add(obj2);
                    }
                }
            }
            IECLocalService eCLocalService3 = ECLocalService.INSTANCE.getInstance();
            if (eCLocalService3 != null && (iSliceDebugServiceSliceDebugShopping = eCLocalService3.sliceDebugShopping()) != null && (listLIZ = iSliceDebugServiceSliceDebugShopping.LIZ()) != null) {
                for (Object obj3 : listLIZ) {
                    if ((obj3 instanceof IECBridgeMethod) && obj3 != null) {
                        arrayList.add(obj3);
                    }
                }
            }
        }
        return arrayList;
    }

    public final void LIZ(String str) {
        if (ECSdk.INSTANCE.isInitialized()) {
            ECLogService.INSTANCE.tag(this.LIZ).i(str);
        }
    }
}
