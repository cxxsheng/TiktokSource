package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Description implements Serializable {

    @SerializedName("color")
    public final String color;

    @SerializedName("text")
    public final String text;

    public final Description copy(String str, String str2) {
        return new Description(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Description)) {
            return false;
        }
        Description description = (Description) obj;
        return Intrinsics.areEqual(this.text, description.text) && Intrinsics.areEqual(this.color, description.color);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.color;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Description(text=");
        sb.append(this.text);
        sb.append(", color=");
        sb.append(this.color);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getColor() {
        return this.color;
    }

    public final String getText() {
        return this.text;
    }

    public Description() {
        this(null, null);
    }

    public Description(String str, String str2) {
        this.text = str;
        this.color = str2;
    }
}
