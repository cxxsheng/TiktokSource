package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ti1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758260Ti1 {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public C758260Ti1() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C758260Ti1) {
            return CheckNpe.checkEqual(((C758260Ti1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoverProducer$CoverProducerConfig:%s,%s", LIZ());
    }

    public C758260Ti1(int i) {
        this.LIZ = true;
        this.LIZIZ = false;
    }
}
