package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0S91, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S91 {
    public static final List<Integer> LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{15, 1, 2, 3, 4, 5, 6, 7, 8, 9, 11, 13, 19, 20, 21, 23, 24, 27, 28, 29, 30, 32, 33, 36, 51, 37, 38, 39, 41, 45, 42, 46, 44, 47, 48, 49, 50});
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0S91) {
            return CheckNpe.checkEqual(((C0S91) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EditToolbarItemModel:%s,%s,%s,%s,%s", LIZ());
    }

    public C0S91(int i, int i2, int i3, boolean z, int i4) {
        boolean z2;
        if ((i4 & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        z = (i4 & 16) != 0 ? false : z;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = z2;
        this.LJ = z;
    }
}
