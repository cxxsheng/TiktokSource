package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.060M, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C060M {
    public final boolean LIZ = false;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C060M) {
            return CheckNpe.checkEqual(((C060M) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WaterMarkClearScreenEvent:%s,%s", LIZ());
    }

    public C060M(boolean z) {
        this.LIZIZ = z;
    }
}
