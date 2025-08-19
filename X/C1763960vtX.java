package X;

import O.O;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.monitor.RuntimeInfoUtils;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vtX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1763960vtX {
    public static boolean LIZ = true;
    public static TransmitThread LIZIZ;
    public static volatile boolean LIZJ;
    public static final Object LIZLLL = new Object();
    public static boolean LJ = false;

    public static void LIZ() {
        if (LIZ && LJ && !LIZJ) {
            synchronized (LIZLLL) {
                while (!LIZJ) {
                    try {
                        System.currentTimeMillis();
                        LIZLLL.wait();
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ttve.mon.mon12", "checkMonitorHasInited", "java/lang/InterruptedException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
    }

    public static String LIZIZ(String str) {
        JSONObject jSONObjectReportJsonHeaderInfo;
        String string = null;
        if (!LIZ) {
            return null;
        }
        LIZ();
        SDKMonitor sDKMonitorLIZ = C1770670w4M.LIZ();
        if (sDKMonitorLIZ != null && (jSONObjectReportJsonHeaderInfo = sDKMonitorLIZ.reportJsonHeaderInfo()) != null) {
            try {
                string = JSONObjectProtectorUtils.getString(jSONObjectReportJsonHeaderInfo, str);
                return string;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.mon.ColCompat", "getHeaderInfo", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return string;
    }

    public static void LJ(Context context) {
        boolean z;
        String name;
        boolean z2;
        String name2;
        boolean z3;
        String name3;
        boolean z4;
        String name4;
        if (!LIZ) {
            return;
        }
        HashMap map = new HashMap();
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        Sensor sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 4);
        boolean z5 = false;
        if (sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor != null) {
            z = true;
        } else {
            z = false;
        }
        map.put("te_sensor_type_gyroscope_exist", Boolean.valueOf(z));
        String name5 = null;
        if (sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor != null) {
            name = sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor.getName();
        } else {
            name = null;
        }
        map.put("te_sensor_type_gyroscope_name", name);
        Sensor sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 15);
        if (sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor2 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        map.put("te_sensor_type_game_rotation_vector_exist", Boolean.valueOf(z2));
        if (sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor2 != null) {
            name2 = sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor2.getName();
        } else {
            name2 = null;
        }
        map.put("te_sensor_type_game_rotation_vector_name", name2);
        Sensor sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 11);
        if (sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor3 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        map.put("te_sensor_type_rotation_vector_exist", Boolean.valueOf(z3));
        if (sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor3 != null) {
            name3 = sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor3.getName();
        } else {
            name3 = null;
        }
        map.put("te_sensor_type_rotation_vector_name", name3);
        Sensor sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 9);
        if (sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor4 != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        map.put("te_sensor_type_gravity_exist", Boolean.valueOf(z4));
        if (sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor4 != null) {
            name4 = sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor4.getName();
        } else {
            name4 = null;
        }
        map.put("te_sensor_type_gravity_name", name4);
        Sensor sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 1);
        if (sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor5 != null) {
            z5 = true;
        }
        map.put("te_sensor_type_accelerometer_exist", Boolean.valueOf(z5));
        if (sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor5 != null) {
            name5 = sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor5.getName();
        }
        map.put("te_sensor_type_accelerometer_name", name5);
        C1763970vtY.LIZLLL("iesve_veeditor_sensor_report", "iesve_veeditor_sensor_report", map);
    }

    public static void LJFF(String str, String str2) throws JSONException {
        JSONObject jSONObjectReportJsonHeaderInfo;
        if (!LIZ) {
            return;
        }
        LIZ();
        SDKMonitor sDKMonitorLIZ = C1770670w4M.LIZ();
        if (sDKMonitorLIZ != null && (jSONObjectReportJsonHeaderInfo = sDKMonitorLIZ.reportJsonHeaderInfo()) != null) {
            try {
                jSONObjectReportJsonHeaderInfo.put(str, str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.mon.ColCompat", "setHeaderInfo", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZJ(String str, int i, C1755910vgY c1755910vgY) throws JSONException {
        JSONObject jSONObject;
        if (!LIZ) {
            return;
        }
        LIZ();
        if (c1755910vgY != null) {
            try {
                jSONObject = new JSONObject();
                for (Map.Entry entry : ((HashMap) c1755910vgY.LIZ).entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.keyvaluepair.VEKeyValue", "parseJsonObj", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            jSONObject = null;
        }
        C1770670w4M.LIZJ(i, str, jSONObject);
    }

    public static void LIZLLL(String str, int i, JSONObject jSONObject) throws JSONException, NumberFormatException {
        if (!LIZ || jSONObject == null) {
            return;
        }
        LIZ();
        if (TextUtils.isEmpty(LIZIZ("device_id"))) {
            LJFF("device_id", "Unknown");
        }
        if (TextUtils.isEmpty(LIZIZ("user_id"))) {
            LJFF("user_id", "Unknown");
        }
        if (TextUtils.isEmpty(LIZIZ(Constants.EXTRA_KEY_APP_VERSION))) {
            LJFF(Constants.EXTRA_KEY_APP_VERSION, "Unknown");
        }
        try {
            for (Map.Entry entry : ((HashMap) RuntimeInfoUtils.LIZIZ()).entrySet()) {
                String str2 = (String) entry.getValue();
                if (((ArrayList) RuntimeInfoUtils.LIZJ).contains(entry.getKey())) {
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            float f = Float.parseFloat(str2);
                            new StringBuilder();
                            jSONObject.put(O.C("te_device_info_", (String) entry.getKey()), f);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.ttve.mon.mon12", "monitorStatusRate", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                } else {
                    new StringBuilder();
                    jSONObject.put(O.C("te_device_info_", (String) entry.getKey()), str2);
                }
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ttve.mon.mon12", "monitorStatusRate", "org/json/JSONException", ProfileManager.VERSION);
        }
        C1770670w4M.LIZJ(i, str, jSONObject);
    }
}
