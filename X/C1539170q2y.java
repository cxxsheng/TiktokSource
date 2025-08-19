package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0q2y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1539170q2y {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public C1539170q2y() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1539170q2y) {
            return CheckNpe.checkEqual(((C1539170q2y) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FlavorModel:%s,%s", LIZ());
    }

    public /* synthetic */ C1539170q2y(int i) {
        this(false, true);
    }

    public C1539170q2y(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
