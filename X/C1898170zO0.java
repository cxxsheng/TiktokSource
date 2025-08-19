package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zO0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898170zO0 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final long LJFF;
    public final Boolean LJI;
    public final float LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1898170zO0)) {
            return false;
        }
        C1898170zO0 c1898170zO0 = (C1898170zO0) obj;
        return this.LIZ == c1898170zO0.LIZ && this.LIZIZ == c1898170zO0.LIZIZ && this.LIZJ == c1898170zO0.LIZJ && this.LIZLLL == c1898170zO0.LIZLLL && this.LJ == c1898170zO0.LJ && this.LJFF == c1898170zO0.LJFF && Intrinsics.areEqual(this.LJI, c1898170zO0.LJI) && Float.compare(this.LJII, c1898170zO0.LJII) == 0 && this.LJIIIIZZ == c1898170zO0.LJIIIIZZ && this.LJIIIZ == c1898170zO0.LJIIIZ;
    }

    public final int hashCode() {
        int i = ((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        long j = this.LJFF;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        Boolean bool = this.LJI;
        return ((((((i2 + (bool == null ? 0 : bool.hashCode())) * 31) + Float.floatToIntBits(this.LJII)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChapterPlayerContainerStates(rootWidth=");
        sb.append(this.LIZ);
        sb.append(", rootHeight=");
        sb.append(this.LIZIZ);
        sb.append(", playerMaxHeight=");
        sb.append(this.LIZJ);
        sb.append(", playerMinHeight=");
        sb.append(this.LIZLLL);
        sb.append(", chapterTextProcessBarHeight=");
        sb.append(this.LJ);
        sb.append(", animeDur=");
        sb.append(this.LJFF);
        sb.append(", moveUp=");
        sb.append(this.LJI);
        sb.append(", videoRatio=");
        sb.append(this.LJII);
        sb.append(", isVertical=");
        sb.append(this.LJIIIIZZ);
        sb.append(", isLandscape=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1898170zO0(int i, int i2, int i3, int i4, int i5, long j, Boolean bool, float f, boolean z, boolean z2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = j;
        this.LJI = bool;
        this.LJII = f;
        this.LJIIIIZZ = z;
        this.LJIIIZ = z2;
    }
}
