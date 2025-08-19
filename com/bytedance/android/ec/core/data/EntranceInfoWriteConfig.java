package com.bytedance.android.ec.core.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class EntranceInfoWriteConfig implements Serializable {

    @SerializedName("check_keys")
    public Set<String> checkKeysList;

    @SerializedName("enable")
    public final Boolean enable;

    @SerializedName("force_rule")
    public final ParamsForceRule forceRuleList;

    @SerializedName("pass_filtered")
    public final List<String> passFiltered;

    @SerializedName("rule_list")
    public HashMap<String, Map<String, ParamsWriteConfig>> ruleList;

    public final EntranceInfoWriteConfig copy(HashMap<String, Map<String, ParamsWriteConfig>> map, Set<String> set, Boolean bool, List<String> list, ParamsForceRule paramsForceRule) {
        return new EntranceInfoWriteConfig(map, set, bool, list, paramsForceRule);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntranceInfoWriteConfig)) {
            return false;
        }
        EntranceInfoWriteConfig entranceInfoWriteConfig = (EntranceInfoWriteConfig) obj;
        return Intrinsics.areEqual(this.ruleList, entranceInfoWriteConfig.ruleList) && Intrinsics.areEqual(this.checkKeysList, entranceInfoWriteConfig.checkKeysList) && Intrinsics.areEqual(this.enable, entranceInfoWriteConfig.enable) && Intrinsics.areEqual(this.passFiltered, entranceInfoWriteConfig.passFiltered) && Intrinsics.areEqual(this.forceRuleList, entranceInfoWriteConfig.forceRuleList);
    }

    public int hashCode() {
        HashMap<String, Map<String, ParamsWriteConfig>> map = this.ruleList;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Set<String> set = this.checkKeysList;
        int iHashCode2 = (iHashCode + (set == null ? 0 : set.hashCode())) * 31;
        Boolean bool = this.enable;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<String> list = this.passFiltered;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        ParamsForceRule paramsForceRule = this.forceRuleList;
        return iHashCode4 + (paramsForceRule != null ? paramsForceRule.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EntranceInfoWriteConfig(ruleList=");
        sb.append(this.ruleList);
        sb.append(", checkKeysList=");
        sb.append(this.checkKeysList);
        sb.append(", enable=");
        sb.append(this.enable);
        sb.append(", passFiltered=");
        sb.append(this.passFiltered);
        sb.append(", forceRuleList=");
        sb.append(this.forceRuleList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Set<String> getCheckKeysList() {
        return this.checkKeysList;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final ParamsForceRule getForceRuleList() {
        return this.forceRuleList;
    }

    public final List<String> getPassFiltered() {
        return this.passFiltered;
    }

    public final HashMap<String, Map<String, ParamsWriteConfig>> getRuleList() {
        return this.ruleList;
    }

    public EntranceInfoWriteConfig() {
        this(null, null, Boolean.FALSE, null, null);
    }

    public final void setCheckKeysList(Set<String> set) {
        this.checkKeysList = set;
    }

    public final void setRuleList(HashMap<String, Map<String, ParamsWriteConfig>> map) {
        this.ruleList = map;
    }

    public EntranceInfoWriteConfig(HashMap<String, Map<String, ParamsWriteConfig>> map, Set<String> set, Boolean bool, List<String> list, ParamsForceRule paramsForceRule) {
        this.ruleList = map;
        this.checkKeysList = set;
        this.enable = bool;
        this.passFiltered = list;
        this.forceRuleList = paramsForceRule;
    }
}
