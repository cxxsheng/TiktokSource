package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eh1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102720eh1 {

    @SerializedName("coin_stop")
    public final Boolean LIZ;

    @SerializedName("need_retry")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1102720eh1)) {
            return false;
        }
        C1102720eh1 c1102720eh1 = (C1102720eh1) obj;
        return Intrinsics.areEqual(this.LIZ, c1102720eh1.LIZ) && this.LIZIZ == c1102720eh1.LIZIZ;
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        return ((bool == null ? 0 : bool.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Extra(coinStop=");
        sb.append(this.LIZ);
        sb.append(", needRetry=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C1102720eh1(Boolean bool, boolean z) {
        this.LIZ = bool;
        this.LIZIZ = z;
    }
}
