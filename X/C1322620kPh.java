package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kPh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322620kPh {
    public final int LIZ;
    public final float[] LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1322620kPh)) {
            return false;
        }
        C1322620kPh c1322620kPh = (C1322620kPh) obj;
        return this.LIZ == c1322620kPh.LIZ && Intrinsics.areEqual(this.LIZIZ, c1322620kPh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1322620kPh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1322620kPh.LIZLLL) && Intrinsics.areEqual(this.LJ, c1322620kPh.LJ) && Intrinsics.areEqual(this.LJFF, c1322620kPh.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + Arrays.hashCode(this.LIZIZ)) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconViewModel(defaultImageResId=");
        sb.append(this.LIZ);
        sb.append(", corners=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", resChannel=");
        sb.append(this.LIZJ);
        sb.append(", videoDirName=");
        sb.append(this.LIZLLL);
        sb.append(", lottieDirName=");
        sb.append(this.LJ);
        sb.append(", imageName=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1322620kPh(int i, float[] corners, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(corners, "corners");
        this.LIZ = i;
        this.LIZIZ = corners;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
    }
}
