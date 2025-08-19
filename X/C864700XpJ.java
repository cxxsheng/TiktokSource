package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0XpJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864700XpJ {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;

    public C864700XpJ() {
        this(0, 0, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C864700XpJ) {
            return CheckNpe.checkEqual(((C864700XpJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchProgressBarConfig:%s,%s,%s", LIZ());
    }

    public C864700XpJ(int i, int i2, int i3) {
        boolean z;
        i = (i3 & 1) != 0 ? R.color.__res_0x7f061886 : i;
        i2 = (i3 & 2) != 0 ? R.color.__res_0x7f061884 : i2;
        if ((i3 & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
    }
}
