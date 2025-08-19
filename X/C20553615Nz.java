package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.15Nz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20553615Nz {
    public int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public C20553615Nz() {
        this(false, 15);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20553615Nz) {
            return CheckNpe.checkEqual(((C20553615Nz) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SoundEffectItemStateData:%s,%s,%s,%s", LIZIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C20553615Nz(boolean z, int i) {
        int i2;
        if ((i & 1) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        this(i2, (i & 2) != 0 ? false : z, false, false);
    }

    public static C20553615Nz LIZ(C20553615Nz c20553615Nz, boolean z, boolean z2) {
        int i = c20553615Nz.LIZ;
        boolean z3 = c20553615Nz.LIZIZ;
        c20553615Nz.getClass();
        return new C20553615Nz(i, z3, z, z2);
    }

    public C20553615Nz(int i, boolean z, boolean z2, boolean z3) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
    }
}
