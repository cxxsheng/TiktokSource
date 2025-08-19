package X;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZQ9, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZQ9 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final int LJIIJ;
    public final Rect LJIIJJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C0ZQ9() {
        this(0, (int) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), 4095);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ZQ9)) {
            return false;
        }
        C0ZQ9 c0zq9 = (C0ZQ9) obj;
        return this.LIZ == c0zq9.LIZ && this.LIZIZ == c0zq9.LIZIZ && this.LIZJ == c0zq9.LIZJ && this.LIZLLL == c0zq9.LIZLLL && this.LJ == c0zq9.LJ && this.LJFF == c0zq9.LJFF && this.LJI == c0zq9.LJI && this.LJII == c0zq9.LJII && this.LJIIIIZZ == c0zq9.LJIIIIZZ && this.LJIIIZ == c0zq9.LJIIIZ && this.LJIIJ == c0zq9.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c0zq9.LJIIJJI);
    }

    public final int hashCode() {
        int i = ((((((((((((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ) * 31;
        Rect rect = this.LJIIJJI;
        return i + (rect == null ? 0 : rect.hashCode());
    }

    public final String toString() {
        return "PlayerExtraRenderLayoutConfig(containerWidth=" + this.LIZ + ", containerHeight=" + this.LIZIZ + ", containerGravity=" + this.LIZJ + ", containerLeftMargin=" + this.LIZLLL + ", containerTopMargin=" + this.LJ + ", wrapperWidth=" + this.LJFF + ", wrapperHeight=" + this.LJI + ", wrapperGravity=" + this.LJII + ", wrapperCorner=" + this.LJIIIIZZ + ", bgVisibility=" + this.LJIIIZ + ", scaleType=" + this.LJIIJ + ", cropRect=" + this.LJIIJJI + ')';
    }

    public C0ZQ9(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, boolean z2, int i9, Rect rect) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
        this.LJII = i8;
        this.LJIIIIZZ = z;
        this.LJIIIZ = z2;
        this.LJIIJ = i9;
        this.LJIIJJI = rect;
    }

    public /* synthetic */ C0ZQ9(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, boolean z2, int i9, int i10) {
        this((i10 & 1) != 0 ? 0 : i, (i10 & 2) != 0 ? 0 : i2, (i10 & 4) != 0 ? 0 : i3, (i10 & 8) != 0 ? 0 : i4, (i10 & 16) != 0 ? 0 : i5, (i10 & 32) != 0 ? 0 : i6, (i10 & 64) != 0 ? 0 : i7, (i10 & 128) != 0 ? 0 : i8, (i10 & 256) != 0 ? false : z, (i10 & 512) != 0 ? false : z2, (i10 & 1024) != 0 ? 3 : i9, (Rect) null);
    }
}
