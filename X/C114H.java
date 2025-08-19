package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.114H, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C114H {
    public final String LIZ;
    public final User LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final List<String> LJI;

    public C114H() {
        this(null, null, null, null, false, false, null, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C114H)) {
            return false;
        }
        C114H c114h = (C114H) obj;
        return Intrinsics.areEqual(this.LIZ, c114h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c114h.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c114h.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c114h.LIZLLL) && this.LJ == c114h.LJ && this.LJFF == c114h.LJFF && Intrinsics.areEqual(this.LJI, c114h.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        User user = this.LIZIZ;
        int iHashCode2 = (iHashCode + (user == null ? 0 : user.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        List<String> list = this.LJI;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivacyMonitorStruct(scene=");
        sb.append(this.LIZ);
        sb.append(", user=");
        sb.append(this.LIZIZ);
        sb.append(", uid=");
        sb.append(this.LIZJ);
        sb.append(", aid=");
        sb.append(this.LIZLLL);
        sb.append(", originStatus=");
        sb.append(this.LJ);
        sb.append(", localizeStatus=");
        sb.append(this.LJFF);
        sb.append(", interceptReason=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C114H(String str, User user, String str2, String str3, boolean z, boolean z2, List list, int i) {
        str = (i & 1) != 0 ? "" : str;
        user = (i & 2) != 0 ? null : user;
        str2 = (i & 4) != 0 ? null : str2;
        str3 = (i & 8) != 0 ? null : str3;
        z = (i & 16) != 0 ? false : z;
        z2 = (i & 32) != 0 ? false : z2;
        list = (i & 64) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list;
        this.LIZ = str;
        this.LIZIZ = user;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = list;
    }
}
