package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cGj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1009540cGj {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Map<String, Object> LIZLLL;
    public final String LJ;

    public C1009540cGj() {
        this(null, 0, null, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1009540cGj)) {
            return false;
        }
        C1009540cGj c1009540cGj = (C1009540cGj) obj;
        return this.LIZ == c1009540cGj.LIZ && Intrinsics.areEqual(this.LIZIZ, c1009540cGj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1009540cGj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1009540cGj.LIZLLL) && Intrinsics.areEqual(this.LJ, c1009540cGj.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Map<String, Object> map = this.LIZLLL;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.LJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PinTopParams(pageType=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", bizId=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(", modifiedByClassName=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1009540cGj(String enterFrom, int i, String bizId, String str, Map map, int i2) {
        i = (i2 & 1) != 0 ? -1 : i;
        enterFrom = (i2 & 2) != 0 ? "" : enterFrom;
        bizId = (i2 & 4) != 0 ? "" : bizId;
        map = (i2 & 8) != 0 ? null : map;
        str = (i2 & 16) != 0 ? null : str;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        this.LIZ = i;
        this.LIZIZ = enterFrom;
        this.LIZJ = bizId;
        this.LIZLLL = map;
        this.LJ = str;
    }
}
