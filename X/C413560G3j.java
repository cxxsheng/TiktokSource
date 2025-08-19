package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0G3j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C413560G3j {
    public final int LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C413560G3j) {
            return CheckNpe.checkEqual(((C413560G3j) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EpSearchCursorData:%s,%s", LIZ());
    }

    public C413560G3j(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
