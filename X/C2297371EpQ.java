package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EpQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297371EpQ {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final int LJFF;
    public final boolean LJI;
    public final C2297351EpO LJII;
    public final C962980b3d LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2297371EpQ)) {
            return false;
        }
        C2297371EpQ c2297371EpQ = (C2297371EpQ) obj;
        return Intrinsics.areEqual(this.LIZ, c2297371EpQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2297371EpQ.LIZIZ) && this.LIZJ == c2297371EpQ.LIZJ && Float.compare(this.LIZLLL, c2297371EpQ.LIZLLL) == 0 && Float.compare(this.LJ, c2297371EpQ.LJ) == 0 && this.LJFF == c2297371EpQ.LJFF && this.LJI == c2297371EpQ.LJI && Intrinsics.areEqual(this.LJII, c2297371EpQ.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2297371EpQ.LJIIIIZZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (((((((((iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31) + this.LIZJ) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31) + this.LJFF) * 31;
        boolean z = this.LJI;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode2 + i) * 31;
        C2297351EpO c2297351EpO = this.LJII;
        int iHashCode3 = (i2 + (c2297351EpO == null ? 0 : c2297351EpO.hashCode())) * 31;
        C962980b3d c962980b3d = this.LJIIIIZZ;
        return iHashCode3 + (c962980b3d != null ? c962980b3d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CodeBlockSpan2Info(codeBlockStartIndex=");
        sb.append(this.LIZ);
        sb.append(", codeBlockEndIndex=");
        sb.append(this.LIZIZ);
        sb.append(", titleBgColor=");
        sb.append(this.LIZJ);
        sb.append(", cornerRadius=");
        sb.append(this.LIZLLL);
        sb.append(", borderWidth=");
        sb.append(this.LJ);
        sb.append(", borderColor=");
        sb.append(this.LJFF);
        sb.append(", enableBackground=");
        sb.append(this.LJI);
        sb.append(", scrollableInfo=");
        sb.append(this.LJII);
        sb.append(", numberInfo=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2297371EpQ(Integer num, Integer num2, int i, float f, float f2, int i2, boolean z, C2297351EpO c2297351EpO, C962980b3d c962980b3d) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = i;
        this.LIZLLL = f;
        this.LJ = f2;
        this.LJFF = i2;
        this.LJI = z;
        this.LJII = c2297351EpO;
        this.LJIIIIZZ = c962980b3d;
    }
}
