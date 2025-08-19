package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public class AuthorReputation {

    @SerializedName("level")
    public int level;

    @SerializedName("percent")
    public String percent;

    @SerializedName("recommend_count")
    public String recommendCount;

    @SerializedName("sales")
    public String sales;

    @SerializedName("score")
    public double score;

    @SerializedName("text")
    public String text;

    public int getLevel() {
        return this.level;
    }

    public String getPercent() {
        return this.percent;
    }

    public String getRecommendCount() {
        return this.recommendCount;
    }

    public String getSales() {
        return this.sales;
    }

    public double getScore() {
        return this.score;
    }

    public String getText() {
        return this.text;
    }
}
