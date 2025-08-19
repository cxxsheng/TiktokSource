package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h0P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1191620h0P {
    public final String LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1191620h0P)) {
            return false;
        }
        C1191620h0P c1191620h0P = (C1191620h0P) obj;
        return Intrinsics.areEqual(this.LIZ, c1191620h0P.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1191620h0P.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1191620h0P.LIZJ) && this.LIZLLL == c1191620h0P.LIZLLL && this.LJ == c1191620h0P.LJ && Intrinsics.areEqual(this.LJFF, c1191620h0P.LJFF) && Intrinsics.areEqual(this.LJI, c1191620h0P.LJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Aweme aweme = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (aweme == null ? 0 : aweme.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        long j = this.LIZLLL;
        int i = (((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str = this.LJFF;
        int iHashCode3 = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchVideoParams(event=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", duration=");
        sb.append(this.LIZLLL);
        sb.append(", fromSearchResult=");
        sb.append(this.LJ);
        sb.append(", previousPage=");
        sb.append(this.LJFF);
        sb.append(", profileEventMapJson=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1191620h0P(long j, Aweme aweme, String event, String enterFrom, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = event;
        this.LIZIZ = aweme;
        this.LIZJ = enterFrom;
        this.LIZLLL = j;
        this.LJ = z;
        this.LJFF = str;
        this.LJI = str2;
    }
}
