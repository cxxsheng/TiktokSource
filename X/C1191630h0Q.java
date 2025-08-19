package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h0Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1191630h0Q {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1191630h0Q)) {
            return false;
        }
        C1191630h0Q c1191630h0Q = (C1191630h0Q) obj;
        return Intrinsics.areEqual(this.LIZ, c1191630h0Q.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1191630h0Q.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1191630h0Q.LIZJ) && this.LIZLLL == c1191630h0Q.LIZLLL && Intrinsics.areEqual(this.LJ, c1191630h0Q.LJ) && Intrinsics.areEqual(this.LJFF, c1191630h0Q.LJFF) && Intrinsics.areEqual(this.LJI, c1191630h0Q.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        String str = this.LJI;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchFollowParams(event=");
        sb.append(this.LIZ);
        sb.append(", toUserId=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", fromSearchResult=");
        sb.append(this.LIZLLL);
        sb.append(", enterMethod=");
        sb.append(this.LJ);
        sb.append(", previousPage=");
        sb.append(this.LJFF);
        sb.append(", profileEventMapJson=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1191630h0Q(String str, String str2, String str3, String str4, boolean z, int i) {
        String str5;
        String str6 = str4;
        boolean z2 = (i & 8) != 0 ? true : z;
        str6 = (i & 16) != 0 ? "" : str6;
        if ((i & 32) != 0) {
            str5 = "";
        } else {
            str5 = null;
        }
        this(str, str2, str3, str6, str5, (i & 64) == 0 ? null : "", z2);
    }

    public C1191630h0Q(String event, String toUserId, String enterFrom, String enterMethod, String previousPage, String str, boolean z) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        this.LIZ = event;
        this.LIZIZ = toUserId;
        this.LIZJ = enterFrom;
        this.LIZLLL = z;
        this.LJ = enterMethod;
        this.LJFF = previousPage;
        this.LJI = str;
    }
}
