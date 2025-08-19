package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y5S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848230y5S {
    public final int LIZ;
    public final List<String> LIZIZ;
    public final List<String> LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final int LJI;
    public final String LJII;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1848230y5S() {
        List list = null;
        this(0, list, list, 0 == true ? 1 : 0, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1848230y5S)) {
            return false;
        }
        C1848230y5S c1848230y5S = (C1848230y5S) obj;
        return this.LIZ == c1848230y5S.LIZ && Intrinsics.areEqual(this.LIZIZ, c1848230y5S.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1848230y5S.LIZJ) && this.LIZLLL == c1848230y5S.LIZLLL && this.LJ == c1848230y5S.LJ && this.LJFF == c1848230y5S.LJFF && this.LJI == c1848230y5S.LJI && Intrinsics.areEqual(this.LJII, c1848230y5S.LJII);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        return ((((((((((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserActivePrivacyState(selectedPermission=");
        sb.append(this.LIZ);
        sb.append(", invisibleList=");
        sb.append(this.LIZIZ);
        sb.append(", visibleList=");
        sb.append(this.LIZJ);
        sb.append(", isLoading=");
        sb.append(this.LIZLLL);
        sb.append(", isPrivacyEnabled=");
        sb.append(this.LJ);
        sb.append(", dialogStyle=");
        sb.append(this.LJFF);
        sb.append(", closeFriendsCount=");
        sb.append(this.LJI);
        sb.append(", enterFrom=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1848230y5S(int i, List list, List list2, boolean z, int i2) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : list, (i2 & 4) != 0 ? null : list2, false, (i2 & 16) != 0 ? false : z, 0, 0, (i2 & 128) != 0 ? "" : null);
    }

    public C1848230y5S(int i, List<String> list, List<String> list2, boolean z, boolean z2, int i2, int i3, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = enterFrom;
    }

    public static C1848230y5S LIZ(C1848230y5S c1848230y5S, int i, List list, List list2, boolean z, boolean z2, int i2, int i3, String str, int i4) {
        String enterFrom = str;
        int i5 = i3;
        int i6 = i2;
        boolean z3 = z2;
        boolean z4 = z;
        List list3 = list2;
        List list4 = list;
        int i7 = i;
        if ((i4 & 1) != 0) {
            i7 = c1848230y5S.LIZ;
        }
        if ((i4 & 2) != 0) {
            list4 = c1848230y5S.LIZIZ;
        }
        if ((i4 & 4) != 0) {
            list3 = c1848230y5S.LIZJ;
        }
        if ((i4 & 8) != 0) {
            z4 = c1848230y5S.LIZLLL;
        }
        if ((i4 & 16) != 0) {
            z3 = c1848230y5S.LJ;
        }
        if ((i4 & 32) != 0) {
            i6 = c1848230y5S.LJFF;
        }
        if ((i4 & 64) != 0) {
            i5 = c1848230y5S.LJI;
        }
        if ((i4 & 128) != 0) {
            enterFrom = c1848230y5S.LJII;
        }
        c1848230y5S.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new C1848230y5S(i7, list4, list3, z4, z3, i6, i5, enterFrom);
    }
}
