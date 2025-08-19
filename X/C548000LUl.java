package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548000LUl {
    public final String LIZ;
    public final C547990LUk LIZIZ;
    public final C547990LUk LIZJ;
    public final C547990LUk LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C548000LUl)) {
            return false;
        }
        C548000LUl c548000LUl = (C548000LUl) obj;
        return Intrinsics.areEqual(this.LIZ, c548000LUl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c548000LUl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c548000LUl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c548000LUl.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C547990LUk c547990LUk = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c547990LUk == null ? 0 : c547990LUk.hashCode())) * 31;
        C547990LUk c547990LUk2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c547990LUk2 == null ? 0 : c547990LUk2.hashCode())) * 31;
        C547990LUk c547990LUk3 = this.LIZLLL;
        return iHashCode3 + (c547990LUk3 != null ? c547990LUk3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcInnerVideoInfo(assetId=");
        sb.append(this.LIZ);
        sb.append(", p360=");
        sb.append(this.LIZIZ);
        sb.append(", p480=");
        sb.append(this.LIZJ);
        sb.append(", p720=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C548000LUl(String assetId, C547990LUk c547990LUk, C547990LUk c547990LUk2, C547990LUk c547990LUk3) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        this.LIZ = assetId;
        this.LIZIZ = c547990LUk;
        this.LIZJ = c547990LUk2;
        this.LIZLLL = c547990LUk3;
    }
}
