package com.bytedance.android.ec.model.response;

import X.C0NCE;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECJumpDestination implements Serializable {
    public static final C0NCE Companion = new Object() { // from class: X.0NCE
    };

    @SerializedName("blank")
    public int blank;

    @SerializedName("button")
    public int button;

    @SerializedName("skip_check")
    public boolean skipCheck;

    public final int getBlank() {
        return this.blank;
    }

    public final int getButton() {
        return this.button;
    }

    public final boolean getSkipCheck() {
        return this.skipCheck;
    }

    public final void setBlank(int i) {
        this.blank = i;
    }

    public final void setButton(int i) {
        this.button = i;
    }

    public final void setSkipCheck(boolean z) {
        this.skipCheck = z;
    }
}
