package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0llA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374370llA {
    public final int LIZ;
    public final AbstractC769270Tzm LIZIZ;
    public final Float LIZJ;
    public final Integer LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final Pair<Integer, Float> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1374370llA)) {
            return false;
        }
        C1374370llA c1374370llA = (C1374370llA) obj;
        return this.LIZ == c1374370llA.LIZ && Intrinsics.areEqual(this.LIZIZ, c1374370llA.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c1374370llA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1374370llA.LIZLLL) && this.LJ == c1374370llA.LJ && this.LJFF == c1374370llA.LJFF && Intrinsics.areEqual(this.LJI, c1374370llA.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        Float f = this.LIZJ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode3 = (((((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF) * 31;
        Pair<Integer, Float> pair = this.LJI;
        return iHashCode3 + (pair != null ? pair.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniProgressBarStates(size=");
        sb.append(this.LIZ);
        sb.append(", mode=");
        sb.append(this.LIZIZ);
        sb.append(", scaleLayout=");
        sb.append(this.LIZJ);
        sb.append(", bottomMargin=");
        sb.append(this.LIZLLL);
        sb.append(", withBackground=");
        sb.append(this.LJ);
        sb.append(", showType=");
        sb.append(this.LJFF);
        sb.append(", onPageScrolled=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1374370llA(int i, AbstractC769270Tzm mode, Float f, Integer num, boolean z, int i2, Pair<Integer, Float> pair) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.LIZ = i;
        this.LIZIZ = mode;
        this.LIZJ = f;
        this.LIZLLL = num;
        this.LJ = z;
        this.LJFF = i2;
        this.LJI = pair;
    }

    public static C1374370llA LIZ(C1374370llA c1374370llA, int i, AbstractC769270Tzm abstractC769270Tzm, Float f, Integer num, boolean z, int i2, Pair pair, int i3) {
        Pair pair2 = pair;
        int i4 = i2;
        boolean z2 = z;
        Integer num2 = num;
        Float f2 = f;
        AbstractC769270Tzm mode = abstractC769270Tzm;
        int i5 = i;
        if ((i3 & 1) != 0) {
            i5 = c1374370llA.LIZ;
        }
        if ((i3 & 2) != 0) {
            mode = c1374370llA.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            f2 = c1374370llA.LIZJ;
        }
        if ((i3 & 8) != 0) {
            num2 = c1374370llA.LIZLLL;
        }
        if ((i3 & 16) != 0) {
            z2 = c1374370llA.LJ;
        }
        if ((i3 & 32) != 0) {
            i4 = c1374370llA.LJFF;
        }
        if ((i3 & 64) != 0) {
            pair2 = c1374370llA.LJI;
        }
        c1374370llA.getClass();
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new C1374370llA(i5, mode, f2, num2, z2, i4, pair2);
    }
}
