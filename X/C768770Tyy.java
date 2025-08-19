package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Tyy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768770Tyy {
    public final boolean LIZ = true;
    public final boolean LIZIZ = false;
    public final boolean LIZJ = true;
    public final int LIZLLL = 1;
    public final String LJ = "click_entrance";

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C768770Tyy) {
            return CheckNpe.checkEqual(((C768770Tyy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlidePanelParams:%s,%s,%s,%s,%s", LIZ());
    }
}
