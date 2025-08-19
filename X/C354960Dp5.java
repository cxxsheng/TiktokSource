package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dp5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C354960Dp5 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public C354960Dp5() {
        this(NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C354960Dp5)) {
            return false;
        }
        C354960Dp5 c354960Dp5 = (C354960Dp5) obj;
        return this.LIZ == c354960Dp5.LIZ && this.LIZIZ == c354960Dp5.LIZIZ && Intrinsics.areEqual(this.LIZJ, c354960Dp5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c354960Dp5.LIZLLL) && Intrinsics.areEqual(this.LJ, c354960Dp5.LJ) && Intrinsics.areEqual(this.LJFF, c354960Dp5.LJFF) && Intrinsics.areEqual(this.LJI, c354960Dp5.LJI);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ErrorViewModel(showError=");
        sb.append(this.LIZ);
        sb.append(", showClose=");
        sb.append(this.LIZIZ);
        sb.append(", icon=");
        sb.append(this.LIZJ);
        sb.append(", title=");
        sb.append(this.LIZLLL);
        sb.append(", description=");
        sb.append(this.LJ);
        sb.append(", buttonText=");
        sb.append(this.LJFF);
        sb.append(", buttonAction=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C354960Dp5(int i) {
        this(null, null, null, null, null, false, false);
    }

    public C354960Dp5(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
    }
}
