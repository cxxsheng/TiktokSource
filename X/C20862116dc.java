package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16dc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20862116dc {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final String LIZJ = "head";
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final Comment LJI;
    public final Map<String, String> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20862116dc)) {
            return false;
        }
        C20862116dc c20862116dc = (C20862116dc) obj;
        return Intrinsics.areEqual(this.LIZ, c20862116dc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20862116dc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20862116dc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20862116dc.LIZLLL) && Intrinsics.areEqual(this.LJ, c20862116dc.LJ) && this.LJFF == c20862116dc.LJFF && Intrinsics.areEqual(this.LJI, c20862116dc.LJI) && Intrinsics.areEqual(this.LJII, c20862116dc.LJII);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJFF) * 31;
        Comment comment = this.LJI;
        int iHashCode6 = (iHashCode5 + (comment == null ? 0 : comment.hashCode())) * 31;
        Map<String, String> map = this.LJII;
        return iHashCode6 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterPersonalDetailMobParams(aweme=");
        sb.append(this.LIZ);
        sb.append(", toUid=");
        sb.append(this.LIZIZ);
        sb.append(", event=");
        sb.append(this.LIZJ);
        sb.append(", label=");
        sb.append(this.LIZLLL);
        sb.append(", pageType=");
        sb.append(this.LJ);
        sb.append(", followStatus=");
        sb.append(this.LJFF);
        sb.append(", comment=");
        sb.append(this.LJI);
        sb.append(", extraParams=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20862116dc(Aweme aweme, String str, String str2, String str3, int i, Comment comment, Map map) {
        this.LIZ = aweme;
        this.LIZIZ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = i;
        this.LJI = comment;
        this.LJII = map;
    }
}
