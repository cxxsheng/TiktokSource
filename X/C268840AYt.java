package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AYt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268840AYt {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final List<C0AJX> LJ;
    public final Integer LJFF;
    public final int LJI;
    public String LJII;
    public String LJIIIIZZ;
    public Long LJIIIZ;
    public Integer LJIIJ;
    public String LJIIJJI;
    public String LJIIL;

    public C268840AYt() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C268840AYt)) {
            return false;
        }
        C268840AYt c268840AYt = (C268840AYt) obj;
        return Intrinsics.areEqual(this.LIZ, c268840AYt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c268840AYt.LIZIZ) && this.LIZJ == c268840AYt.LIZJ && Intrinsics.areEqual(this.LIZLLL, c268840AYt.LIZLLL) && Intrinsics.areEqual(this.LJ, c268840AYt.LJ) && Intrinsics.areEqual(this.LJFF, c268840AYt.LJFF) && this.LJI == c268840AYt.LJI && Intrinsics.areEqual(this.LJII, c268840AYt.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c268840AYt.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c268840AYt.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.LIZJ;
        int iHashCode3 = (((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL.hashCode()) * 31;
        List<C0AJX> list = this.LJ;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode5 = (((((((iHashCode4 + (num == null ? 0 : num.hashCode())) * 31) + this.LJI) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        Long l = this.LJIIIZ;
        return iHashCode5 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vid=");
        sb.append(this.LIZ);
        sb.append("，songId=");
        sb.append(this.LIZJ);
        sb.append("，orderUid=");
        sb.append(this.LIZLLL);
        sb.append("，playFrom=");
        sb.append(this.LJII);
        sb.append("，，saveFrom=");
        sb.append(this.LJIIIIZZ);
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C268840AYt(C268820AYr c268820AYr, String str, String str2, List list, int i) {
        this(c268820AYr, str, str2, list, null, i, "null");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C268840AYt(C268820AYr songParam, String vid, String str, List<C0AJX> list, Integer num, int i, String saveFrom) {
        this(vid, str, songParam.LIZ, songParam.LIZJ, list, num, i, saveFrom);
        Intrinsics.checkNotNullParameter(songParam, "songParam");
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(saveFrom, "saveFrom");
    }

    public C268840AYt(String vid, String str, long j, String orderUidString, List list, Integer num, int i, String saveFrom) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(orderUidString, "orderUidString");
        Intrinsics.checkNotNullParameter(saveFrom, "saveFrom");
        this.LIZ = vid;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = orderUidString;
        this.LJ = list;
        this.LJFF = num;
        this.LJI = i;
        this.LJII = "null";
        this.LJIIIIZZ = saveFrom;
        this.LJIIIZ = null;
    }
}
