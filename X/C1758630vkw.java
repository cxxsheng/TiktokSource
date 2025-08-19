package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vkw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758630vkw {
    public final long LIZ;
    public long LIZIZ = 0;
    public long LIZJ = 0;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758630vkw) {
            return CheckNpe.checkEqual(((C1758630vkw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LongLinkTime:%s,%s,%s", LIZ());
    }

    public C1758630vkw(long j) {
        this.LIZ = j;
    }
}
