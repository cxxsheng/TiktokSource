package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Nzd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616300Nzd {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C616300Nzd) {
            return CheckNpe.checkEqual(((C616300Nzd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShopPopupWindowManager$PositionControl:%s,%s", LIZ());
    }

    public C616300Nzd(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
