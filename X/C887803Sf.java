package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Sf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C887803Sf {
    public final String LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C887803Sf)) {
            return false;
        }
        C887803Sf c887803Sf = (C887803Sf) obj;
        return Intrinsics.areEqual(this.LIZ, c887803Sf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c887803Sf.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LatexLruKey(url=");
        sb.append(this.LIZ);
        sb.append(", order=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C887803Sf(String url, Integer num) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = num;
    }
}
