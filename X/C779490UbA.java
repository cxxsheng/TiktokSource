package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UbA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779490UbA {
    public final C0UPQ LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C779490UbA) {
            return CheckNpe.checkEqual(((C779490UbA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TempoUniqueEvent:%s,%s", LIZ());
    }

    public C779490UbA(C0UPQ c0upq, String str) {
        this.LIZ = c0upq;
        this.LIZIZ = str;
    }
}
