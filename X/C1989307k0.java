package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07k0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1989307k0 {
    public final long LIZ;
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1989307k0) {
            return CheckNpe.checkEqual(((C1989307k0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MidiProgressInfo:%s,%s", LIZ());
    }

    public C1989307k0(long j, float f) {
        this.LIZ = j;
        this.LIZIZ = f;
    }
}
