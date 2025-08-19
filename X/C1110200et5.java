package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0et5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110200et5 {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;

    public C1110200et5() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1110200et5) {
            return CheckNpe.checkEqual(((C1110200et5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExtraUgCustomMobParams:%s,%s,%s", LIZ());
    }

    public C1110200et5(int i) {
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
    }
}
