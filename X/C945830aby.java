package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0aby, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945830aby {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public C945830aby() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C945830aby) {
            return CheckNpe.checkEqual(((C945830aby) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveSearchUserFragmentConfig:%s,%s", LIZ());
    }

    public C945830aby(int i) {
        this.LIZ = false;
        this.LIZIZ = true;
    }
}
