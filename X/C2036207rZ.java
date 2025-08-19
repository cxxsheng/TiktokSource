package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07rZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2036207rZ {

    @SerializedName("max_expose_times")
    public final Integer LIZ;

    @SerializedName("minimal_expose_interval")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2036207rZ)) {
            return false;
        }
        C2036207rZ c2036207rZ = (C2036207rZ) obj;
        return Intrinsics.areEqual(this.LIZ, c2036207rZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2036207rZ.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExitConfig(maxExposeTime=");
        sb.append(this.LIZ);
        sb.append(", minExposeInterval=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C2036207rZ() {
        this(3, 120);
    }

    public C2036207rZ(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
