package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KOX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KOX {
    public final boolean LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final float LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0KOX)) {
            return false;
        }
        C0KOX c0kox = (C0KOX) obj;
        return this.LIZ == c0kox.LIZ && this.LIZIZ == c0kox.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0kox.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0kox.LIZLLL) && this.LJ == c0kox.LJ && Float.compare(this.LJFF, c0kox.LJFF) == 0;
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJ) * 31) + Float.floatToIntBits(this.LJFF);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCompressResult(success=");
        sb.append(this.LIZ);
        sb.append(", code=");
        sb.append(this.LIZIZ);
        sb.append(", msg=");
        sb.append(this.LIZJ);
        sb.append(", outputPath=");
        sb.append(this.LIZLLL);
        sb.append(", error=");
        sb.append(this.LJ);
        sb.append(", f=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0KOX(boolean z, int i, String str, String str2, int i2, float f) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = i2;
        this.LJFF = f;
    }
}
