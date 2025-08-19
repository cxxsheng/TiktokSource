package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tdf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755560Tdf {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final String LIZJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C755560Tdf)) {
            return false;
        }
        C755560Tdf c755560Tdf = (C755560Tdf) obj;
        return this.LIZ == c755560Tdf.LIZ && this.LIZIZ == c755560Tdf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c755560Tdf.LIZJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HashTagStruct(isCommerce=");
        sb.append(this.LIZ);
        sb.append(", isUserClick=");
        sb.append(this.LIZIZ);
        sb.append(", hotspotId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C755560Tdf(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
