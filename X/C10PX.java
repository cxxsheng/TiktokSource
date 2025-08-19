package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10PX, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10PX {
    public String LIZ;
    public String LIZIZ;
    public Aweme LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public Integer LJII;
    public Integer LJIIIIZZ;

    public C10PX() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10PX)) {
            return false;
        }
        C10PX c10px = (C10PX) obj;
        return Intrinsics.areEqual(this.LIZ, c10px.LIZ) && Intrinsics.areEqual(this.LIZIZ, c10px.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c10px.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c10px.LIZLLL) && Intrinsics.areEqual(this.LJ, c10px.LJ) && Intrinsics.areEqual(this.LJFF, c10px.LJFF) && Intrinsics.areEqual(this.LJI, c10px.LJI) && Intrinsics.areEqual(this.LJII, c10px.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c10px.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Aweme aweme = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        return iHashCode8 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendUserCommonParams(userId=");
        sb.append(this.LIZ);
        sb.append(", secUserId=");
        sb.append(this.LIZIZ);
        sb.append(", aweme=");
        sb.append(this.LIZJ);
        sb.append(", eventType=");
        sb.append(this.LIZLLL);
        sb.append(", previousPagePosition=");
        sb.append(this.LJ);
        sb.append(", previousPage=");
        sb.append(this.LJFF);
        sb.append(", enterFrom=");
        sb.append(this.LJI);
        sb.append(", recommendType=");
        sb.append(this.LJII);
        sb.append(", followFromPre=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C10PX(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = "other_places";
        this.LJFF = null;
        this.LJI = "others_homepage";
        this.LJII = null;
        this.LJIIIIZZ = null;
    }
}
