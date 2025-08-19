package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Wlt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837100Wlt {
    public static final List<Integer> LJFF;
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C837100Wlt) {
            return CheckNpe.checkEqual(((C837100Wlt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatRoomToolbarItemModel:%s,%s,%s,%s,%s", LIZ());
    }

    static {
        new Object() { // from class: X.0Wlu
        };
        LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 5, 6});
    }

    public C837100Wlt(int i, int i2, int i3, int i4, int i5) {
        i4 = (i5 & 8) != 0 ? 0 : i4;
        boolean z = (i5 & 16) != 0;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = z;
    }
}
