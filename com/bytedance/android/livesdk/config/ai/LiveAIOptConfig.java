package com.bytedance.android.livesdk.config.ai;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: classes16.dex */
public final class LiveAIOptConfig {

    @SerializedName("business_to_features_map")
    public Map<String, ? extends List<String>> businessToFeaturesMap;

    @SerializedName("business_to_portraits_map")
    public Map<String, ? extends List<String>> businessToPortraitsMap;

    @SerializedName("insert_feature_map_enable")
    public boolean insertFeatureMapEnable;

    public final Map<String, List<String>> getBusinessToFeaturesMap() {
        return this.businessToFeaturesMap;
    }

    public final Map<String, List<String>> getBusinessToPortraitsMap() {
        return this.businessToPortraitsMap;
    }

    public final boolean getInsertFeatureMapEnable() {
        return this.insertFeatureMapEnable;
    }

    public final void setBusinessToFeaturesMap(Map<String, ? extends List<String>> map) {
        this.businessToFeaturesMap = map;
    }

    public final void setBusinessToPortraitsMap(Map<String, ? extends List<String>> map) {
        this.businessToPortraitsMap = map;
    }

    public final void setInsertFeatureMapEnable(boolean z) {
        this.insertFeatureMapEnable = z;
    }
}
