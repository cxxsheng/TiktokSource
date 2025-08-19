package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19341610ex {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19341610ex)) {
            return false;
        }
        C19341610ex c19341610ex = (C19341610ex) obj;
        return Intrinsics.areEqual(this.LIZ, c19341610ex.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19341610ex.LIZIZ) && this.LIZJ == c19341610ex.LIZJ && this.LIZLLL == c19341610ex.LIZLLL && this.LJ == c19341610ex.LJ && Intrinsics.areEqual(this.LJFF, c19341610ex.LJFF) && this.LJI == c19341610ex.LJI && this.LJII == c19341610ex.LJII && this.LJIIIIZZ == c19341610ex.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        String str = this.LJFF;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowRequestParam(userId=");
        sb.append(this.LIZ);
        sb.append(", secUserId=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(", channelId=");
        sb.append(this.LIZLLL);
        sb.append(", from=");
        sb.append(this.LJ);
        sb.append(", itemId=");
        sb.append(this.LJFF);
        sb.append(", fromPreviousPage=");
        sb.append(this.LJI);
        sb.append(", fromAction=");
        sb.append(this.LJII);
        sb.append(", fromInserted=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19341610ex(int i, int i2, int i3, int i4, String userId, String secUserId, String str, int i5, int i6) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        this.LIZ = userId;
        this.LIZIZ = secUserId;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = str;
        this.LJI = i4;
        this.LJII = i5;
        this.LJIIIIZZ = i6;
    }
}
