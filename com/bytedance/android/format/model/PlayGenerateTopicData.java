package com.bytedance.android.format.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes.dex */
public final class PlayGenerateTopicData {

    @SerializedName("analyze_data_list")
    public List<AnalyzeData> analyzeDataList;

    public final List<AnalyzeData> getAnalyzeDataList() {
        return this.analyzeDataList;
    }

    public final void setAnalyzeDataList(List<AnalyzeData> list) {
        this.analyzeDataList = list;
    }
}
