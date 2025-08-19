package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EK1, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EK1 {
    public final C1EK5 LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1EK1)) {
            return false;
        }
        C1EK1 c1ek1 = (C1EK1) obj;
        return Intrinsics.areEqual(this.LIZ, c1ek1.LIZ) && Float.compare(this.LIZIZ, c1ek1.LIZIZ) == 0 && Float.compare(this.LIZJ, c1ek1.LIZJ) == 0 && Float.compare(this.LIZLLL, c1ek1.LIZLLL) == 0 && Float.compare(this.LJ, c1ek1.LJ) == 0 && this.LJFF == c1ek1.LJFF;
    }

    public final int hashCode() {
        C1EK5 c1ek5 = this.LIZ;
        int iHashCode = (((((((((c1ek5 == null ? 0 : c1ek5.hashCode()) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31;
        long j = this.LJFF;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewAnimData(frameItemData=");
        sb.append(this.LIZ);
        sb.append(", fromX=");
        sb.append(this.LIZIZ);
        sb.append(", toX=");
        sb.append(this.LIZJ);
        sb.append(", fromWidth=");
        sb.append(this.LIZLLL);
        sb.append(", toWidth=");
        sb.append(this.LJ);
        sb.append(", animDuration=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1EK1(C1EK5 c1ek5, float f, float f2, float f3, float f4, long j) {
        this.LIZ = c1ek5;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = f4;
        this.LJFF = j;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1EK1(C1EK5 c1ek5, float f, float f2, float f3, float f4, int i) {
        long j;
        float f5 = f4;
        float f6 = f3;
        float f7 = f2;
        float f8 = (i & 2) != 0 ? 0.0f : f;
        f7 = (i & 4) != 0 ? 0.0f : f7;
        f6 = (i & 8) != 0 ? 0.0f : f6;
        f5 = (i & 16) != 0 ? 0.0f : f5;
        if ((i & 32) != 0) {
            j = 240;
        } else {
            j = 0;
        }
        this(c1ek5, f8, f7, f6, f5, j);
    }
}
