package com.bytedance.android.ec.model.response.action;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ECDialogButton {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("action")
    public final ECDialogAction LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECDialogButton)) {
            return false;
        }
        ECDialogButton eCDialogButton = (ECDialogButton) obj;
        return Intrinsics.areEqual(this.LIZ, eCDialogButton.LIZ) && Intrinsics.areEqual(this.LIZIZ, eCDialogButton.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ECDialogAction eCDialogAction = this.LIZIZ;
        return iHashCode + (eCDialogAction != null ? eCDialogAction.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECDialogButton(text=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECDialogAction getAction() {
        return this.LIZIZ;
    }

    public final String getText() {
        return this.LIZ;
    }

    public ECDialogButton() {
        this(null, null);
    }

    public ECDialogButton(String str, ECDialogAction eCDialogAction) {
        this.LIZ = str;
        this.LIZIZ = eCDialogAction;
    }
}
