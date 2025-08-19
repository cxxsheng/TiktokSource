package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ax9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958960ax9 {
    public final long LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958960ax9) {
            return CheckNpe.checkEqual(((C958960ax9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Version:%s,%s", LIZ());
    }

    public C958960ax9(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
