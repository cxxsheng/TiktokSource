package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EvO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384350EvO {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C384350EvO)) {
            return false;
        }
        C384350EvO c384350EvO = (C384350EvO) obj;
        return this.LIZ == c384350EvO.LIZ && Intrinsics.areEqual(this.LIZIZ, c384350EvO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c384350EvO.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalTopAreaData(oftenWatchSize=");
        sb.append(this.LIZ);
        sb.append(", historyRecordTitle=");
        sb.append(this.LIZIZ);
        sb.append(", historyRecordSchema=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C384350EvO() {
        this(0, null, null);
    }

    public C384350EvO(int i, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
