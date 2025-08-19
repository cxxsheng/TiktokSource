package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405070Fni {
    public final double LIZ;
    public final double LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405070Fni) {
            return CheckNpe.checkEqual(((C405070Fni) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SimpleLoudness:%s,%s", LIZ());
    }

    public C405070Fni(double d, double d2) {
        this.LIZ = d;
        this.LIZIZ = d2;
    }
}
