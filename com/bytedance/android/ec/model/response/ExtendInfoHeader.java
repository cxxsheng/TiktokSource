package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ExtendInfoHeader implements Serializable {

    @SerializedName("name_header")
    public final String name;

    @SerializedName("value_header")
    public final String value;

    public final String getName() {
        return this.name;
    }

    public final String getValue() {
        return this.value;
    }
}
