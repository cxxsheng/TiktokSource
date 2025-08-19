package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0gZE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174770gZE {
    public boolean LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public C1174770gZE() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1174770gZE) {
            return CheckNpe.checkEqual(((C1174770gZE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECTabMobDataInfo:%s,%s,%s,%s", LIZ());
    }

    public C1174770gZE(int i) {
        this.LIZ = true;
        this.LIZIZ = false;
        this.LIZJ = 0;
        this.LIZLLL = 0;
    }
}
