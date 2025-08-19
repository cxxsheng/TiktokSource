package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.RelationIdentity;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yHi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855830yHi {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final String LJI;
    public final boolean LJII;
    public final List<RelationIdentity> LJIIIIZZ;
    public final int LJIIIZ;

    public C1855830yHi() {
        this(0);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (((((((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI.hashCode()) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        List<RelationIdentity> list = this.LJIIIIZZ;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.LJIIIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveRelationState(relationStatus=");
        sb.append(this.LIZ);
        sb.append(", relationId=");
        sb.append(this.LIZIZ);
        sb.append(", conversationShortId=");
        sb.append(this.LIZJ);
        sb.append(", receiverInteractionType=");
        sb.append(this.LIZLLL);
        sb.append(", selfNoQuote=");
        sb.append(this.LJ);
        sb.append(", otherNoQuote=");
        sb.append(this.LJFF);
        sb.append(", inviterUid=");
        sb.append(this.LJI);
        sb.append(", groupNoQuota=");
        sb.append(this.LJII);
        sb.append(", identityList=");
        sb.append(this.LJIIIIZZ);
        sb.append(", invalidReason=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1855830yHi(int i) {
        this(0, "", "", 0, false, false, "", false, null, 0);
    }

    public final boolean equals(Object obj) {
        C1855830yHi c1855830yHi;
        int size;
        int size2;
        Object next;
        if (obj instanceof C1855830yHi) {
            c1855830yHi = (C1855830yHi) obj;
        } else {
            c1855830yHi = null;
        }
        if (c1855830yHi == null || c1855830yHi.LIZ != this.LIZ || !Intrinsics.areEqual(c1855830yHi.LIZIZ, this.LIZIZ) || !Intrinsics.areEqual(c1855830yHi.LIZJ, this.LIZJ) || c1855830yHi.LJ != this.LJ || c1855830yHi.LJFF != this.LJFF || c1855830yHi.LJII != this.LJII) {
            return false;
        }
        List<RelationIdentity> list = c1855830yHi.LJIIIIZZ;
        List<RelationIdentity> list2 = this.LJIIIIZZ;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (list2 != null) {
            size2 = list2.size();
        } else {
            size2 = 0;
        }
        if (size != size2) {
            return false;
        }
        if (list != null) {
            boolean z = true;
            for (RelationIdentity relationIdentity : list) {
                if (list2 != null) {
                    Iterator<T> it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((RelationIdentity) next).getIdentityId(), relationIdentity.getIdentityId())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    RelationIdentity relationIdentity2 = (RelationIdentity) next;
                    if (relationIdentity2 == null || !relationIdentity2.equals(relationIdentity)) {
                    }
                }
                z = false;
            }
            if (!z) {
                return false;
            }
        }
        if (!Intrinsics.areEqual(c1855830yHi.LJI, this.LJI)) {
            return false;
        }
        return true;
    }

    public C1855830yHi(int i, String str, String str2, int i2, boolean z, boolean z2, String inviterUid, boolean z3, List<RelationIdentity> list, int i3) {
        Intrinsics.checkNotNullParameter(inviterUid, "inviterUid");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i2;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = inviterUid;
        this.LJII = z3;
        this.LJIIIIZZ = list;
        this.LJIIIZ = i3;
    }

    public static C1855830yHi LIZ(C1855830yHi c1855830yHi, int i, String str, String str2, int i2, String str3, boolean z, List list, int i3, int i4) {
        boolean z2;
        boolean z3;
        int i5 = i3;
        List list2 = list;
        boolean z4 = z;
        int i6 = i2;
        String str4 = str2;
        String inviterUid = str3;
        String str5 = str;
        int i7 = i;
        if ((i4 & 1) != 0) {
            i7 = c1855830yHi.LIZ;
        }
        if ((i4 & 2) != 0) {
            str5 = c1855830yHi.LIZIZ;
        }
        if ((i4 & 4) != 0) {
            str4 = c1855830yHi.LIZJ;
        }
        if ((i4 & 8) != 0) {
            i6 = c1855830yHi.LIZLLL;
        }
        if ((i4 & 16) != 0) {
            z2 = c1855830yHi.LJ;
        } else {
            z2 = false;
        }
        if ((i4 & 32) != 0) {
            z3 = c1855830yHi.LJFF;
        } else {
            z3 = false;
        }
        if ((i4 & 64) != 0) {
            inviterUid = c1855830yHi.LJI;
        }
        if ((i4 & 128) != 0) {
            z4 = c1855830yHi.LJII;
        }
        if ((i4 & 256) != 0) {
            list2 = c1855830yHi.LJIIIIZZ;
        }
        if ((i4 & 512) != 0) {
            i5 = c1855830yHi.LJIIIZ;
        }
        c1855830yHi.getClass();
        Intrinsics.checkNotNullParameter(inviterUid, "inviterUid");
        return new C1855830yHi(i7, str5, str4, i6, z2, z3, inviterUid, z4, list2, i5);
    }
}
