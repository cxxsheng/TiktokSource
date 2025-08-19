package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0rIy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1587530rIy extends C1587540rIz {
    public final int LJIIL;
    public final int LJIILIIL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LJIIL), Integer.valueOf(this.LJIILIIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1587530rIy) {
            return CheckNpe.checkEqual(((C1587530rIy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PSTextMessageModel$ColorConfig:%s,%s", LIZ());
    }

    public C1587530rIy(int i, int i2) {
        this.LJIIL = i;
        this.LJIILIIL = i2;
        this.LIZ = i;
        this.LIZLLL = i2;
        this.LIZIZ = i2;
        this.LIZJ = i2;
        this.LJ = i2;
    }
}
