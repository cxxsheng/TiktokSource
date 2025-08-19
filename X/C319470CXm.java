package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319470CXm {

    @SerializedName("fans_count_limit")
    public final Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C319470CXm) && Intrinsics.areEqual(this.LIZ, ((C319470CXm) obj).LIZ);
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
        sb.append("Config(fansCountLimit=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C319470CXm() {
        this(null);
    }

    public C319470CXm(Integer num) {
        this.LIZ = num;
    }
}
