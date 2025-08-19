package com.bytedance.android.ec.core.monitor;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PdpMonitorSetting implements Serializable {

    @SerializedName("alog_switch")
    public final boolean aLogSwitch;

    @SerializedName("action_alog_block_list")
    public final List<String> actionALogBlockList;

    @SerializedName("apt_action_monitor_id_list")
    public final List<String> aptActionMonitorIdList;

    @SerializedName("apt_btm_white_list")
    public final List<String> aptBtmWhiteList;

    @SerializedName("apt_invalid_time")
    public final Integer invalidMinute;

    @SerializedName("sample_config_map")
    public final Map<String, Integer> sampleConfigMap;

    @SerializedName("upload_sample")
    public final Float uploadSample;

    @SerializedName("upload_switch")
    public final boolean uploadSwitch;

    public final PdpMonitorSetting copy(List<String> list, boolean z, boolean z2, Integer num, Float f, List<String> list2, List<String> list3, Map<String, Integer> map) {
        return new PdpMonitorSetting(list, z, z2, num, f, list2, list3, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PdpMonitorSetting)) {
            return false;
        }
        PdpMonitorSetting pdpMonitorSetting = (PdpMonitorSetting) obj;
        return Intrinsics.areEqual(this.actionALogBlockList, pdpMonitorSetting.actionALogBlockList) && this.aLogSwitch == pdpMonitorSetting.aLogSwitch && this.uploadSwitch == pdpMonitorSetting.uploadSwitch && Intrinsics.areEqual(this.invalidMinute, pdpMonitorSetting.invalidMinute) && Intrinsics.areEqual((Object) this.uploadSample, (Object) pdpMonitorSetting.uploadSample) && Intrinsics.areEqual(this.aptActionMonitorIdList, pdpMonitorSetting.aptActionMonitorIdList) && Intrinsics.areEqual(this.aptBtmWhiteList, pdpMonitorSetting.aptBtmWhiteList) && Intrinsics.areEqual(this.sampleConfigMap, pdpMonitorSetting.sampleConfigMap);
    }

    public int hashCode() {
        List<String> list = this.actionALogBlockList;
        int iHashCode = (((((list == null ? 0 : list.hashCode()) * 31) + (this.aLogSwitch ? 1231 : 1237)) * 31) + (this.uploadSwitch ? 1231 : 1237)) * 31;
        Integer num = this.invalidMinute;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.uploadSample;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        List<String> list2 = this.aptActionMonitorIdList;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.aptBtmWhiteList;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Map<String, Integer> map = this.sampleConfigMap;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PdpMonitorSetting(actionALogBlockList=");
        sb.append(this.actionALogBlockList);
        sb.append(", aLogSwitch=");
        sb.append(this.aLogSwitch);
        sb.append(", uploadSwitch=");
        sb.append(this.uploadSwitch);
        sb.append(", invalidMinute=");
        sb.append(this.invalidMinute);
        sb.append(", uploadSample=");
        sb.append(this.uploadSample);
        sb.append(", aptActionMonitorIdList=");
        sb.append(this.aptActionMonitorIdList);
        sb.append(", aptBtmWhiteList=");
        sb.append(this.aptBtmWhiteList);
        sb.append(", sampleConfigMap=");
        sb.append(this.sampleConfigMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getALogSwitch() {
        return this.aLogSwitch;
    }

    public final List<String> getActionALogBlockList() {
        return this.actionALogBlockList;
    }

    public final List<String> getAptActionMonitorIdList() {
        return this.aptActionMonitorIdList;
    }

    public final List<String> getAptBtmWhiteList() {
        return this.aptBtmWhiteList;
    }

    public final Integer getInvalidMinute() {
        return this.invalidMinute;
    }

    public final Map<String, Integer> getSampleConfigMap() {
        return this.sampleConfigMap;
    }

    public final Float getUploadSample() {
        return this.uploadSample;
    }

    public final boolean getUploadSwitch() {
        return this.uploadSwitch;
    }

    public PdpMonitorSetting() {
        this(null, false, false, null, Float.valueOf(0.0f), null, null, null);
    }

    public PdpMonitorSetting(List<String> list, boolean z, boolean z2, Integer num, Float f, List<String> list2, List<String> list3, Map<String, Integer> map) {
        this.actionALogBlockList = list;
        this.aLogSwitch = z;
        this.uploadSwitch = z2;
        this.invalidMinute = num;
        this.uploadSample = f;
        this.aptActionMonitorIdList = list2;
        this.aptBtmWhiteList = list3;
        this.sampleConfigMap = map;
    }
}
