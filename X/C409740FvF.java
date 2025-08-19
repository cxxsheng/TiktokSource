package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FvF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409740FvF {
    public final Throwable LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final String LJ;
    public final Integer LJFF;

    public C409740FvF() {
        this(null, null, null, null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409740FvF)) {
            return false;
        }
        C409740FvF c409740FvF = (C409740FvF) obj;
        return Intrinsics.areEqual(this.LIZ, c409740FvF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409740FvF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c409740FvF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c409740FvF.LIZLLL) && Intrinsics.areEqual(this.LJ, c409740FvF.LJ) && Intrinsics.areEqual(this.LJFF, c409740FvF.LJFF);
    }

    public final int hashCode() {
        Throwable th = this.LIZ;
        int iHashCode = (th == null ? 0 : th.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.LJFF;
        return iHashCode5 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowTabAPIError(exception=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", msgCode=");
        sb.append(this.LIZJ);
        sb.append(", statusCode=");
        sb.append(this.LIZLLL);
        sb.append(", logId=");
        sb.append(this.LJ);
        sb.append(", cronetInternalErrorCode=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logId=");
        sb.append(this.LJ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", msgCode=");
        sb.append(this.LIZJ);
        sb.append(", statusCode=");
        sb.append(this.LIZLLL);
        sb.append(", cronetInternalErrorCode=");
        sb.append(this.LJFF);
        sb.append(' ');
        return StringBuilderCache.release(sb);
    }

    public C409740FvF(Throwable th, String str, Integer num, Integer num2, String str2, Integer num3, int i) {
        th = (i & 1) != 0 ? null : th;
        str = (i & 2) != 0 ? null : str;
        num = (i & 4) != 0 ? null : num;
        num2 = (i & 8) != 0 ? null : num2;
        str2 = (i & 16) != 0 ? null : str2;
        num3 = (i & 32) != 0 ? null : num3;
        this.LIZ = th;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = str2;
        this.LJFF = num3;
    }
}
