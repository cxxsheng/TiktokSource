package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Or, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C369001Or {

    @SerializedName("item_id")
    public final Long LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C369001Or) && Intrinsics.areEqual(this.LIZ, ((C369001Or) obj).LIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeleteCoverOptimizationBody(itemId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C369001Or() {
        this(null);
    }

    public C369001Or(Long l) {
        this.LIZ = l;
    }
}
