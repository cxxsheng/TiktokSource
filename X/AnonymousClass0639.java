package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0639, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0639 {
    public final boolean LIZ;
    public final float LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass0639) {
            return CheckNpe.checkEqual(((AnonymousClass0639) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FlingViewModel$Status:%s,%s,%s", LIZ());
    }

    public AnonymousClass0639(float f, boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = z2;
    }
}
