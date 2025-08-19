package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786130Uls {
    public final String LIZ;
    public final int LIZIZ;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C786130Uls)) {
            return false;
        }
        C786130Uls c786130Uls = (C786130Uls) obj;
        return Intrinsics.areEqual(this.LIZ, c786130Uls.LIZ) && this.LIZIZ == c786130Uls.LIZIZ && this.LIZJ == c786130Uls.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BadgeJournalEntity(id=");
        sb.append(this.LIZ);
        sb.append(", showCount=");
        sb.append(this.LIZIZ);
        sb.append(", latestShowTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C786130Uls() {
        this(null, 0, 0L);
    }

    public C786130Uls(String str, int i, long j) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = j;
    }
}
