package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class ProfileTextPieceString {

    @SerializedName("format")
    public ProfileTextFormat format;

    @SerializedName("string_value")
    public String value;

    public ProfileTextFormat getFormat() {
        return this.format;
    }

    public String getValue() {
        return this.value;
    }

    public void setFormat(ProfileTextFormat profileTextFormat) {
        this.format = profileTextFormat;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
