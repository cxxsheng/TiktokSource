package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968270bCA {
    public final Long LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C968270bCA() {
        this(null, null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968270bCA)) {
            return false;
        }
        C968270bCA c968270bCA = (C968270bCA) obj;
        return Intrinsics.areEqual(this.LIZ, c968270bCA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968270bCA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968270bCA.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenInteractItemEvent(gameId=");
        sb.append(this.LIZ);
        sb.append(", appId=");
        sb.append(this.LIZIZ);
        sb.append(", guideActivityName=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C968270bCA(Long l, String str, String str2, int i) {
        l = (i & 1) != 0 ? -1L : l;
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
