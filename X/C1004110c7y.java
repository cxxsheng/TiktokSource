package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.struct.PicCategory;
import com.ss.android.ugc.aweme.feed.struct.PoiCardType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c7y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004110c7y {
    public final PoiCardType LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final PicCategory LIZLLL;
    public Long LJ;
    public Long LJFF;
    public Integer LJI;
    public final int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1004110c7y)) {
            return false;
        }
        C1004110c7y c1004110c7y = (C1004110c7y) obj;
        return this.LIZ == c1004110c7y.LIZ && Intrinsics.areEqual(this.LIZIZ, c1004110c7y.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1004110c7y.LIZJ) && this.LIZLLL == c1004110c7y.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(cardType=");
        sb.append(this.LIZ);
        sb.append(",cardId=");
        sb.append(this.LIZIZ);
        sb.append(",picUri=");
        sb.append(this.LIZJ);
        sb.append(",category=");
        sb.append(this.LIZLLL);
        sb.append(",from=");
        sb.append(this.LJII);
        sb.append(",loadTime=");
        sb.append(this.LJ);
        sb.append(",durCardShow=");
        sb.append(this.LJFF);
        sb.append(",succeed=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1004110c7y(PoiCardType cardType, String str, String str2, PicCategory category) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(category, "category");
        this.LIZ = cardType;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = category;
        this.LJII = -1;
    }
}
