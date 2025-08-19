package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16nF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20921816nF {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20921816nF)) {
            return false;
        }
        C20921816nF c20921816nF = (C20921816nF) obj;
        return Intrinsics.areEqual(this.LIZ, c20921816nF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20921816nF.LIZIZ) && this.LIZJ == c20921816nF.LIZJ && this.LIZLLL == c20921816nF.LIZLLL && Intrinsics.areEqual(this.LJ, c20921816nF.LJ) && this.LJFF == c20921816nF.LJFF && this.LJI == c20921816nF.LJI;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str = this.LJ;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackgroundConfig(topBg=");
        sb.append(this.LIZ);
        sb.append(", bottomBg=");
        sb.append(this.LIZIZ);
        sb.append(", isTopAnim=");
        sb.append(this.LIZJ);
        sb.append(", isBottomAnim=");
        sb.append(this.LIZLLL);
        sb.append(", fullBg=");
        sb.append(this.LJ);
        sb.append(", needLeftBg=");
        sb.append(this.LJFF);
        sb.append(", needRightBg=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20921816nF(boolean z, boolean z2, boolean z3, boolean z4, String topBg, String bottomBg) {
        Intrinsics.checkNotNullParameter(topBg, "topBg");
        Intrinsics.checkNotNullParameter(bottomBg, "bottomBg");
        this.LIZ = topBg;
        this.LIZIZ = bottomBg;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = null;
        this.LJFF = z3;
        this.LJI = z4;
    }
}
