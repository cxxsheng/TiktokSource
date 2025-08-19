package com.bytedance.android.ec.core.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ParamsForceRule implements Serializable {

    @SerializedName("force_string")
    public final List<String> forceString;

    @SerializedName("remove_if_empty")
    public final List<String> removeIfEmpty;

    public final ParamsForceRule copy(List<String> list, List<String> list2) {
        return new ParamsForceRule(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParamsForceRule)) {
            return false;
        }
        ParamsForceRule paramsForceRule = (ParamsForceRule) obj;
        return Intrinsics.areEqual(this.removeIfEmpty, paramsForceRule.removeIfEmpty) && Intrinsics.areEqual(this.forceString, paramsForceRule.forceString);
    }

    public int hashCode() {
        List<String> list = this.removeIfEmpty;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.forceString;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParamsForceRule(removeIfEmpty=");
        sb.append(this.removeIfEmpty);
        sb.append(", forceString=");
        sb.append(this.forceString);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getForceString() {
        return this.forceString;
    }

    public final List<String> getRemoveIfEmpty() {
        return this.removeIfEmpty;
    }

    public ParamsForceRule() {
        this(null, null);
    }

    public ParamsForceRule(List<String> list, List<String> list2) {
        this.removeIfEmpty = list;
        this.forceString = list2;
    }
}
