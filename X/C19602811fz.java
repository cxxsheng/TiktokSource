package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.11fz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19602811fz {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;

    /* JADX WARN: Illegal instructions before constructor call */
    public C19602811fz() {
        int i = 0;
        this(i, i, i, i, NitaOptAB.OPEN_ALL);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19602811fz) {
            return CheckNpe.checkEqual(((C19602811fz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DetailTitleDownloadViewStyle:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C19602811fz(int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8 = i4;
        int i9 = i3;
        int i10 = i2;
        int i11 = (i5 & 1) != 0 ? R.drawable.__res_0x7f082284 : i;
        i10 = (i5 & 2) != 0 ? R.drawable.__res_0x7f082286 : i10;
        i9 = (i5 & 4) != 0 ? R.drawable.__res_0x7f0821f9 : i9;
        i8 = (i5 & 8) != 0 ? R.color.white : i8;
        if ((i5 & 16) != 0) {
            i6 = R.drawable.__res_0x7f082176;
        } else {
            i6 = 0;
        }
        if ((i5 & 32) != 0) {
            i7 = R.color.__res_0x7f060cd1;
        } else {
            i7 = 0;
        }
        this(i11, i10, i9, i8, i6, i7, 0);
    }

    public C19602811fz(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
    }
}
