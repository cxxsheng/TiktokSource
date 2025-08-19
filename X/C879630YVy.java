package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YVy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879630YVy {
    public final List<String> LIZ;
    public final Integer LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;

    public C879630YVy() {
        this(null, null, 0, 0, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C879630YVy)) {
            return false;
        }
        C879630YVy c879630YVy = (C879630YVy) obj;
        return Intrinsics.areEqual(this.LIZ, c879630YVy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c879630YVy.LIZIZ) && this.LIZJ == c879630YVy.LIZJ && this.LIZLLL == c879630YVy.LIZLLL && Intrinsics.areEqual(this.LJ, c879630YVy.LJ) && Intrinsics.areEqual(this.LJFF, c879630YVy.LJFF);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        Integer num2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJFF;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompoundDrawable(urlList=");
        sb.append(this.LIZ);
        sb.append(", drawable=");
        sb.append(this.LIZIZ);
        sb.append(", width=");
        sb.append(this.LIZJ);
        sb.append(", height=");
        sb.append(this.LIZLLL);
        sb.append(", tintColorLight=");
        sb.append(this.LJ);
        sb.append(", tintColorDark=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C879630YVy(List list, Integer num, int i, int i2, Integer num2, Integer num3, int i3) {
        list = (i3 & 1) != 0 ? null : list;
        num = (i3 & 2) != 0 ? null : num;
        i = (i3 & 4) != 0 ? 0 : i;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        num2 = (i3 & 16) != 0 ? null : num2;
        num3 = (i3 & 32) != 0 ? null : num3;
        this.LIZ = list;
        this.LIZIZ = num;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = num2;
        this.LJFF = num3;
    }
}
