package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Sh9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732240Sh9 {
    public final int LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C732240Sh9) {
            return CheckNpe.checkEqual(((C732240Sh9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MusicVolumeValue:%s,%s", LIZ());
    }

    public C732240Sh9() {
        this(0, false);
    }

    public C732240Sh9(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
