package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0gHJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163660gHJ {
    public int LIZ;

    public C1163660gHJ() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1163660gHJ) {
            return CheckNpe.checkEqual(((C1163660gHJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchBoxAmbientHelper$PropertyContainer:%s", LIZ());
    }

    public C1163660gHJ(int i) {
        this.LIZ = 0;
    }
}
