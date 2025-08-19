package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECFloatWindowColumnLayout implements Serializable {

    @SerializedName("left_margin")
    public int leftMargin = 8;

    @SerializedName("center_margin")
    public int centerMargin = 6;

    @SerializedName("right_margin")
    public int rightMargin = 8;

    public final int getCenterMargin() {
        return this.centerMargin;
    }

    public final int getLeftMargin() {
        return this.leftMargin;
    }

    public final int getRightMargin() {
        return this.rightMargin;
    }

    public final void setCenterMargin(int i) {
        this.centerMargin = i;
    }

    public final void setLeftMargin(int i) {
        this.leftMargin = i;
    }

    public final void setRightMargin(int i) {
        this.rightMargin = i;
    }
}
