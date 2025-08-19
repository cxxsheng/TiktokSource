package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10x7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19454210x7 {
    public String LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public String LJII;
    public String LJIIIIZZ;

    public C19454210x7() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19454210x7)) {
            return false;
        }
        C19454210x7 c19454210x7 = (C19454210x7) obj;
        return Intrinsics.areEqual(this.LIZ, c19454210x7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19454210x7.LIZIZ) && this.LIZJ == c19454210x7.LIZJ && Intrinsics.areEqual(this.LIZLLL, c19454210x7.LIZLLL) && this.LJ == c19454210x7.LJ && this.LJFF == c19454210x7.LJFF && this.LJI == c19454210x7.LJI && Intrinsics.areEqual(this.LJII, c19454210x7.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19454210x7.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str3 = this.LIZLLL;
        return ((((((((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowRelationTabParams(uid=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", isSelf=");
        sb.append(this.LIZJ);
        sb.append(", displayName=");
        sb.append(this.LIZLLL);
        sb.append(", followingCount=");
        sb.append(this.LJ);
        sb.append(", followerCount=");
        sb.append(this.LJFF);
        sb.append(", familiarFriendsCount=");
        sb.append(this.LJI);
        sb.append(", userInfo=");
        sb.append(this.LJII);
        sb.append(", enterMethod=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19454210x7(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = false;
        this.LIZLLL = null;
        this.LJ = 0;
        this.LJFF = 0;
        this.LJI = 0;
        this.LJII = "";
        this.LJIIIIZZ = "";
    }
}
