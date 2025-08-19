package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes38.dex */
public final class CommentHighlight {

    @SerializedName("location")
    public final int LIZ;

    @SerializedName("length")
    public final int LIZIZ;

    public final int getLength() {
        return this.LIZIZ;
    }

    public final int getLocation() {
        return this.LIZ;
    }

    public CommentHighlight() {
        this(-1, -1);
    }

    public CommentHighlight(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
