package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class ProductLeaderBoardEntryStruct implements Serializable {

    @SerializedName("bg_icon")
    public final ECUrlModel bgIcon;

    @SerializedName("name")
    public final String content;

    @SerializedName("icon")
    public final ECUrlModel icon;
    public boolean isShowProductLeaderBoard = true;

    @SerializedName("rank")
    public final Integer rank;

    @SerializedName("rank_icon")
    public final ECUrlModel rankIcon;

    @SerializedName("rank_id")
    public final String rankId;

    @SerializedName("rank_style")
    public final Integer rankStyle;

    @SerializedName("lynx_schema")
    public final String schema;

    public final ECUrlModel getBgIcon() {
        return this.bgIcon;
    }

    public final String getContent() {
        return this.content;
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final Integer getRank() {
        return this.rank;
    }

    public final ECUrlModel getRankIcon() {
        return this.rankIcon;
    }

    public final String getRankId() {
        return this.rankId;
    }

    public final Integer getRankStyle() {
        return this.rankStyle;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final boolean isShowProductLeaderBoard() {
        return this.isShowProductLeaderBoard;
    }

    public final void setShowProductLeaderBoard(boolean z) {
        this.isShowProductLeaderBoard = z;
    }
}
