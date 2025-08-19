package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vTV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747820vTV {
    public final C1747810vTU LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1747820vTV)) {
            return false;
        }
        C1747820vTV c1747820vTV = (C1747820vTV) obj;
        return Intrinsics.areEqual(this.LIZ, c1747820vTV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1747820vTV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1747820vTV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1747820vTV.LIZLLL);
    }

    public final int hashCode() {
        C1747810vTU c1747810vTU = this.LIZ;
        int iHashCode = (c1747810vTU == null ? 0 : c1747810vTU.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreakPetBizData(petElfParenting=");
        sb.append(this.LIZ);
        sb.append(", petElfFullLevelIds=");
        sb.append(this.LIZIZ);
        sb.append(", petElfRemoveId=");
        sb.append(this.LIZJ);
        sb.append(", petElfWight=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1747820vTV() {
        this(null, null, null, null);
    }

    public final String LIZ() {
        C1747810vTU c1747810vTU = this.LIZ;
        if (c1747810vTU != null) {
            return c1747810vTU.LIZIZ();
        }
        return null;
    }

    public final String LIZIZ() {
        C1747810vTU c1747810vTU = this.LIZ;
        if (c1747810vTU != null) {
            return c1747810vTU.LIZJ();
        }
        return null;
    }

    public C1747820vTV(C1747810vTU c1747810vTU, String str, String str2, Integer num) {
        this.LIZ = c1747810vTU;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = num;
    }
}
