package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Deprecated;

@Deprecated(message = "will be remove, use AnnieX")
/* renamed from: X.0Yp9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C890080Yp9 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final boolean LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C890080Yp9() {
        this(false, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C890080Yp9) {
            return CheckNpe.checkEqual(((C890080Yp9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BulletContainerConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C890080Yp9(boolean z, int i, boolean z2, int i2) {
        this((i2 & 1) != 0 ? false : z, (i2 & 16) != 0 ? -1 : i, false, false, false, (i2 & 32) != 0 ? false : z2);
    }

    public C890080Yp9(boolean z, int i, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = i;
        this.LJFF = z5;
    }
}
