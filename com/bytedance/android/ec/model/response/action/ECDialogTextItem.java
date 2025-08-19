package com.bytedance.android.ec.model.response.action;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ECDialogTextItem {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("color")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECDialogTextItem)) {
            return false;
        }
        ECDialogTextItem eCDialogTextItem = (ECDialogTextItem) obj;
        return Intrinsics.areEqual(this.LIZ, eCDialogTextItem.LIZ) && Intrinsics.areEqual(this.LIZIZ, eCDialogTextItem.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECDialogTextItem(text=");
        sb.append(this.LIZ);
        sb.append(", color=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getColor() {
        return this.LIZIZ;
    }

    public final String getText() {
        return this.LIZ;
    }

    public ECDialogTextItem() {
        this(null, null);
    }

    public ECDialogTextItem(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
