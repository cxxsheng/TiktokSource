package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class ReplyData implements Serializable {

    @SerializedName("show_reply")
    public boolean showReply;

    @SerializedName("count")
    public Long count = 0L;

    @SerializedName("can_reply")
    public boolean canReply = true;

    public final boolean getCanReply() {
        return this.canReply;
    }

    public final Long getCount() {
        return this.count;
    }

    public final boolean getShowReply() {
        return this.showReply;
    }

    public final void setCanReply(boolean z) {
        this.canReply = z;
    }

    public final void setCount(Long l) {
        this.count = l;
    }

    public final void setShowReply(boolean z) {
        this.showReply = z;
    }
}
