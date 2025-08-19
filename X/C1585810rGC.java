package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rGC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1585810rGC {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1585810rGC)) {
            return false;
        }
        C1585810rGC c1585810rGC = (C1585810rGC) obj;
        return this.LIZ == c1585810rGC.LIZ && Intrinsics.areEqual(this.LIZIZ, c1585810rGC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1585810rGC.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1585810rGC.LIZLLL) && Intrinsics.areEqual(this.LJ, c1585810rGC.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LJ;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MicroAppPinContent(msgId=");
        sb.append(this.LIZ);
        sb.append(", commenterId=");
        sb.append(this.LIZIZ);
        sb.append(", miniAppId=");
        sb.append(this.LIZJ);
        sb.append(", miniAppSchema=");
        sb.append(this.LIZLLL);
        sb.append(", microAppPinId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1585810rGC(long j, String commenterId, String str, String str2) {
        Intrinsics.checkNotNullParameter(commenterId, "commenterId");
        this.LIZ = j;
        this.LIZIZ = commenterId;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = null;
    }
}
