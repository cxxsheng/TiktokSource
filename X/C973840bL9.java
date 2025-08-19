package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bL9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973840bL9 {
    public final NearbyPageType LIZ;
    public final C973600bKl LIZIZ;
    public final C973850bLA LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C973840bL9)) {
            return false;
        }
        C973840bL9 c973840bL9 = (C973840bL9) obj;
        return this.LIZ == c973840bL9.LIZ && Intrinsics.areEqual(this.LIZIZ, c973840bL9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c973840bL9.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C973600bKl c973600bKl = this.LIZIZ;
        return ((iHashCode + (c973600bKl == null ? 0 : c973600bKl.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyC2FeedReqParams(pageType=");
        sb.append(this.LIZ);
        sb.append(", refreshEvent=");
        sb.append(this.LIZIZ);
        sb.append(", transParams=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C973840bL9(NearbyPageType pageType, C973600bKl c973600bKl, int i) {
        c973600bKl = (i & 2) != 0 ? null : c973600bKl;
        C973850bLA transParams = (i & 4) != 0 ? C976740bPp.LIZ(c973600bKl, pageType) : null;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(transParams, "transParams");
        this.LIZ = pageType;
        this.LIZIZ = c973600bKl;
        this.LIZJ = transParams;
    }
}
