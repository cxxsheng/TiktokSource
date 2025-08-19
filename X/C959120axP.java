package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959120axP {
    public final boolean LIZ = true;
    public final boolean LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959120axP) {
            return CheckNpe.checkEqual(((C959120axP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PKAdvanceRenderEvent:%s,%s,%s", LIZ());
    }

    public C959120axP(boolean z, int i) {
        this.LIZIZ = z;
        this.LIZJ = i;
    }
}
