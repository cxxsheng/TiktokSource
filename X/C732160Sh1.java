package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Sh1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732160Sh1 {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C732160Sh1) {
            return CheckNpe.checkEqual(((C732160Sh1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SeekBarState:%s,%s", LIZ());
    }

    public C732160Sh1(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
