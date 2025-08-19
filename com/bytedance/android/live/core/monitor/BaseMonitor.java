package com.bytedance.android.live.core.monitor;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class BaseMonitor {

    /* loaded from: classes25.dex */
    public enum MonitorEventModule {
        COMMON("common"),
        ENTER_ROOM("enter_room"),
        BROADCAST("broadcast"),
        HYBRID("hybrid"),
        PAY("pay");

        public String name;

        public String getName() {
            return this.name;
        }

        MonitorEventModule(String str) {
            this.name = str;
        }
    }

    public static void LJIIJJI(JSONObject jSONObject, String str, float f) throws JSONException {
        try {
            jSONObject.put(str, f);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.bas12", "a", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LJIIL(JSONObject jSONObject, String str, int i) throws JSONException {
        try {
            jSONObject.put(str, i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.bas12", "a", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LJIILIIL(JSONObject jSONObject, String str, long j) throws JSONException {
        try {
            jSONObject.put(str, j);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.bas12", "a", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LJIILJJIL(JSONObject jSONObject, String str, String str2) throws JSONException {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.bas12", "a", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LJIILL(JSONObject jSONObject, String str, JSONObject jSONObject2) throws JSONException {
        try {
            jSONObject.put(str, jSONObject2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.bas12", "a", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LJIILLIIL(JSONObject jSONObject, String str, boolean z) throws JSONException {
        try {
            jSONObject.put(str, z);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.bas12", "a", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
