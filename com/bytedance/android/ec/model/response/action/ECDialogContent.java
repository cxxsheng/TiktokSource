package com.bytedance.android.ec.model.response.action;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ECDialogContent {

    @SerializedName("text")
    public final List<ECDialogTextItem> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ECDialogContent) && Intrinsics.areEqual(this.LIZ, ((ECDialogContent) obj).LIZ);
    }

    public final int hashCode() {
        List<ECDialogTextItem> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECDialogContent(textContent=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ECDialogTextItem> getTextContent() {
        return this.LIZ;
    }

    public ECDialogContent() {
        this(null);
    }

    public ECDialogContent(List<ECDialogTextItem> list) {
        this.LIZ = list;
    }
}
