package com.bytedance.android.ec.model.response.action;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECJumpAction {

    @SerializedName("append_params_type")
    public final int LIZ;

    @SerializedName("url")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECJumpAction)) {
            return false;
        }
        ECJumpAction eCJumpAction = (ECJumpAction) obj;
        return this.LIZ == eCJumpAction.LIZ && Intrinsics.areEqual(this.LIZIZ, eCJumpAction.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECJumpAction(appendParamsType=");
        sb.append(this.LIZ);
        sb.append(", jumpUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAppendParamsType() {
        return this.LIZ;
    }

    public final String getJumpUrl() {
        return this.LIZIZ;
    }

    public ECJumpAction() {
        this(0, null);
    }

    public final void LIZ(String str) {
        this.LIZIZ = str;
    }

    public ECJumpAction(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
