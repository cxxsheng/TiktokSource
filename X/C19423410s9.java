package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10s9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19423410s9 {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final C1233120i5L LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19423410s9)) {
            return false;
        }
        C19423410s9 c19423410s9 = (C19423410s9) obj;
        return Intrinsics.areEqual(this.LIZ, c19423410s9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19423410s9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19423410s9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19423410s9.LIZLLL) && this.LJ == c19423410s9.LJ && Intrinsics.areEqual(this.LJFF, c19423410s9.LJFF);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJ) * 31;
        C1233120i5L c1233120i5L = this.LJFF;
        return iHashCode4 + (c1233120i5L != null ? c1233120i5L.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MobRecommendFamiliarVideoActionParam(aweme=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(", enterMethod=");
        sb.append(this.LIZLLL);
        sb.append(", feedOrder=");
        sb.append(this.LJ);
        sb.append(", followCardParams=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19423410s9(Aweme aweme, String str, String str2, String str3, int i, C1233120i5L c1233120i5L) {
        this.LIZ = aweme;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = i;
        this.LJFF = c1233120i5L;
    }
}
