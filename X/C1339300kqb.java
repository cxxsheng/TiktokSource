package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.MusicAnchorType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kqb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339300kqb {
    public final Long LIZ;
    public final Boolean LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;
    public final Boolean LJ;
    public final MusicAnchorType LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1339300kqb)) {
            return false;
        }
        C1339300kqb c1339300kqb = (C1339300kqb) obj;
        return Intrinsics.areEqual(this.LIZ, c1339300kqb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1339300kqb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1339300kqb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1339300kqb.LIZLLL) && Intrinsics.areEqual(this.LJ, c1339300kqb.LJ) && this.LJFF == c1339300kqb.LJFF;
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJ;
        return ((iHashCode4 + (bool3 != null ? bool3.hashCode() : 0)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CacheData(musicID=");
        sb.append(this.LIZ);
        sb.append(", isAd=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(", isKtv=");
        sb.append(this.LIZLLL);
        sb.append(", isDuetSing=");
        sb.append(this.LJ);
        sb.append(", anchorType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1339300kqb(Long l, Boolean bool, String str, Boolean bool2, Boolean bool3, MusicAnchorType anchorType) {
        Intrinsics.checkNotNullParameter(anchorType, "anchorType");
        this.LIZ = l;
        this.LIZIZ = bool;
        this.LIZJ = str;
        this.LIZLLL = bool2;
        this.LJ = bool3;
        this.LJFF = anchorType;
    }
}
