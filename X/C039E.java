package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.039E, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C039E {

    @SerializedName("min_delete_version")
    public final Long LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C039E) && Intrinsics.areEqual(this.LIZ, ((C039E) obj).LIZ);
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
        sb.append("DeleteRecordRequest(minDeleteVersion=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C039E() {
        this(null);
    }

    public C039E(Long l) {
        this.LIZ = l;
    }
}
