package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15lr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20658415lr {
    public String LIZ = "";
    public int LIZIZ = -1;
    public C20660015m7 LIZJ = null;
    public long LIZLLL = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20658415lr)) {
            return false;
        }
        C20658415lr c20658415lr = (C20658415lr) obj;
        return Intrinsics.areEqual(this.LIZ, c20658415lr.LIZ) && this.LIZIZ == c20658415lr.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20658415lr.LIZJ) && this.LIZLLL == c20658415lr.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        C20660015m7 c20660015m7 = this.LIZJ;
        int iHashCode2 = c20660015m7 == null ? 0 : c20660015m7.hashCode();
        long j = this.LIZLLL;
        return ((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoodsCache(id=");
        sb.append(this.LIZ);
        sb.append(", requestStatus=");
        sb.append(this.LIZIZ);
        sb.append(", response=");
        sb.append(this.LIZJ);
        sb.append(", startTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
