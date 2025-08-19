package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G04, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G04 {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Map<String, String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0G04)) {
            return false;
        }
        C0G04 c0g04 = (C0G04) obj;
        return Intrinsics.areEqual(this.LIZ, c0g04.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0g04.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0g04.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0g04.LIZLLL) && Intrinsics.areEqual(this.LJ, c0g04.LJ) && Intrinsics.areEqual(this.LJFF, c0g04.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Map<String, String> map = this.LJFF;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenTimeSchedule(type=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", style=");
        sb.append(this.LIZJ);
        sb.append(", enablePublishVideo=");
        sb.append(this.LIZLLL);
        sb.append(", enterFromType=");
        sb.append(this.LJ);
        sb.append(", extra=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0G04(String str, Integer num, Integer num2, Integer num3) {
        this(num, num2, str, num3, null);
    }

    public C0G04(Integer num, Integer num2, String str, Integer num3, Map map) {
        this.LIZ = str;
        this.LIZIZ = "live_dynamic";
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = num3;
        this.LJFF = map;
    }
}
