package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753490vce {
    public final int LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1753490vce) {
            return CheckNpe.checkEqual(((C1753490vce) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DownwardHint:%s,%s", LIZ());
    }

    public C1753490vce(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
