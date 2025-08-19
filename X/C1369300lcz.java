package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lcz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369300lcz {
    public final C1369280lcx LIZ;
    public final C1369280lcx LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1369300lcz)) {
            return false;
        }
        C1369300lcz c1369300lcz = (C1369300lcz) obj;
        return Intrinsics.areEqual(this.LIZ, c1369300lcz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1369300lcz.LIZIZ);
    }

    public final int hashCode() {
        C1369280lcx c1369280lcx = this.LIZ;
        int iHashCode = (c1369280lcx == null ? 0 : c1369280lcx.hashCode()) * 31;
        C1369280lcx c1369280lcx2 = this.LIZIZ;
        return iHashCode + (c1369280lcx2 != null ? c1369280lcx2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContentSelectedParams(selectedItem=");
        sb.append(this.LIZ);
        sb.append(", cancelItem=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1369300lcz() {
        this(null, null);
    }

    public C1369300lcz(C1369280lcx c1369280lcx, C1369280lcx c1369280lcx2) {
        this.LIZ = c1369280lcx;
        this.LIZIZ = c1369280lcx2;
    }
}
