package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07Iy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1882907Iy {
    public final int LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1882907Iy) {
            return CheckNpe.checkEqual(((C1882907Iy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BottomSheetActionPickerDialog$ActionMenuItem:%s,%s,%s", LIZ());
    }

    public C1882907Iy(int i, boolean z, int i2, int i3) {
        z = (i3 & 2) != 0 ? false : z;
        i2 = (i3 & 4) != 0 ? R.color.__res_0x7f061de8 : i2;
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = i2;
    }
}
