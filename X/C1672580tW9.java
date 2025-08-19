package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tW9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1672580tW9 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final String LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1672580tW9) {
            return CheckNpe.checkEqual(((C1672580tW9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LongPressPlayControlModalItemsExp$ItemStyleProps:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1672580tW9(int i, int i2, int i3, int i4, int i5, String highlightTip) {
        Intrinsics.checkNotNullParameter(highlightTip, "highlightTip");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = -1;
        this.LJFF = i5;
        this.LJI = highlightTip;
    }
}
