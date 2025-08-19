package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0XTc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853410XTc {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final float LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C853410XTc) {
            return CheckNpe.checkEqual(((C853410XTc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabVisibilityParam:%s,%s,%s,%s", LIZ());
    }

    public C853410XTc(boolean z, boolean z2, boolean z3, float f) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = f;
        this.LIZLLL = z3;
    }
}
