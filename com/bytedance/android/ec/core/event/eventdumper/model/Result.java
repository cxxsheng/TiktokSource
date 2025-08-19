package com.bytedance.android.ec.core.event.eventdumper.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class Result implements Serializable {

    @SerializedName("isSuccess")
    public boolean isSuccess;

    @SerializedName("msg")
    public final String msg;

    public final Result copy(boolean z, String str) {
        return new Result(z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Result)) {
            return false;
        }
        Result result = (Result) obj;
        return this.isSuccess == result.isSuccess && Intrinsics.areEqual(this.msg, result.msg);
    }

    public int hashCode() {
        int i = (this.isSuccess ? 1231 : 1237) * 31;
        String str = this.msg;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Result(isSuccess=");
        sb.append(this.isSuccess);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getMsg() {
        return this.msg;
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public Result() {
        this(false, null);
    }

    public final void setSuccess(boolean z) {
        this.isSuccess = z;
    }

    public Result(boolean z, String str) {
        this.isSuccess = z;
        this.msg = str;
    }
}
