package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0awt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958800awt {
    public final long LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958800awt) {
            return CheckNpe.checkEqual(((C958800awt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CardStableData:%s,%s", LIZ());
    }

    public C958800awt(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
