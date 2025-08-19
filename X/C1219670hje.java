package X;

import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hje, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1219670hje {
    public final boolean LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final Map<String, String> LIZLLL;
    public final PageFinder LJ;

    public C1219670hje() {
        this(false, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1219670hje)) {
            return false;
        }
        C1219670hje c1219670hje = (C1219670hje) obj;
        return this.LIZ == c1219670hje.LIZ && this.LIZIZ == c1219670hje.LIZIZ && this.LIZJ == c1219670hje.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1219670hje.LIZLLL) && Intrinsics.areEqual(this.LJ, c1219670hje.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ ? 1231 : 1237;
        long j = this.LIZIZ;
        int i2 = ((((i * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Map<String, String> map = this.LIZLLL;
        int iHashCode = (i2 + (map == null ? 0 : map.hashCode())) * 31;
        PageFinder pageFinder = this.LJ;
        return iHashCode + (pageFinder != null ? pageFinder.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAiScreenShotConfig(useSearchBullet=");
        sb.append(this.LIZ);
        sb.append(", delayTime=");
        sb.append(this.LIZIZ);
        sb.append(", autoScaleWhenTooLong=");
        sb.append(this.LIZJ);
        sb.append(", logExtra=");
        sb.append(this.LIZLLL);
        sb.append(", pageFinder=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1219670hje(boolean z, Map map, PageFinder pageFinder, int i) {
        long j;
        if ((i & 2) != 0) {
            j = 200;
        } else {
            j = 0;
        }
        z = (i & 4) != 0 ? false : z;
        map = (i & 8) != 0 ? null : map;
        pageFinder = (i & 16) != 0 ? null : pageFinder;
        this.LIZ = false;
        this.LIZIZ = j;
        this.LIZJ = z;
        this.LIZLLL = map;
        this.LJ = pageFinder;
    }
}
