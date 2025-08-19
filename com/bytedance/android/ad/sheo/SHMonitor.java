package com.bytedance.android.ad.sheo;

import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SHMonitor {
    public static final Companion Companion = new Companion();
    public Map<String, Object> commonMap;
    public final Map<String, Object> customMap;
    public final Map<String, Long> eventMap;

    public static final class Companion {
    }

    public final void createComponentTreeStart() {
        this.eventMap.put("create_component_tree_start", Long.valueOf(System.currentTimeMillis()));
    }

    public final void firstScreenFinish() {
        this.eventMap.put("first_screen_finish", Long.valueOf(System.currentTimeMillis()));
    }

    public final void initNodeFinish() {
        this.eventMap.put("init_node_finish", Long.valueOf(System.currentTimeMillis()));
    }

    public final void initNodeStart() {
        this.eventMap.put("init_node_start", Long.valueOf(System.currentTimeMillis()));
    }

    public final void loadTemplateFinish() {
        this.eventMap.put("load_template_finish", Long.valueOf(System.currentTimeMillis()));
    }

    public final void loadTemplateStart() {
        this.eventMap.put("load_template_start", Long.valueOf(System.currentTimeMillis()));
    }

    public final void parseTemplateStart() {
        this.eventMap.put("parse_template_start", Long.valueOf(System.currentTimeMillis()));
    }

    public final void setLoadFromCdn() {
        this.eventMap.put("load_template_type", 2L);
    }

    public final void setLoadFromGecko() {
        this.eventMap.put("load_template_type", 1L);
    }

    public SHMonitor() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.eventMap = linkedHashMap;
        this.commonMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        this.customMap = linkedHashMap2;
        linkedHashMap.clear();
        this.commonMap.clear();
        linkedHashMap2.clear();
        linkedHashMap.put("load_template_type", 0L);
        linkedHashMap.put("result_state", 0L);
        linkedHashMap.put("before_parse_template_switch_thread_duration", 0L);
        linkedHashMap.put("before_render_ui_switch_thread_duration", 0L);
        linkedHashMap2.put("custom_trace_1", "");
        linkedHashMap2.put("custom_trace_2", "");
        linkedHashMap2.put("custom_trace_3", "");
        linkedHashMap2.put("custom_trace_4", "");
        linkedHashMap2.put("custom_trace_5", 0);
        linkedHashMap2.put("custom_trace_6", 0);
        linkedHashMap2.put("custom_trace_7", 0);
        linkedHashMap2.put("custom_trace_8", 0);
    }

    public final void setCommonMap(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.commonMap = TypeIntrinsics.asMutableMap(map);
    }

    public final void setSwitchThreadDurationBeforeParseTemplate(long j) {
        this.eventMap.put("before_parse_template_switch_thread_duration", Long.valueOf(j));
    }

    public final void setSwitchThreadDurationBeforeRender(long j) {
        this.eventMap.put("before_render_ui_switch_thread_duration", Long.valueOf(j));
    }

    public final void report(long j) {
        this.eventMap.put("result_state", Long.valueOf(j));
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Long> entry : this.eventMap.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue().longValue());
        }
        for (Map.Entry<String, Object> entry2 : this.commonMap.entrySet()) {
            jSONObject.put(entry2.getKey(), entry2.getValue());
        }
        for (Map.Entry<String, Object> entry3 : this.customMap.entrySet()) {
            jSONObject.put(entry3.getKey(), entry3.getValue());
        }
        jSONObject.put("sdk_version_code", 20000);
        SheoSDK sheoSDK = SheoSDK.INSTANCE;
        jSONObject.put("custom_trace_8", sheoSDK.getUseCount());
        jSONObject.put("custom_trace_5", sheoSDK.getPreloadDuration());
        IAdEventDepend iAdEventDepend = (IAdEventDepend) BDASdkServiceManager.Companion.getService(IAdEventDepend.class, null);
        if (iAdEventDepend == null) {
            return;
        }
        iAdEventDepend.onEventV3("sheo_component_load_v1", jSONObject);
    }

    public final void traceCustomEvent(String eventName, Object value) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(value, "value");
        this.customMap.put(eventName, value);
    }
}
