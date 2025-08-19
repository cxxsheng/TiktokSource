package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rkV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1604600rkV {
    public final long LIZ;
    public final int LIZIZ = 4;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1604600rkV)) {
            return false;
        }
        C1604600rkV c1604600rkV = (C1604600rkV) obj;
        return this.LIZ == c1604600rkV.LIZ && this.LIZIZ == c1604600rkV.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1604600rkV.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceInfo(assetId=");
        sb.append(this.LIZ);
        sb.append(", assetType=");
        sb.append(this.LIZIZ);
        sb.append(", dressId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1604600rkV(long j, String str) {
        this.LIZ = j;
        this.LIZJ = str;
    }
}
