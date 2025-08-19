package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743550vMc {
    public final int LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1743550vMc)) {
            return false;
        }
        C1743550vMc c1743550vMc = (C1743550vMc) obj;
        return this.LIZ == c1743550vMc.LIZ && Intrinsics.areEqual(this.LIZIZ, c1743550vMc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1743550vMc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1743550vMc.LIZLLL) && Intrinsics.areEqual(this.LJ, c1743550vMc.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Integer num = this.LIZIZ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LJ;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MobErrorInfo(phase=");
        sb.append(this.LIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZJ);
        sb.append(", errorSource=");
        sb.append(this.LIZLLL);
        sb.append(", errorStage=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1743550vMc(int i, Integer num, String str) {
        this(i, str, num, null, null);
    }

    public C1743550vMc(int i, String str, Integer num, Integer num2, String str2) {
        this.LIZ = i;
        this.LIZIZ = num;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = num2;
    }
}
