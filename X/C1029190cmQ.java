package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cmQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1029190cmQ {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1029190cmQ)) {
            return false;
        }
        C1029190cmQ c1029190cmQ = (C1029190cmQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1029190cmQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1029190cmQ.LIZIZ) && this.LIZJ == c1029190cmQ.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowEvent(tracker=");
        sb.append(this.LIZ);
        sb.append(", viewFrom=");
        sb.append(this.LIZIZ);
        sb.append(", showTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1029190cmQ(String str, String viewFrom, long j) {
        Intrinsics.checkNotNullParameter(viewFrom, "viewFrom");
        this.LIZ = str;
        this.LIZIZ = viewFrom;
        this.LIZJ = j;
    }
}
