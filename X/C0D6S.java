package X;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.apt.IECAPTService;
import com.bytedance.android.ec.core.monitor.IMonitorService;
import com.bytedance.android.ec.core.monitor.attribution.ActionTrackerPlugin;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.vmsdk.IVmSdkService;
import com.bytedance.android.ec.core.vmsdk.JsWorkerWrapper;
import com.bytedance.android.ec.core.vmsdk.VmSdkConfig;
import com.bytedance.android.ec.core.vmsdk.VmSdkSetting;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D6S, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D6S implements IMonitorService {
    public static final WeakHashMap<Context, Unit> LIZ;

    static {
        new Object() { // from class: X.0CPx
        };
        LIZ = new WeakHashMap<>();
    }

    @Override // com.bytedance.android.ec.core.monitor.IMonitorService
    public final void monitor(Context context, String scene, String params, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(params, "params");
        monitorParams(context, scene, scene, params, str, str2);
    }

    @Override // com.bytedance.android.ec.core.monitor.IMonitorService
    public final void monitorParams(Context context, String moduleName, String scriptMethod, String params, String str) {
        String ecomVmsdkVerifyGoodsDetailCheck;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(scriptMethod, "scriptMethod");
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(moduleName, "live")) {
            ecomVmsdkVerifyGoodsDetailCheck = VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().LJIIJ();
        } else if (Intrinsics.areEqual(moduleName, "product_detail")) {
            ecomVmsdkVerifyGoodsDetailCheck = VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().getEcomVmsdkVerifyGoodsDetailCheck();
        } else {
            ecomVmsdkVerifyGoodsDetailCheck = null;
        }
        monitorParams(context, moduleName, scriptMethod, params, str, ecomVmsdkVerifyGoodsDetailCheck);
    }

    @Override // com.bytedance.android.ec.core.monitor.IMonitorService
    public final void monitorParams(final Context context, String scene, String scriptMethod, String params, String str, String str2) {
        IVmSdkService iVmSdkService;
        JsWorkerWrapper jsWorker;
        String strLJIIJ = str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(scriptMethod, "scriptMethod");
        Intrinsics.checkNotNullParameter(params, "params");
        if (ECAppInfoService.INSTANCE.isLocalTest() || ECSettingKeys.getECOM_ENABLE_VMSDK_PARAMS_VERIFY()) {
            ActionTrackerPlugin.Companion companion = ActionTrackerPlugin.Companion;
            companion.getClass();
            AtomicBoolean atomicBoolean = ActionTrackerPlugin.LIZJ;
            if (atomicBoolean.compareAndSet(false, true)) {
                IECAPTService iECAPTService = (IECAPTService) ECSdk.INSTANCE.getService(IECAPTService.class);
                if (iECAPTService != null) {
                    iECAPTService.registerPlugin(companion.getINSTANCE());
                } else {
                    atomicBoolean.set(false);
                }
            }
            if (scene.length() == 0) {
                return;
            }
            if ((strLJIIJ != null || (strLJIIJ = VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().LJIIJ()) != null) && (iVmSdkService = (IVmSdkService) ECSdk.INSTANCE.getService(IVmSdkService.class)) != null && (jsWorker = iVmSdkService.getJsWorker(context, new VmSdkConfig(strLJIIJ, scene, false, null, null, 508))) != null) {
                jsWorker.LIZIZ("__MonitorJsStartTime__ = new Date().getTime();");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("app.");
                sb.append(scriptMethod);
                String strRelease = StringBuilderCache.release(sb);
                String[] strArr = new String[2];
                strArr[0] = params;
                if (!StringUtilKt.isNotNullOrEmpty(str) || str == null) {
                    str = "";
                }
                strArr[1] = str;
                jsWorker.executeJsFunction(strRelease, strArr);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("app.sendLogV3('livesdk_check_param_time', {duration: (new Date().getTime()) - __MonitorJsStartTime__, scene: '");
                sb2.append(scene);
                sb2.append("', action: 1})");
                jsWorker.LIZIZ(StringBuilderCache.release(sb2));
            }
            if (!LIZ.containsKey(context)) {
                Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                Runnable runnable = new Runnable() { // from class: X.0D6T
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LifecycleOwner lifecycleOwner;
                        ComponentCallbacks2 activity = PluginHelper.getActivity(context);
                        if (!(activity instanceof LifecycleOwner) || (lifecycleOwner = (LifecycleOwner) activity) == null) {
                            lifecycleOwner = ECQuickUtilKt.LIZIZ;
                        }
                        final Lifecycle lifecycle = lifecycleOwner.getLifecycle();
                        final Context context2 = context;
                        lifecycle.addObserver(new LifecycleEventObserver() { // from class: X.0D6U
                            @Override // androidx.lifecycle.LifecycleEventObserver
                            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                                Intrinsics.checkNotNullParameter(source, "source");
                                Intrinsics.checkNotNullParameter(event, "event");
                                if (event == Lifecycle.Event.ON_DESTROY) {
                                    IVmSdkService iVmSdkService2 = (IVmSdkService) ECSdk.INSTANCE.getService(IVmSdkService.class);
                                    if (iVmSdkService2 != null) {
                                        iVmSdkService2.destroyWorker(context2);
                                    }
                                    C0D6S.LIZ.remove(context2);
                                    lifecycle.removeObserver(this);
                                }
                            }
                        });
                        C0D6S.LIZ.put(context2, Unit.INSTANCE);
                    }
                };
                if (!Intrinsics.areEqual(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, Looper.myLooper())) {
                    TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                    QmiHandler.setName2(transmitHandler, "MonitorService_monitorParams");
                    transmitHandler.post(runnable);
                    return;
                }
                runnable.run();
            }
        }
    }
}
