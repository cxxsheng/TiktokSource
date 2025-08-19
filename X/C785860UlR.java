package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UlR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785860UlR {
    public int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public boolean LIZLLL = false;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C785860UlR) {
            return CheckNpe.checkEqual(((C785860UlR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SpecTextData:%s,%s,%s,%s", LIZ());
    }

    public C785860UlR(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
