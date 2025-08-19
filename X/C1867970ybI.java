package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ybI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1867970ybI {

    @SerializedName("IsDisputed")
    public final boolean LIZ;

    @SerializedName("Location")
    public final C1867950ybG LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1867970ybI)) {
            return false;
        }
        C1867970ybI c1867970ybI = (C1867970ybI) obj;
        return this.LIZ == c1867970ybI.LIZ && Intrinsics.areEqual(this.LIZIZ, c1867970ybI.LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        C1867950ybG c1867950ybG = this.LIZIZ;
        return i + (c1867950ybG == null ? 0 : c1867950ybG.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Result(IsDisputed=");
        sb.append(this.LIZ);
        sb.append(", Location=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1867950ybG LIZ() {
        return this.LIZIZ;
    }

    public C1867970ybI(boolean z, C1867950ybG c1867950ybG) {
        this.LIZ = z;
        this.LIZIZ = c1867950ybG;
    }
}
