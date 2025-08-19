package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0WdL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C831800WdL {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public C831800WdL() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C831800WdL) {
            return CheckNpe.checkEqual(((C831800WdL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PadSplitScreenDialogParams:%s,%s,%s,%s", LIZ());
    }

    public C831800WdL(int i) {
        this.LIZ = 360;
        this.LIZIZ = 375;
        this.LIZJ = false;
        this.LIZLLL = false;
    }
}
