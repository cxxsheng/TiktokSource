package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class ExtendInfoTable implements Serializable {

    @SerializedName("header")
    public final ExtendInfoHeader header;

    @SerializedName("rows")
    public final List<ExtendInfoRow> rows;

    public final ExtendInfoHeader getHeader() {
        return this.header;
    }

    public final List<ExtendInfoRow> getRows() {
        return this.rows;
    }
}
