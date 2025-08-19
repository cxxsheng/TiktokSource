package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b0P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960980b0P {
    public final long LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960980b0P) {
            return CheckNpe.checkEqual(((C960980b0P) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OptAllSceneStrategy$OptAllSceneProgress:%s,%s", LIZ());
    }

    public C960980b0P(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
