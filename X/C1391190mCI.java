package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0mCI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391190mCI {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;

    public C1391190mCI() {
        this(31);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1391190mCI) {
            return CheckNpe.checkEqual(((C1391190mCI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CKBeautyTabViewConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C1391190mCI(int i) {
        int i2;
        int i3;
        int i4;
        int i5 = i & 1;
        int i6 = R.color.__res_0x7f061b09;
        if (i5 != 0) {
            i2 = R.color.__res_0x7f061b09;
        } else {
            i2 = 0;
        }
        if ((i & 2) != 0) {
            i3 = R.color.__res_0x7f061b0b;
        } else {
            i3 = 0;
        }
        i6 = (i & 4) == 0 ? 0 : i6;
        if ((i & 8) != 0) {
            i4 = 17;
        } else {
            i4 = 0;
        }
        boolean z = (i & 16) != 0;
        this.LIZ = i2;
        this.LIZIZ = i3;
        this.LIZJ = i6;
        this.LIZLLL = i4;
        this.LJ = z;
    }
}
