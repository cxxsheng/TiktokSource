package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UY6, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UY6 {

    @SerializedName("should_skip_if_not_match")
    public C0UY5 LIZ;

    @SerializedName("should_discard_if_not_match")
    public C0UY5 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UY6)) {
            return false;
        }
        C0UY6 c0uy6 = (C0UY6) obj;
        return Intrinsics.areEqual(this.LIZ, c0uy6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uy6.LIZIZ);
    }

    public final int hashCode() {
        C0UY5 c0uy5 = this.LIZ;
        int iHashCode = (c0uy5 == null ? 0 : c0uy5.hashCode()) * 31;
        C0UY5 c0uy52 = this.LIZIZ;
        return iHashCode + (c0uy52 != null ? c0uy52.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AtomicTaskRunCheckConfig(shouldSkipIfNotMet=");
        sb.append(this.LIZ);
        sb.append(", shouldDiscardIfNotMet=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0UY5 LIZ() {
        return this.LIZIZ;
    }

    public final C0UY5 LIZIZ() {
        return this.LIZ;
    }

    public C0UY6() {
        this(null, null);
    }

    public C0UY6(C0UY5 c0uy5, C0UY5 c0uy52) {
        this.LIZ = c0uy5;
        this.LIZIZ = c0uy52;
    }
}
