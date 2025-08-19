package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NZd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C600180NZd {

    @SerializedName("level")
    public final Integer LIZ;

    @SerializedName("join_status")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C600180NZd)) {
            return false;
        }
        C600180NZd c600180NZd = (C600180NZd) obj;
        return Intrinsics.areEqual(this.LIZ, c600180NZd.LIZ) && this.LIZIZ == c600180NZd.LIZIZ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        return ((num == null ? 0 : num.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserData(level=");
        sb.append(this.LIZ);
        sb.append(", joinStatus=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C600180NZd() {
        this(null, false);
    }

    public C600180NZd(Integer num, boolean z) {
        this.LIZ = num;
        this.LIZIZ = z;
    }
}
