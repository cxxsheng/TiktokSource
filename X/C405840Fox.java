package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405840Fox {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405840Fox) {
            return CheckNpe.checkEqual(((C405840Fox) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChangeFavoriteEvent:%s,%s", LIZ());
    }

    public C405840Fox() {
        this(false, true);
    }

    public C405840Fox(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
