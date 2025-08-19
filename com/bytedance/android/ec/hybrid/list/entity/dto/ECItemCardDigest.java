package com.bytedance.android.ec.hybrid.list.entity.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECItemCardDigest implements Serializable {

    @SerializedName("author_id")
    public final String authorId;

    @SerializedName("feed_type")
    public final Integer feedType;

    @SerializedName("room_id")
    public final String roomId;

    public final String getAuthorId() {
        return this.authorId;
    }

    public final Integer getFeedType() {
        return this.feedType;
    }

    public final String getRoomId() {
        return this.roomId;
    }
}
