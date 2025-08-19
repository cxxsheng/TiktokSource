package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0gqs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1185710gqs {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;

    public C1185710gqs() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1185710gqs) {
            return CheckNpe.checkEqual(((C1185710gqs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CorrectViewAmbientHelper$ColorContainer:%s,%s,%s", LIZ());
    }

    public C1185710gqs(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0;
        this.LIZJ = 0;
    }
}
