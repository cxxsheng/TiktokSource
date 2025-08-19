package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G0Z, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G0Z {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final Long LIZLLL;
    public final List<Aweme> LJ;
    public final boolean LJFF;

    public C0G0Z() {
        this(null, null, 0, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0G0Z)) {
            return false;
        }
        C0G0Z c0g0z = (C0G0Z) obj;
        return Intrinsics.areEqual(this.LIZ, c0g0z.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0g0z.LIZIZ) && this.LIZJ == c0g0z.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0g0z.LIZLLL) && Intrinsics.areEqual(this.LJ, c0g0z.LJ) && this.LJFF == c0g0z.LJFF;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31;
        Long l = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        List<Aweme> list = this.LJ;
        return ((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateChargeSeriesEvent(seriesId=");
        sb.append(this.LIZ);
        sb.append(", from=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(", episode=");
        sb.append(this.LIZLLL);
        sb.append(", list=");
        sb.append(this.LJ);
        sb.append(", success=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0G0Z(String seriesId, String str, int i, List list, int i2) {
        Long l;
        boolean z;
        seriesId = (i2 & 1) != 0 ? "" : seriesId;
        str = (i2 & 2) != 0 ? "" : str;
        i = (i2 & 4) != 0 ? -1 : i;
        if ((i2 & 8) != 0) {
            l = -1L;
        } else {
            l = null;
        }
        list = (i2 & 16) != 0 ? null : list;
        if ((i2 & 32) != 0) {
            z = true;
        } else {
            z = false;
        }
        Intrinsics.checkNotNullParameter(seriesId, "seriesId");
        this.LIZ = seriesId;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = l;
        this.LJ = list;
        this.LJFF = z;
    }
}
