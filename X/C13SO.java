package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.13SO, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13SO {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C13SO) {
            return CheckNpe.checkEqual(((C13SO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DuplicateConfig:%s,%s,%s", LIZ());
    }

    public C13SO(int i) {
        boolean zLIZ = C20051213Qt.LIZ(i, 0);
        boolean zLIZ2 = C20051213Qt.LIZ(i, 1);
        boolean zLIZ3 = C20051213Qt.LIZ(i, 2);
        this.LIZ = zLIZ;
        this.LIZIZ = zLIZ2;
        this.LIZJ = zLIZ3;
    }
}
