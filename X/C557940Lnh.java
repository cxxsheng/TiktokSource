package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lnh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C557940Lnh {

    @SerializedName("delay_duration")
    public final Long LIZ;

    @SerializedName("data_dependency")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C557940Lnh)) {
            return false;
        }
        C557940Lnh c557940Lnh = (C557940Lnh) obj;
        return Intrinsics.areEqual(this.LIZ, c557940Lnh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c557940Lnh.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchemaJumpConfig(delay=");
        sb.append(this.LIZ);
        sb.append(", relayOnData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C557940Lnh() {
        this(500L, null);
    }

    public C557940Lnh(Long l, String str) {
        this.LIZ = l;
        this.LIZIZ = str;
    }
}
