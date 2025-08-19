package com.bytedance.android.ec.model.response.action;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ECOrderAction {

    @SerializedName("url")
    public String LIZ;

    @SerializedName("type")
    public int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECOrderAction)) {
            return false;
        }
        ECOrderAction eCOrderAction = (ECOrderAction) obj;
        return Intrinsics.areEqual(this.LIZ, eCOrderAction.LIZ) && this.LIZIZ == eCOrderAction.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECOrderAction(jumpUrl=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getJumpUrl() {
        return this.LIZ;
    }

    public final int getType() {
        return this.LIZIZ;
    }

    public ECOrderAction() {
        this(null, 0);
    }

    public ECOrderAction(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
