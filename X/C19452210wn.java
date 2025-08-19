package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.10wn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19452210wn {
    public final int LIZJ;
    public final int LIZ = 28;
    public final int LIZIZ = 10;
    public final int LIZLLL = 18;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19452210wn) {
            return CheckNpe.checkEqual(((C19452210wn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FamiliarRecommendTagUI:%s,%s,%s,%s", LIZ());
    }

    public C19452210wn(int i) {
        this.LIZJ = i;
    }
}
