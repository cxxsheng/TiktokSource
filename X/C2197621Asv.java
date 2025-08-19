package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Asv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2197621Asv {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public String LJ;
    public String LJFF;
    public final Long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2197621Asv)) {
            return false;
        }
        C2197621Asv c2197621Asv = (C2197621Asv) obj;
        return Intrinsics.areEqual(this.LIZ, c2197621Asv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2197621Asv.LIZIZ) && this.LIZJ == c2197621Asv.LIZJ && this.LIZLLL == c2197621Asv.LIZLLL && Intrinsics.areEqual(this.LJ, c2197621Asv.LJ) && Intrinsics.areEqual(this.LJFF, c2197621Asv.LJFF) && Intrinsics.areEqual(this.LJI, c2197621Asv.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str = this.LJ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJFF.hashCode()) * 31;
        Long l = this.LJI;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicChartDetailRequest(chartId=");
        sb.append(this.LIZ);
        sb.append(", musicId=");
        sb.append(this.LIZIZ);
        sb.append(", itemCount=");
        sb.append(this.LIZJ);
        sb.append(", containsMusic=");
        sb.append(this.LIZLLL);
        sb.append(", version=");
        sb.append(this.LJ);
        sb.append(", cursor=");
        sb.append(this.LJFF);
        sb.append(", itemId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2197621Asv(String chartId, int i, String musicId, String str, boolean z, Long l, int i2) {
        String cursor;
        if ((i2 & 32) != 0) {
            cursor = "0";
        } else {
            cursor = null;
        }
        l = (i2 & 64) != 0 ? null : l;
        Intrinsics.checkNotNullParameter(chartId, "chartId");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.LIZ = chartId;
        this.LIZIZ = musicId;
        this.LIZJ = i;
        this.LIZLLL = z;
        this.LJ = str;
        this.LJFF = cursor;
        this.LJI = l;
    }
}
