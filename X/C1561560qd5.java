package X;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.playable.ActionProxy;
import com.bytedance.sdk.openadsdk.playable.NetType;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qd5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561560qd5 extends ActionProxy {
    public String LIZ;
    public String LIZIZ;

    @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
    public final boolean shouldInterceptSensor() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
    public final NetType getNetType() {
        String networkAccessTypeWithCert = NetworkUtils.getNetworkAccessTypeWithCert(AppContextManager.INSTANCE.getApplicationContext(), TokenCert.Companion.with("bpea-aweme_playable_PlayableDefaultActionProxy"));
        Intrinsics.checkNotNullExpressionValue(networkAccessTypeWithCert, "getNetworkAccessTypeWithCert(...)");
        int iHashCode = networkAccessTypeWithCert.hashCode();
        if (iHashCode != 1653) {
            if (iHashCode != 1684) {
                if (iHashCode != 1715) {
                    if (iHashCode != 1746) {
                        if (iHashCode == 3649301) {
                            networkAccessTypeWithCert.equals("wifi");
                        }
                    } else if (!networkAccessTypeWithCert.equals("5g")) {
                    }
                } else if (!networkAccessTypeWithCert.equals("4g")) {
                }
            } else if (!networkAccessTypeWithCert.equals("3g")) {
            }
        } else if (networkAccessTypeWithCert.equals("2g")) {
        }
        return NetType.TYPE_UNKNOWN;
    }

    @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
    public final void onReportEventV1(JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ad_extra_data", jSONObject);
            jSONObject2.put("tag", "embeded_ad");
            jSONObject2.put("refer", "playable");
            jSONObject2.put("value", this.LIZ);
            jSONObject2.put("log_extra", this.LIZIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("playable_track", jSONObject2, "com.ss.android.ugc.aweme.playable.PlayableDefaultActionProxy", "com.ss.android.ugc.aweme.playable.PlayableDefaultActionProxy", "onReportEventV1", "(Lorg/json/JSONObject;)V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.pla125", "orev1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
    public final void startSensorListen(Context context, SensorEventListener sensorEventListener, int i, int i2) {
        SensorManager sensorManager;
        Sensor defaultSensor;
        Object systemService = null;
        if (context != null) {
            systemService = context.getSystemService("sensor");
        }
        if (!(systemService instanceof SensorManager) || (sensorManager = (SensorManager) systemService) == null || (defaultSensor = SensorEntry.Companion.getDefaultSensor(sensorManager, i, TokenCert.Companion.with("bpea-aweme_playable_PlayableDefaultActionProxy_device"))) == null) {
            return;
        }
        if (!HeliosOptimize.shouldSkip(100700, sensorManager)) {
            Object[] objArr = {sensorEventListener, defaultSensor, Integer.valueOf(i2)};
            if (!HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
                extraInfo.setHashTokenValue(1772727639);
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
