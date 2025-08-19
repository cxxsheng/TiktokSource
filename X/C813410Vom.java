package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Vom, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813410Vom extends AbstractC813460Vor {
    public final int LIZ;
    public final String LIZIZ;
    public final Throwable LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C813410Vom) {
            return CheckNpe.checkEqual(((C813410Vom) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HonorAttestationAdapter$HonorAttestResult$Error:%s,%s,%s", LIZ());
    }

    public C813410Vom(int i, String str, Throwable th) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = th;
    }
}
