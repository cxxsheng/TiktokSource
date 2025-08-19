package com.bytedance.android.ec.core.utils;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class CarModelSelectInfo implements Serializable {

    @SerializedName("id")
    public String id;

    @SerializedName("model")
    public String model;

    public final String getId() {
        return this.id;
    }

    public final String getModel() {
        return this.model;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setModel(String str) {
        this.model = str;
    }
}
