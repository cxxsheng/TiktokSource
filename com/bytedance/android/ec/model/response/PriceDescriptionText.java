package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes7.dex */
public final class PriceDescriptionText {

    @SerializedName("text")
    public String LIZ;

    @SerializedName("color")
    public String LIZIZ;

    @SerializedName("bold")
    public boolean LIZJ;

    @SerializedName("show_strike_through")
    public Boolean LIZLLL;

    public final String LIZ() {
        return this.LIZ;
    }

    public final boolean getBold() {
        return this.LIZJ;
    }

    public final String getColor() {
        return this.LIZIZ;
    }

    public final void LIZIZ(String str) {
        this.LIZ = str;
    }
}
