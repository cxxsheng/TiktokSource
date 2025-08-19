package com.bytedance.android.ec.core.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ParamsWriteConfig implements Serializable {

    @SerializedName("action")
    public final Integer action;

    @SerializedName("optional")
    public final Boolean optional;

    public final ParamsWriteConfig copy(Integer num, Boolean bool) {
        return new ParamsWriteConfig(num, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParamsWriteConfig)) {
            return false;
        }
        ParamsWriteConfig paramsWriteConfig = (ParamsWriteConfig) obj;
        return Intrinsics.areEqual(this.action, paramsWriteConfig.action) && Intrinsics.areEqual(this.optional, paramsWriteConfig.optional);
    }

    public int hashCode() {
        Integer num = this.action;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.optional;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParamsWriteConfig(action=");
        sb.append(this.action);
        sb.append(", optional=");
        sb.append(this.optional);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getAction() {
        return this.action;
    }

    public final Boolean getOptional() {
        return this.optional;
    }

    public ParamsWriteConfig() {
        this(0, Boolean.FALSE);
    }

    public ParamsWriteConfig(Integer num, Boolean bool) {
        this.action = num;
        this.optional = bool;
    }
}
