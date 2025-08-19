package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Xa7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855280Xa7 extends AbstractC855340XaD {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C855280Xa7) {
            return CheckNpe.checkEqual(((C855280Xa7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DoubleColumnPlaceHolderItem:%s", LIZ());
    }

    public C855280Xa7(boolean z) {
        this.LIZ = z;
    }
}
