package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919790zws {
    public final long LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Map<String, String> LIZLLL;

    public C1919790zws() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919790zws)) {
            return false;
        }
        C1919790zws c1919790zws = (C1919790zws) obj;
        return this.LIZ == c1919790zws.LIZ && this.LIZIZ == c1919790zws.LIZIZ && this.LIZJ == c1919790zws.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1919790zws.LIZLLL);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        Map<String, String> map = this.LIZLLL;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftLocationInfo(giftId=");
        sb.append(this.LIZ);
        sb.append(", pageType=");
        sb.append(this.LIZIZ);
        sb.append(", buffLevel=");
        sb.append(this.LIZJ);
        sb.append(", logExtra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1919790zws(int i) {
        this.LIZ = -1;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = null;
    }
}
