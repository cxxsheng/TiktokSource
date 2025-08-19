package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bXt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981740bXt {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;

    public C981740bXt() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C981740bXt) {
            return CheckNpe.checkEqual(((C981740bXt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MaxDistanceData:%s,%s,%s,%s", LIZ());
    }

    public C981740bXt(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = true;
    }
}
