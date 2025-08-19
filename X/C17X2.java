package X;

import com.bytedance.android.live.profit.fansclub.FansClubUserStatus;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17X2, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17X2 {
    public final C17X1 LIZ;
    public final C17X1 LIZIZ;
    public final C17X1 LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17X2)) {
            return false;
        }
        C17X2 c17x2 = (C17X2) obj;
        return Intrinsics.areEqual(this.LIZ, c17x2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c17x2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c17x2.LIZJ) && this.LIZLLL == c17x2.LIZLLL;
    }

    public final int hashCode() {
        C17X1 c17x1 = this.LIZ;
        int iHashCode = (c17x1 == null ? 0 : c17x1.hashCode()) * 31;
        C17X1 c17x12 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c17x12 == null ? 0 : c17x12.hashCode())) * 31;
        C17X1 c17x13 = this.LIZJ;
        return ((iHashCode2 + (c17x13 != null ? c17x13.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansClubProfile(current=");
        sb.append(this.LIZ);
        sb.append(", personal=");
        sb.append(this.LIZIZ);
        sb.append(", otherRooms=");
        sb.append(this.LIZJ);
        sb.append(", isAPIValue=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C17X2() {
        this(null, null, null, false);
    }

    public final int LIZIZ() {
        C21086617Wz c21086617Wz;
        FansClubUserStatus fansClubUserStatus;
        C17X1 c17x1 = this.LIZ;
        if (c17x1 != null && (c21086617Wz = c17x1.LIZJ) != null && (fansClubUserStatus = c21086617Wz.LIZ) != null) {
            return fansClubUserStatus.getValue();
        }
        return FansClubUserStatus.Unknown.getValue();
    }

    public final boolean LIZJ() {
        if (this.LIZ != null && LIZIZ() != FansClubUserStatus.Unknown.getValue()) {
            return true;
        }
        return false;
    }

    public static C17X2 LIZ(C17X2 c17x2, C17X1 c17x1) {
        return new C17X2(c17x1, c17x2.LIZIZ, c17x2.LIZJ, true);
    }

    public C17X2(C17X1 c17x1, C17X1 c17x12, C17X1 c17x13, boolean z) {
        this.LIZ = c17x1;
        this.LIZIZ = c17x12;
        this.LIZJ = c17x13;
        this.LIZLLL = z;
    }
}
