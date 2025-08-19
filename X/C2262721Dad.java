package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262721Dad {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final User LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2262721Dad)) {
            return false;
        }
        C2262721Dad c2262721Dad = (C2262721Dad) obj;
        return this.LIZ == c2262721Dad.LIZ && Intrinsics.areEqual(this.LIZIZ, c2262721Dad.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2262721Dad.LIZJ) && this.LIZLLL == c2262721Dad.LIZLLL && this.LJ == c2262721Dad.LJ && Intrinsics.areEqual(this.LJFF, c2262721Dad.LJFF) && Intrinsics.areEqual(this.LJI, c2262721Dad.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        User user = this.LJFF;
        return ((iHashCode + (user == null ? 0 : user.hashCode())) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UidEmptyReportParam(type=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", previousPage=");
        sb.append(this.LIZJ);
        sb.append(", isSelf=");
        sb.append(this.LIZLLL);
        sb.append(", isMainTab=");
        sb.append(this.LJ);
        sb.append(", user=");
        sb.append(this.LJFF);
        sb.append(", pageName=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2262721Dad(int i, String enterFrom, String previousPage, boolean z, boolean z2, User user, String pageName) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.LIZ = i;
        this.LIZIZ = enterFrom;
        this.LIZJ = previousPage;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = user;
        this.LJI = pageName;
    }
}
