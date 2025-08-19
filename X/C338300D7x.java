package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D7x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338300D7x {

    @SerializedName("cursor")
    public final Integer LIZ;

    @SerializedName("more")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C338300D7x)) {
            return false;
        }
        C338300D7x c338300D7x = (C338300D7x) obj;
        return Intrinsics.areEqual(this.LIZ, c338300D7x.LIZ) && this.LIZIZ == c338300D7x.LIZIZ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        return ((num == null ? 0 : num.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Page(cursor=");
        sb.append(this.LIZ);
        sb.append(", more=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C338300D7x() {
        this(null, false);
    }

    public C338300D7x(Integer num, boolean z) {
        this.LIZ = num;
        this.LIZIZ = z;
    }
}
