package com.bytedance.android.ec.hybrid.card.util;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECLynxCardPerfSession {
    public String LIZ;
    public String LIZJ;
    public Integer LIZLLL;
    public String LJI;
    public JSONObject LJII;
    public Function0<? extends JSONObject> LJIIIZ;
    public Long LIZIZ = -1L;
    public Long LJ = -1L;
    public Long LJFF = -1L;
    public final ConcurrentHashMap<String, String> LJIIIIZZ = new ConcurrentHashMap<>();

    public final Long getCardCreateTime() {
        return this.LIZIZ;
    }

    public final Long getDrawEnd() {
        return this.LJ;
    }

    public final Long getDrawEndSSR() {
        return this.LJFF;
    }

    public final Integer getItemType() {
        return this.LIZLLL;
    }

    public final ConcurrentHashMap<String, String> getParamsMap() {
        return this.LJIIIIZZ;
    }

    public final JSONObject getResourceInfo() {
        return this.LJII;
    }

    public final String getUpdateFlag() {
        return this.LJI;
    }

    public final String getUrl() {
        return this.LIZJ;
    }

    public final void LIZ() {
        JSONObject jSONObjectInvoke;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Function0<? extends JSONObject> function0 = this.LJIIIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
        if (function0 != null) {
            jSONObjectInvoke = function0.invoke();
        } else {
            jSONObjectInvoke = null;
        }
        this.LJII = jSONObjectInvoke;
        ConcurrentHashMap<String, String> concurrentHashMap = this.LJIIIIZZ;
        if (jSONObjectInvoke == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectInvoke)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        concurrentHashMap.put("resource_perf", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        ECHybridLogger eCHybridLogger = ECHybridLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fillResourceInfo, url: ");
        sb.append(this.LIZJ);
        sb.append(", ResourceInfo: ");
        if (jSONObjectInvoke != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectInvoke);
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        String strRelease = StringBuilderCache.release(sb);
        eCHybridLogger.getClass();
        ECHybridLogger.LIZ(strRelease);
    }

    public final void LIZIZ(Map<String, ? extends Object> map) {
        LIZ();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            ConcurrentHashMap<String, String> concurrentHashMap = this.LJIIIIZZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lynx_timing_");
            sb.append((String) entry.getKey());
            concurrentHashMap.put(StringBuilderCache.release(sb), ECHybridGsonUtilKt.toJSONString(entry.getValue()));
            if (Intrinsics.areEqual(entry.getKey(), "setup_timing")) {
                this.LJ = Long.valueOf(ECHybridGsonUtilKt.toJSONObject(entry.getValue()).optLong("draw_end"));
            }
            if (Intrinsics.areEqual(entry.getKey(), "ssr_render_page_timing")) {
                this.LJFF = Long.valueOf(ECHybridGsonUtilKt.toJSONObject(entry.getValue()).optLong("draw_end_ssr"));
            }
        }
        ECHybridLogger eCHybridLogger = ECHybridLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fillSetUpTimings, url: ");
        sb2.append(this.LIZJ);
        sb2.append(", timings: ");
        sb2.append(ECHybridGsonUtilKt.toJSONString(map));
        String strRelease = StringBuilderCache.release(sb2);
        eCHybridLogger.getClass();
        ECHybridLogger.LIZ(strRelease);
    }

    public final void LIZJ(String str, Map map, Map map2) {
        String jSONString;
        String string;
        Long l;
        LIZ();
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (!Intrinsics.areEqual(entry.getKey(), "update_timings")) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                ConcurrentHashMap<String, String> concurrentHashMap = this.LJIIIIZZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lynx_timing_");
                sb.append((String) entry2.getKey());
                concurrentHashMap.put(StringBuilderCache.release(sb), ECHybridGsonUtilKt.toJSONString(entry2.getValue()));
                if (Intrinsics.areEqual(entry2.getKey(), "setup_timing")) {
                    this.LJ = Long.valueOf(ECHybridGsonUtilKt.toJSONObject(entry2.getValue()).optLong("draw_end"));
                }
            }
        }
        ConcurrentHashMap<String, String> concurrentHashMap2 = this.LJIIIIZZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("lynx_update_timings_");
        sb2.append(str);
        String strRelease = StringBuilderCache.release(sb2);
        String string2 = null;
        if (map2 != null) {
            jSONString = ECHybridGsonUtilKt.toJSONString(map2);
        } else {
            jSONString = null;
        }
        concurrentHashMap2.put(strRelease, jSONString);
        if (map2 != null && (l = (Long) map2.get("draw_end")) != null) {
            this.LJ = Long.valueOf(l.longValue());
        }
        this.LJI = str;
        ECHybridLogger eCHybridLogger = ECHybridLogger.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("fillUpdateTimings, url: ");
        sb3.append(this.LIZJ);
        sb3.append(", setupTimings: ");
        if (map != null) {
            string = map.toString();
        } else {
            string = null;
        }
        sb3.append(string);
        sb3.append(";/n updateTimings: ");
        if (map2 != null) {
            string2 = map2.toString();
        }
        sb3.append(string2);
        String strRelease2 = StringBuilderCache.release(sb3);
        eCHybridLogger.getClass();
        ECHybridLogger.LIZ(strRelease2);
    }
}
