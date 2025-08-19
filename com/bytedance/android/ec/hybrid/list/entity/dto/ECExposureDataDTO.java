package com.bytedance.android.ec.hybrid.list.entity.dto;

import X.C588960Mwd;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ECExposureDataDTO implements Serializable {
    public static final C588960Mwd Companion = new Object() { // from class: X.0Mwd
    };

    @SerializedName("bst_rule_key")
    public String bstRuleKey;

    @SerializedName("event_name")
    public String eventName;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, Object> extra;

    @SerializedName("merge_real_common")
    public Boolean mergeRealCommon;

    @SerializedName("params")
    public Map<String, Object> params;

    @SerializedName("params_from_client")
    public List<ECParamsFromClientDTO> paramsFromClient;

    @SerializedName("params_same_as")
    public String paramsSameAs;

    public final String getBstRuleKey() {
        return this.bstRuleKey;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public final Boolean getMergeRealCommon() {
        return this.mergeRealCommon;
    }

    public final Map<String, Object> getParams() {
        return this.params;
    }

    public final List<ECParamsFromClientDTO> getParamsFromClient() {
        return this.paramsFromClient;
    }

    public final String getParamsSameAs() {
        return this.paramsSameAs;
    }

    public final void setBstRuleKey(String str) {
        this.bstRuleKey = str;
    }

    public final void setEventName(String str) {
        this.eventName = str;
    }

    public final void setExtra(Map<String, Object> map) {
        this.extra = map;
    }

    public final void setMergeRealCommon(Boolean bool) {
        this.mergeRealCommon = bool;
    }

    public final void setParams(Map<String, Object> map) {
        this.params = map;
    }

    public final void setParamsFromClient(List<ECParamsFromClientDTO> list) {
        this.paramsFromClient = list;
    }

    public final void setParamsSameAs(String str) {
        this.paramsSameAs = str;
    }
}
