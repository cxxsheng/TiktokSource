package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0878, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0878 {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Long LIZJ;
    public final Boolean LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0878)) {
            return false;
        }
        AnonymousClass0878 anonymousClass0878 = (AnonymousClass0878) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass0878.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass0878.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass0878.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass0878.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass0878.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnreadTemplateStructStub(templateId=");
        sb.append(this.LIZ);
        sb.append(", unreadCnt=");
        sb.append(this.LIZIZ);
        sb.append(", latestTime=");
        sb.append(this.LIZJ);
        sb.append(", degraded=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass0878() {
        this(0, Boolean.FALSE, 0L, "", "");
    }

    public AnonymousClass0878(Integer num, Boolean bool, Long l, String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = l;
        this.LIZLLL = bool;
        this.LJ = str2;
    }
}
