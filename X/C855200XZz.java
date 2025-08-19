package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0XZz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855200XZz extends AbstractC855230Xa2 {
    public final boolean LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C855200XZz) {
            return CheckNpe.checkEqual(((C855200XZz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DoubleColumnPlaceHolderItem:%s,%s", LIZ());
    }

    public C855200XZz(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
