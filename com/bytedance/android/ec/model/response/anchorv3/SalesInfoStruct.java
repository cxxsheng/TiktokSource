package com.bytedance.android.ec.model.response.anchorv3;

import X.C341490DKe;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class SalesInfoStruct implements Serializable {
    public static final C341490DKe Companion = new Object() { // from class: X.0DKe
    };

    @SerializedName("text")
    public final String text;

    @SerializedName("type")
    public final Integer type;

    public final String getText() {
        return this.text;
    }

    public final Integer getType() {
        return this.type;
    }
}
