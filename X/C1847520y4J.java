package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y4J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847520y4J {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1847520y4J) {
            return CheckNpe.checkEqual(((C1847520y4J) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpdateTickleResult:%s,%s,%s", LIZ());
    }

    public C1847520y4J(boolean z, String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = z;
        this.LIZIZ = key;
        this.LIZJ = value;
    }
}
