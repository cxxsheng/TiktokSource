package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Daf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262741Daf {
    public User LIZ;
    public String LIZIZ;
    public String LIZJ;
    public Boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;

    public C2262741Daf() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2262741Daf)) {
            return false;
        }
        C2262741Daf c2262741Daf = (C2262741Daf) obj;
        return Intrinsics.areEqual(this.LIZ, c2262741Daf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2262741Daf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2262741Daf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2262741Daf.LIZLLL) && this.LJ == c2262741Daf.LJ && this.LJFF == c2262741Daf.LJFF && this.LJI == c2262741Daf.LJI && this.LJII == c2262741Daf.LJII;
    }

    public final int hashCode() {
        User user = this.LIZ;
        int iHashCode = (user == null ? 0 : user.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return ((((((((iHashCode3 + (bool != null ? bool.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserData(user=");
        sb.append(this.LIZ);
        sb.append(", userId=");
        sb.append(this.LIZIZ);
        sb.append(", secUserId=");
        sb.append(this.LIZJ);
        sb.append(", isMixUser=");
        sb.append(this.LIZLLL);
        sb.append(", isSeriesUser=");
        sb.append(this.LJ);
        sb.append(", isBlock=");
        sb.append(this.LJFF);
        sb.append(", isPrivateAccount=");
        sb.append(this.LJI);
        sb.append(", isBlocked=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2262741Daf(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = true;
        this.LJFF = false;
        this.LJI = false;
        this.LJII = false;
    }
}
