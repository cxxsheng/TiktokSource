package com.benchmark.presenter;

import X.C2268001Dj9;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class SensorInfoBridge {
    private String keyToString(int i) {
        if (i == 12) {
            return "relative_humidity";
        }
        if (i == 13) {
            return "temperature";
        }
        if (i == 18) {
            return "step_detector";
        }
        if (i == 19) {
            return "step_counter";
        }
        switch (i) {
            case 1:
                return "accelerometer";
            case 2:
                return "magnetic_field";
            case 3:
                return "orientation";
            case 4:
                return "gyroscope";
            case 5:
                return "light";
            case 6:
                return "pressure";
            case 7:
                return "temperature";
            case 8:
                return "proximity";
            case 9:
                return "gravity";
            case 10:
                return "linear_acceleration";
            default:
                return "other";
        }
    }

    public String getSensorInfo() throws JSONException {
        List<Sensor> sensorList;
        SensorManager sensorManager;
        Context context = C2268001Dj9.LJIJI.LIZ;
        if (context == null || context.getSystemService("sensor") == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            TokenCert tokenCertWith = TokenCert.with("bpea-bytebench_collection_sensor");
            Context context2 = C2268001Dj9.LJIJI.LIZ;
            if (context2 != null && (sensorManager = (SensorManager) context2.getSystemService("sensor")) != null) {
                sensorList = SensorEntry.Companion.getSensorList(sensorManager, -1, tokenCertWith);
            } else {
                sensorList = null;
            }
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (sensorList == null) {
            return null;
        }
        for (Sensor sensor : sensorList) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", sensor.getName());
            jSONObject2.put("maxRange", sensor.getMaximumRange());
            jSONObject2.put("minDelay", sensor.getMinDelay());
            jSONObject2.put("power", sensor.getPower());
            jSONObject2.put("resolution", sensor.getResolution());
            jSONObject2.put("type", sensor.getType());
            jSONObject2.put("vendor", sensor.getVendor());
            jSONObject2.put("version", sensor.getVersion());
            String strValueOf = String.valueOf(sensor.getType());
            if (!jSONObject.has(strValueOf)) {
                jSONObject.put(strValueOf, new JSONArray());
            }
            JSONObjectProtectorUtils.getJSONArray(jSONObject, strValueOf).put(jSONObject2);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }
}
