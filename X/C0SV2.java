package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0SV2, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SV2 {
    public final boolean LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final int LJFF;

    public C0SV2() {
        this(0, 0, false, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SV2) {
            return CheckNpe.checkEqual(((C0SV2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FirstNullItemConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0SV2(int i, int i2, boolean z, int i3) {
        boolean z2;
        int i4;
        i = (i3 & 2) != 0 ? R.drawable.__res_0x7f081bcf : i;
        z = (i3 & 4) != 0 ? false : z;
        i2 = (i3 & 8) != 0 ? R.drawable.__res_0x7f081bc8 : i2;
        if ((i3 & 16) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i3 & 32) != 0) {
            i4 = R.drawable.__res_0x7f081bce;
        } else {
            i4 = 0;
        }
        this.LIZ = false;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = i2;
        this.LJ = z2;
        this.LJFF = i4;
    }
}
