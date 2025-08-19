package com.bytedance.android.ec.core.monitor.param;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ParamReportConfigSetting implements Serializable {

    @SerializedName("default_sample")
    public final Float defaultSample;

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("enable_schema_diff")
    public final boolean enableSchemaDiff;

    @SerializedName("filter_keys")
    public final List<String> filterKeys;

    @SerializedName("sample_config_map")
    public final Map<String, Map<String, Float>> sampleConfigMap;

    @SerializedName("trade_btm_list")
    public final List<String> tradeBtmList;

    public final ParamReportConfigSetting copy(boolean z, boolean z2, Float f, Map<String, ? extends Map<String, Float>> map, List<String> list, List<String> list2) {
        return new ParamReportConfigSetting(z, z2, f, map, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParamReportConfigSetting)) {
            return false;
        }
        ParamReportConfigSetting paramReportConfigSetting = (ParamReportConfigSetting) obj;
        return this.enable == paramReportConfigSetting.enable && this.enableSchemaDiff == paramReportConfigSetting.enableSchemaDiff && Intrinsics.areEqual((Object) this.defaultSample, (Object) paramReportConfigSetting.defaultSample) && Intrinsics.areEqual(this.sampleConfigMap, paramReportConfigSetting.sampleConfigMap) && Intrinsics.areEqual(this.tradeBtmList, paramReportConfigSetting.tradeBtmList) && Intrinsics.areEqual(this.filterKeys, paramReportConfigSetting.filterKeys);
    }

    public int hashCode() {
        int i = (((this.enable ? 1231 : 1237) * 31) + (this.enableSchemaDiff ? 1231 : 1237)) * 31;
        Float f = this.defaultSample;
        int iHashCode = (i + (f == null ? 0 : f.hashCode())) * 31;
        Map<String, Map<String, Float>> map = this.sampleConfigMap;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        List<String> list = this.tradeBtmList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.filterKeys;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParamReportConfigSetting(enable=");
        sb.append(this.enable);
        sb.append(", enableSchemaDiff=");
        sb.append(this.enableSchemaDiff);
        sb.append(", defaultSample=");
        sb.append(this.defaultSample);
        sb.append(", sampleConfigMap=");
        sb.append(this.sampleConfigMap);
        sb.append(", tradeBtmList=");
        sb.append(this.tradeBtmList);
        sb.append(", filterKeys=");
        sb.append(this.filterKeys);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float getDefaultSample() {
        return this.defaultSample;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableSchemaDiff() {
        return this.enableSchemaDiff;
    }

    public final List<String> getFilterKeys() {
        return this.filterKeys;
    }

    public final Map<String, Map<String, Float>> getSampleConfigMap() {
        return this.sampleConfigMap;
    }

    public final List<String> getTradeBtmList() {
        return this.tradeBtmList;
    }

    public ParamReportConfigSetting() {
        this(true, true, Float.valueOf(1.0f), null, null, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"track_client", "track_client_entrance_info", "client_native_params_event_additions"}));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ParamReportConfigSetting(boolean z, boolean z2, Float f, Map<String, ? extends Map<String, Float>> map, List<String> list, List<String> list2) {
        this.enable = z;
        this.enableSchemaDiff = z2;
        this.defaultSample = f;
        this.sampleConfigMap = map;
        this.tradeBtmList = list;
        this.filterKeys = list2;
    }
}
