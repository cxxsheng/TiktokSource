package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15eF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20611215eF {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final Function0<Boolean> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20611215eF)) {
            return false;
        }
        C20611215eF c20611215eF = (C20611215eF) obj;
        return Intrinsics.areEqual(this.LIZ, c20611215eF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20611215eF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20611215eF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20611215eF.LIZLLL) && this.LJ == c20611215eF.LJ && Intrinsics.areEqual(this.LJFF, c20611215eF.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return ((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CornerExtensionsOperationsItemConfigVO(imageUrl=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", itemType=");
        sb.append(this.LIZJ);
        sb.append(", text=");
        sb.append(this.LIZLLL);
        sb.append(", needBigDivider=");
        sb.append(this.LJ);
        sb.append(", showDot=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C20611215eF(String str) {
        this(null, null, "close_in_accessibility", str, AFLambdaS340S0000000_42.get$arr$(107), false);
    }

    public C20611215eF(String str, String str2, String str3, String str4, Function0 showDot, boolean z) {
        Intrinsics.checkNotNullParameter(showDot, "showDot");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = z;
        this.LJFF = showDot;
    }
}
