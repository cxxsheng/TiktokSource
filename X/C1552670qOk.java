package X;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.sdk.openadsdk.playable.ActionProxy;
import com.bytedance.sdk.openadsdk.playable.JsEventProxy;
import com.bytedance.sdk.openadsdk.playable.NetType;
import com.bytedance.sdk.openadsdk.playable.PlayablePlugin;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qOk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552670qOk implements ByteXGenericLifecycleObserver {
    public final Context a;
    public final InterfaceC1552620qOf b;
    public final LifecycleOwner c;
    public final PlayablePlugin d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() throws JSONException {
        this.c.getLifecycle().removeObserver(this);
        this.d.onDestroy();
        this.d.setIsMute(true);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() throws JSONException {
        this.d.onPause();
        this.d.setIsMute(true);
        this.d.setViewable(false);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() throws JSONException {
        this.d.onResume();
        this.d.setIsMute(false);
        this.d.setViewable(true);
    }

    public C1552670qOk(Context context, C1545390qD0 webViewWrapper, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(webViewWrapper, "webViewWrapper");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = context;
        this.b = webViewWrapper;
        this.c = lifecycleOwner;
        PlayablePlugin playablePluginCreateWithRifle = PlayablePlugin.createWithRifle(this.a, new JsEventProxy() { // from class: X.0qOi
            @Override // com.bytedance.sdk.openadsdk.playable.JsEventProxy
            public final void send(String str, JSONObject jSONObject) {
                if (TextUtils.isEmpty(str)) {
                    Logger.throwException(new IllegalArgumentException("playable sdk send empty event name"));
                    str = "stub_event";
                } else if (str == null) {
                    return;
                }
                this.LIZ.b.LIZ(str, jSONObject);
            }
        }, new ActionProxy() { // from class: X.0qd6
            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final boolean shouldInterceptSensor() {
                return true;
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final NetType getNetType() {
                String networkAccessType = NetworkUtils.getNetworkAccessType(AppContextManager.INSTANCE.getApplicationContext());
                if (networkAccessType != null) {
                    int iHashCode = networkAccessType.hashCode();
                    if (iHashCode != 1653) {
                        if (iHashCode != 1684) {
                            if (iHashCode != 1715) {
                                if (iHashCode != 1746) {
                                    if (iHashCode == 3649301 && networkAccessType.equals("wifi")) {
                                        return NetType.TYPE_WIFI;
                                    }
                                } else if (networkAccessType.equals("5g")) {
                                    return NetType.TYPE_5G;
                                }
                            } else if (networkAccessType.equals("4g")) {
                                return NetType.TYPE_4G;
                            }
                        } else if (networkAccessType.equals("3g")) {
                            return NetType.TYPE_3G;
                        }
                    } else if (networkAccessType.equals("2g")) {
                        return NetType.TYPE_2G;
                    }
                }
                return NetType.TYPE_UNKNOWN;
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void startSensorListen(Context context2, SensorEventListener sensorEventListener, int i, int i2) {
                SensorManager sensorManager;
                Sensor defaultSensor;
                Object systemService = null;
                if (context2 != null) {
                    systemService = context2.getSystemService("sensor");
                }
                if ((systemService instanceof SensorManager) && (sensorManager = (SensorManager) systemService) != null && (defaultSensor = SensorEntry.Companion.getDefaultSensor(sensorManager, i, TokenCert.Companion.with("bpea-aweme_playable_PlayableDefaultActionProxy_device"))) != null) {
                    if (!HeliosOptimize.shouldSkip(100700, sensorManager)) {
                        Object[] objArr = {sensorEventListener, defaultSensor, Integer.valueOf(i2)};
                        if (!HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
                            extraInfo.setHashTokenValue(1162656365);
                            extraInfo.psm = 0;
                            Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
                            if (resultPreInvoke.isIntercept()) {
                                ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                                return;
                            }
                        }
                    }
                    sensorManager.registerListener(sensorEventListener, defaultSensor, i2);
                }
            }
        });
        playablePluginCreateWithRifle.setPlayableClick(true);
        playablePluginCreateWithRifle.setDeviceId(DeviceRegisterManager.getDeviceId());
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        playablePluginCreateWithRifle.setAppName(appContextManager.getAppName());
        playablePluginCreateWithRifle.setInnerAppName(appContextManager.getStringAppName());
        playablePluginCreateWithRifle.setAppVersion(String.valueOf(appContextManager.getVersionCode()));
        this.d = playablePluginCreateWithRifle;
        playablePluginCreateWithRifle.setPlayableStyle("{\"name\": \"playableInfo\"}");
    }
}
