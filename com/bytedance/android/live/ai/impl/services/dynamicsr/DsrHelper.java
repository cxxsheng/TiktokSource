package com.bytedance.android.live.ai.impl.services.dynamicsr;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class DsrHelper {
    public static final LimitedQueue<JSONObject> LIZ = new LimitedQueue<>(4);

    public static class LimitedQueue<E> extends LinkedList<E> {
        public int limit;

        public JSONArray jsonArray() {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < size(); i++) {
                jSONArray.put(get(i));
            }
            return jSONArray;
        }

        public LimitedQueue(int i) {
            this.limit = i;
        }

        @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
        public boolean add(E e) {
            super.add(e);
            while (size() > this.limit) {
                super.remove();
            }
            return true;
        }
    }

    public static synchronized void LIZ(Map<String, String> map) {
        if (map == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cpu_rate", map.get("cpu_rate"));
            jSONObject.put("cpu_speed", map.get("cpu_speed"));
            jSONObject.put("gpu_usage", map.get("gpu_usage"));
            jSONObject.put("fps", map.get("fps"));
            jSONObject.put("battery_state_android", map.get("battery_state_android"));
            jSONObject.put("battery_health", map.get("battery_health"));
            jSONObject.put("battery_scale", map.get("battery_scale"));
            jSONObject.put("temperature_android", map.get("temperature_android"));
            jSONObject.put("mem_java_free", map.get("mem_java_free"));
            jSONObject.put("mem_java_lave", map.get("mem_java_lave"));
            jSONObject.put("mem_java_total", map.get("mem_java_total"));
            jSONObject.put("mem_java_used", map.get("mem_java_used"));
            jSONObject.put("mem_vmsize", map.get("mem_vmsize"));
            LIZ.add(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.dyn21.dsr1", "uinf5p", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
