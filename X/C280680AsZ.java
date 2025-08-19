package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0AsZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280680AsZ {
    public long LIZ;
    public long LIZIZ;

    public C280680AsZ() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C280680AsZ) {
            return CheckNpe.checkEqual(((C280680AsZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveLiteDuration:%s,%s", LIZ());
    }

    public C280680AsZ(int i) {
        this.LIZ = 0L;
        this.LIZIZ = 0L;
    }
}
