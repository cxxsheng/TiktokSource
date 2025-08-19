package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0t8q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1658130t8q implements InterfaceC1658140t8r {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1658130t8q) {
            return CheckNpe.checkEqual(((C1658130t8q) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GalleryLayout$SelectResult:%s,%s,%s,%s", LIZLLL());
    }

    @Override // X.InterfaceC1658140t8r
    public final boolean LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1658140t8r
    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1658140t8r
    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1658140t8r
    public final int getPosition() {
        return this.LIZ;
    }

    public C1658130t8q(int i, boolean z, boolean z2, boolean z3) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
    }
}
