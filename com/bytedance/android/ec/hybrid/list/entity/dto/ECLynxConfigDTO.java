package com.bytedance.android.ec.hybrid.list.entity.dto;

import X.C589130Mwu;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class ECLynxConfigDTO implements Serializable {
    public static final C589130Mwu Companion = new Object() { // from class: X.0Mwu
    };

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final HashMap<String, String> extra;

    @SerializedName("fixed_height")
    public double fixedHeight;

    @SerializedName("form_modifiable")
    public boolean formModifiable;

    @SerializedName("lynx_schema")
    public String lynxSchema;

    @SerializedName("predict_height")
    public double predictHeight;

    public final HashMap<String, String> getExtra() {
        return this.extra;
    }

    public final double getFixedHeight() {
        return this.fixedHeight;
    }

    public final boolean getFormModifiable() {
        return this.formModifiable;
    }

    public final String getLynxSchema() {
        return this.lynxSchema;
    }

    public final double getPredictHeight() {
        return this.predictHeight;
    }

    public final void setFixedHeight(double d) {
        this.fixedHeight = d;
    }

    public final void setFormModifiable(boolean z) {
        this.formModifiable = z;
    }

    public final void setLynxSchema(String str) {
        this.lynxSchema = str;
    }

    public final void setPredictHeight(double d) {
        this.predictHeight = d;
    }
}
