package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Voo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813430Voo extends AbstractC813460Vor {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C813430Voo) {
            return CheckNpe.checkEqual(((C813430Voo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HonorAttestationAdapter$HonorAttestResult$Success:%s,%s", LIZ());
    }

    public C813430Voo(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
