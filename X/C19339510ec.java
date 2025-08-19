package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19339510ec {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Boolean LJ;
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19339510ec)) {
            return false;
        }
        C19339510ec c19339510ec = (C19339510ec) obj;
        return Intrinsics.areEqual(this.LIZ, c19339510ec.LIZ) && this.LIZIZ == c19339510ec.LIZIZ && this.LIZJ == c19339510ec.LIZJ && this.LIZLLL == c19339510ec.LIZLLL && Intrinsics.areEqual(this.LJ, c19339510ec.LJ) && Intrinsics.areEqual(this.LJFF, c19339510ec.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        Boolean bool = this.LJ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.LJFF;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Face2FaceFollowRequestInfo(id=");
        sb.append(this.LIZ);
        sb.append(", actionType=");
        sb.append(this.LIZIZ);
        sb.append(", from=");
        sb.append(this.LIZJ);
        sb.append(", noNotice=");
        sb.append(this.LIZLLL);
        sb.append(", is24H=");
        sb.append(this.LJ);
        sb.append(", userType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19339510ec(String id, int i, int i2, Boolean bool, Integer num) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = 0;
        this.LJ = bool;
        this.LJFF = num;
    }
}
