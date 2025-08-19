package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xsQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840150xsQ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1840150xsQ)) {
            return false;
        }
        C1840150xsQ c1840150xsQ = (C1840150xsQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1840150xsQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1840150xsQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1840150xsQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1840150xsQ.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickButtonInfo(afterClickButtonText=");
        sb.append(this.LIZ);
        sb.append(", lynxUpdateVerifyKey=");
        sb.append(this.LIZIZ);
        sb.append(", isLynxUpdateButton=");
        sb.append(this.LIZJ);
        sb.append(", clickedButtonDisable=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1840150xsQ() {
        this(null, null, null, null);
    }

    public C1840150xsQ(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
