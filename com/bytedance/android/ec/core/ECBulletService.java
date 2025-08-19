package com.bytedance.android.ec.core;

import X.C0D7T;
import X.C1548740qIP;
import X.C1548770qIS;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter;
import com.bytedance.android.ec.adapter.api.browser.IOuterAnnieCardCallbackAdapter;
import com.bytedance.android.ec.adapter.api.browser.IOuterAnnieCardComponentAdapter;
import com.bytedance.android.ec.core.bullet.ECBulletBase;
import com.bytedance.android.ec.core.bullet.rifle.ECRifleOpenUtil;
import com.bytedance.android.ec.core.bullet.routes.BulletRoutes;
import com.bytedance.android.ec.core.bullet.views.BulletOpenPanelControl;
import com.bytedance.android.ec.core.bullet.views.BulletUIContainerDialogFragment;
import com.bytedance.android.ec.core.hybrid.ECBridgeProvider;
import com.bytedance.android.ec.core.hybrid.ECBridgeProviderInjector;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECOrderParamsCheckHelper;
import com.bytedance.android.ec.host.api.core.api.IECBulletService;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieCardCallback;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieCardComponent;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieComponent;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle;
import com.bytedance.android.ec.host.api.hybrid.IECBridgeProvider;
import com.bytedance.android.ec.host.api.hybrid.IECBridgeProviderFactory;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ECBulletService implements IECBulletService {
    @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
    public IECAnnieComponent createLiveAnnieComponent(Context context, String url, IECAnnieLifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
    public Object getCoreProvider() {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
    public String getBid() {
        return ECBulletBase.INSTANCE.getEcBid();
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
    public IECBridgeProvider getBridgeProvider() {
        ECBridgeProvider.LIZIZ.getClass();
        return C0D7T.LIZ();
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
    public void closeBulletPanel(String containerID) {
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        BulletUIContainerDialogFragment.Companion.getClass();
        BulletUIContainerDialogFragment bulletUIContainerDialogFragmentLIZ = C1548770qIS.LIZ(containerID);
        if (bulletUIContainerDialogFragmentLIZ != null) {
            bulletUIContainerDialogFragmentLIZ.dismissForever();
        }
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
    public void injectExternalBridges(Object obj) {
        IECBridgeProviderFactory iECBridgeProviderFactory;
        ECBridgeProviderInjector instance = ECBridgeProviderInjector.Companion.getINSTANCE();
        if (obj instanceof IECBridgeProviderFactory) {
            iECBridgeProviderFactory = (IECBridgeProviderFactory) obj;
        } else {
            iECBridgeProviderFactory = null;
        }
        instance.injectExternalBridges(iECBridgeProviderFactory);
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
    public void openSchema(Context context, String url, Bundle bundle) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        ECLiveHybridUtil.LIZLLL(context, url, bundle, false, false);
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
    public void openWithRifle(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        BulletRoutes bulletRoutes = BulletRoutes.INSTANCE;
        if (bulletRoutes.interceptAsPanelMode(url)) {
            bulletRoutes.openAsPanelMode(context, url);
        } else {
            ECRifleOpenUtil.openWithActivity(context, url, bundle);
        }
        ECOrderParamsCheckHelper.INSTANCE.checkParams(url);
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
    public IECLiveHybridComponent createLiveHybridComponent(Context context, String url, Map<String, ? extends Object> map, ViewGroup viewGroup, IECLiveHybridCallback iECLiveHybridCallback, boolean z) {
        Lifecycle lifecycle;
        ComponentActivity componentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        ECLiveHybridUtil.HybridType hybridType = ECLiveHybridUtil.HybridType.LYNX;
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
            lifecycle = componentActivity.getLifecycle();
        } else {
            lifecycle = null;
        }
        return ECLiveHybridUtil.createLiveHybridComponent(context, url, map, viewGroup, iECLiveHybridCallback, hybridType, lifecycle, z, false, null, null);
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
    public IECAnnieCardComponent createAnnieCardComponentAndRegisterCrashMonitor(Context context, ViewGroup viewGroup, String url, boolean z, Map<String, ? extends Object> map, final IECAnnieCardCallback callback) {
        IExternalHybridServiceAdapter iExternaHybridService;
        Uri uriBuild;
        Uri.Builder builderBuildUpon;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ECLiveHybridUtil eCLiveHybridUtil = ECLiveHybridUtil.INSTANCE;
        ECLiveHybridUtil.INSTANCE.getClass();
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService == null || (iExternaHybridService = iAdapterService.getIExternaHybridService()) == null) {
            return null;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(url, "http", false, 2, null)) {
            Intrinsics.checkNotNullExpressionValue(Uri.parse("").buildUpon(), "buildUpon(...)");
            if (z) {
                builderBuildUpon = Uri.parse("sslocal://webcast_lynxview?hybrid_type=lynx").buildUpon();
                Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
            } else {
                builderBuildUpon = Uri.parse("sslocal://webcast_webview?hybrid_type=h5").buildUpon();
                Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
            }
            Uri uriBuild2 = Uri.parse(url).buildUpon().build();
            Set<String> queryParameterNames = uriBuild2.getQueryParameterNames();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Intrinsics.checkNotNull(queryParameterNames);
            for (String str : queryParameterNames) {
                Intrinsics.checkNotNull(str);
                String queryParameter = uriBuild2.getQueryParameter(str);
                Intrinsics.checkNotNull(queryParameter, "null cannot be cast to non-null type kotlin.Any");
                linkedHashMap.put(str, queryParameter);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), entry.getValue().toString());
            }
            builderBuildUpon.appendQueryParameter("url", uriBuild2.toString());
            uriBuild = builderBuildUpon.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        } else {
            uriBuild = Uri.parse(url);
        }
        Intrinsics.checkNotNull(uriBuild);
        final IOuterAnnieCardComponentAdapter iOuterAnnieCardComponentAdapterCreateAnnieCardComponent = iExternaHybridService.createAnnieCardComponent(context, uriBuild, new IOuterAnnieCardCallbackAdapter() { // from class: X.0N9J
            @Override // com.bytedance.android.ec.adapter.api.browser.IOuterAnnieCardCallbackAdapter
            public final void onLoadSuccess(View view) {
                callback.onLoadSuccess(view);
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IOuterAnnieCardCallbackAdapter
            public final void onPrepareTemplateEnd(boolean z2, String resFrom) {
                Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                callback.onPrepareTemplateEnd(z2, resFrom);
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IOuterAnnieCardCallbackAdapter
            public final void onLoadFail(View view, String str2, String str3) {
                callback.onLoadFail(view, str2, str3);
            }
        });
        if (iOuterAnnieCardComponentAdapterCreateAnnieCardComponent == null) {
            return null;
        }
        iOuterAnnieCardComponentAdapterCreateAnnieCardComponent.registerCrashMonitor();
        iOuterAnnieCardComponentAdapterCreateAnnieCardComponent.load(null, map);
        viewGroup.addView(iOuterAnnieCardComponentAdapterCreateAnnieCardComponent.getMView());
        ECLiveHybridUtil.INSTANCE.getClass();
        return new IECAnnieCardComponent() { // from class: X.0qIQ
            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieCardComponent
            public final View getHybridView() {
                return iOuterAnnieCardComponentAdapterCreateAnnieCardComponent.getHybridView();
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieCardComponent
            public final View getMView() {
                return iOuterAnnieCardComponentAdapterCreateAnnieCardComponent.getMView();
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieCardComponent
            public final void registerCrashMonitor() {
                iOuterAnnieCardComponentAdapterCreateAnnieCardComponent.registerCrashMonitor();
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieCardComponent
            public final void release() {
                iOuterAnnieCardComponentAdapterCreateAnnieCardComponent.release();
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieCardComponent
            public final void unRegisterCrashMonitor() {
                iOuterAnnieCardComponentAdapterCreateAnnieCardComponent.unRegisterCrashMonitor();
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieCardComponent
            public final void injectCrashMonitor(LifecycleOwner lifecycleOwner) {
                iOuterAnnieCardComponentAdapterCreateAnnieCardComponent.injectCrashMonitor(lifecycleOwner);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieCardComponent
            public final void updateData(Map<String, ? extends Object> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                iOuterAnnieCardComponentAdapterCreateAnnieCardComponent.updateData(data);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieCardComponent
            public final void load(String str2, Map<String, ? extends Object> map2) {
                iOuterAnnieCardComponentAdapterCreateAnnieCardComponent.load(str2, map2);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieCardComponent
            public final void registerMethod(String name, BaseStatefulMethod.Provider provider) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(provider, "provider");
                iOuterAnnieCardComponentAdapterCreateAnnieCardComponent.registerMethod(name, provider);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieCardComponent
            public final <T> void sendJsEvent(String name, T data) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(data, "data");
                iOuterAnnieCardComponentAdapterCreateAnnieCardComponent.sendJsEvent(name, data);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieCardComponent
            public final <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(method, "method");
                iOuterAnnieCardComponentAdapterCreateAnnieCardComponent.registerMethod(name, method);
            }
        };
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECBulletService
    public void showBulletPanel(Context context, String schema, JSONObject jSONObject, int i, int i2, boolean z, int i3, String maskColor, boolean z2, boolean z3, JSONObject jSONObject2, JSONObject jSONObject3, boolean z4, boolean z5, String lastContainerId, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(maskColor, "maskColor");
        Intrinsics.checkNotNullParameter(lastContainerId, "lastContainerId");
        BulletOpenPanelControl.LIZ(context, C1548740qIP.LIZ(i, i2, i3, schema, maskColor, lastContainerId, jSONObject, jSONObject2, jSONObject3, z, z2, z3, z4, z5), function1, function12);
    }
}
