package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BlankObject implements Serializable {

    @SerializedName("width")
    public final Integer width;

    public final BlankObject copy(Integer num) {
        return new BlankObject(num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BlankObject) && Intrinsics.areEqual(this.width, ((BlankObject) obj).width);
    }

    public int hashCode() {
        Integer num = this.width;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlankObject(width=");
        sb.append(this.width);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getWidth() {
        return this.width;
    }

    public BlankObject() {
        this(null);
    }

    public BlankObject(Integer num) {
        this.width = num;
    }
}
