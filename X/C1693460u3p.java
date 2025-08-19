package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u3p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693460u3p {
    public Long LIZ;
    public final Long LIZIZ;
    public Long LIZJ;
    public Long LIZLLL;
    public final String LJ;
    public final Aweme LJFF;
    public final Map<String, String> LJI;

    public C1693460u3p() {
        this(null, null, null, null, null, null, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1693460u3p)) {
            return false;
        }
        C1693460u3p c1693460u3p = (C1693460u3p) obj;
        return Intrinsics.areEqual(this.LIZ, c1693460u3p.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1693460u3p.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1693460u3p.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1693460u3p.LIZLLL) && Intrinsics.areEqual(this.LJ, c1693460u3p.LJ) && Intrinsics.areEqual(this.LJFF, c1693460u3p.LJFF) && Intrinsics.areEqual(this.LJI, c1693460u3p.LJI);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Aweme aweme = this.LJFF;
        int iHashCode6 = (iHashCode5 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        Map<String, String> map = this.LJI;
        return iHashCode6 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[[exitTime=");
        sb.append(this.LIZ);
        sb.append(", resumePlayTime=");
        sb.append(this.LIZIZ);
        sb.append(", startPlayTime=");
        sb.append(this.LIZLLL);
        sb.append(", eventType=");
        sb.append(this.LJ);
        sb.append(", aweme=");
        Aweme aweme = this.LJFF;
        String str = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", logMap_entrance=");
        Map<String, String> map = this.LJI;
        if (map != null) {
            str = map.get("ce_paid_entrance");
        }
        sb.append(str);
        sb.append("]]");
        return StringBuilderCache.release(sb);
    }

    public C1693460u3p(Long l, Long l2, Long l3, String str, Aweme aweme, Map map, int i) {
        l = (i & 1) != 0 ? null : l;
        l2 = (i & 2) != 0 ? null : l2;
        l3 = (i & 4) != 0 ? null : l3;
        str = (i & 16) != 0 ? null : str;
        aweme = (i & 32) != 0 ? null : aweme;
        map = (i & 64) != 0 ? null : map;
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = l3;
        this.LIZLLL = null;
        this.LJ = str;
        this.LJFF = aweme;
        this.LJI = map;
    }
}
