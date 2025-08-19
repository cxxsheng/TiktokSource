package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SV1, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SV1 {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final String LJI;
    public final int LJII;

    public C0SV1() {
        this(0, 0, 0, false, 255);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), this.LJI, Integer.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SV1) {
            return CheckNpe.checkEqual(((C0SV1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ItemSelectorConfig:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0SV1(int i, int i2, int i3, boolean z, int i4) {
        int i5;
        int i6;
        String selectText;
        z = (i4 & 1) != 0 ? true : z;
        i = (i4 & 2) != 0 ? 49 : i;
        i2 = (i4 & 4) != 0 ? 49 : i2;
        i3 = (i4 & 8) != 0 ? R.drawable.__res_0x7f081bce : i3;
        if ((i4 & 16) != 0) {
            i5 = R.drawable.__res_0x7f081bd2;
        } else {
            i5 = 0;
        }
        if ((i4 & 32) != 0) {
            i6 = 4;
        } else {
            i6 = 0;
        }
        if ((i4 & 64) != 0) {
            selectText = "";
        } else {
            selectText = null;
        }
        int i7 = (i4 & 128) != 0 ? R.color.transparent : 0;
        Intrinsics.checkNotNullParameter(selectText, "selectText");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = selectText;
        this.LJII = i7;
    }
}
