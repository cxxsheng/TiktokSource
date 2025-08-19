package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class AuthorReputationDTO implements Serializable {

    @SerializedName("level")
    public final Integer level;

    @SerializedName("percent")
    public final String percent;

    @SerializedName("sales")
    public final String sales;

    @SerializedName("sales_text")
    public final List<String> salesText;

    @SerializedName("score")
    public final Double score;

    @SerializedName("score_normal_text")
    public final String scoreNormalText;

    @SerializedName("text")
    public final String text;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final Integer getLevel() {
        return this.level;
    }

    public final String getPercent() {
        return this.percent;
    }

    public final String getSales() {
        return this.sales;
    }

    public final List<String> getSalesText() {
        return this.salesText;
    }

    public final Double getScore() {
        return this.score;
    }

    public final String getScoreNormalText() {
        return this.scoreNormalText;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }
}
