package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02yf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C806202yf {
    public long LIZ;
    public float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C806202yf) {
            return CheckNpe.checkEqual(((C806202yf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DataPointAtTime:%s,%s", LIZ());
    }

    public C806202yf(long j, float f) {
        this.LIZ = j;
        this.LIZIZ = f;
    }
}
