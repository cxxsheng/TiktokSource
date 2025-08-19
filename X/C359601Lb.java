package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Lb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C359601Lb {

    @SerializedName("id")
    public final Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C359601Lb) && Intrinsics.areEqual(this.LIZ, ((C359601Lb) obj).LIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlockWordAddResponse(id=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C359601Lb(Integer num) {
        this.LIZ = num;
    }
}
