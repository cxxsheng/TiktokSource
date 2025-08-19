package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kTG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324830kTG {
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
        if (!(obj instanceof C1324830kTG)) {
            return false;
        }
        C1324830kTG c1324830kTG = (C1324830kTG) obj;
        return Intrinsics.areEqual(this.LIZ, c1324830kTG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1324830kTG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1324830kTG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1324830kTG.LIZLLL) && this.LJ == c1324830kTG.LJ && Intrinsics.areEqual(this.LJFF, c1324830kTG.LJFF);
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
        sb.append("PopupWindowConfig(imageUrl=");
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

    public C1324830kTG(String str, String str2, String str3) {
        AFLambdaS326S0000000_28 showDot = AFLambdaS326S0000000_28.get$arr$(388);
        Intrinsics.checkNotNullParameter(showDot, "showDot");
        this.LIZ = str;
        this.LIZIZ = null;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = false;
        this.LJFF = showDot;
    }
}
