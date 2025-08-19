package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Ae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2369709Ae {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2369709Ae)) {
            return false;
        }
        C2369709Ae c2369709Ae = (C2369709Ae) obj;
        return Intrinsics.areEqual(this.LIZ, c2369709Ae.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2369709Ae.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2369709Ae.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2369709Ae.LIZLLL) && Intrinsics.areEqual(this.LJ, c2369709Ae.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackgroundChangeParams(paramColor=");
        sb.append(this.LIZ);
        sb.append(", realColor=");
        sb.append(this.LIZIZ);
        sb.append(", changeWay=");
        sb.append(this.LIZJ);
        sb.append(", changeSource=");
        sb.append(this.LIZLLL);
        sb.append(", tabId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2369709Ae(Integer num, String changeWay, Integer num2, String str, String str2) {
        Intrinsics.checkNotNullParameter(changeWay, "changeWay");
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = changeWay;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
