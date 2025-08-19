package com.bytedance.android.ec.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class TextPattern implements Serializable {

    @SerializedName("height")
    public final int height;

    @SerializedName("inner_padding")
    public final int innerPadding;

    @SerializedName("text_size")
    public final int textSize;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.height), Integer.valueOf(this.textSize), Integer.valueOf(this.innerPadding)};
    }

    public final TextPattern copy(int i, int i2, int i3) {
        return new TextPattern(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextPattern) {
            return CheckNpe.checkEqual(((TextPattern) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TextPattern:%s,%s,%s", LIZ());
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getInnerPadding() {
        return this.innerPadding;
    }

    public final int getTextSize() {
        return this.textSize;
    }

    public TextPattern() {
        this(16, 10, 4);
    }

    public TextPattern(int i, int i2, int i3) {
        this.height = i;
        this.textSize = i2;
        this.innerPadding = i3;
    }
}
