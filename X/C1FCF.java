package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FCF, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FCF {
    public String LIZ;
    public Integer LIZIZ;
    public int[] LIZJ;
    public Integer LIZLLL;
    public Integer LJ;
    public Integer LJFF;
    public String LJI;
    public final Bitmap LJII;

    public C1FCF() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1FCF)) {
            return false;
        }
        C1FCF c1fcf = (C1FCF) obj;
        return Intrinsics.areEqual(this.LIZ, c1fcf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1fcf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1fcf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1fcf.LIZLLL) && Intrinsics.areEqual(this.LJ, c1fcf.LJ) && Intrinsics.areEqual(this.LJFF, c1fcf.LJFF) && Intrinsics.areEqual(this.LJI, c1fcf.LJI) && Intrinsics.areEqual(this.LJII, c1fcf.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        int[] iArr = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (iArr == null ? 0 : Arrays.hashCode(iArr))) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Bitmap bitmap = this.LJII;
        return iHashCode7 + (bitmap != null ? bitmap.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraDataSet(textFontName=");
        sb.append(this.LIZ);
        sb.append(", textBold=");
        sb.append(this.LIZIZ);
        sb.append(", textColorArray=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", textColor=");
        sb.append(this.LIZLLL);
        sb.append(", backgroundColor=");
        sb.append(this.LJ);
        sb.append(", backgroundRadius=");
        sb.append(this.LJFF);
        sb.append(", iconUrl=");
        sb.append(this.LJI);
        sb.append(", iconRes=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1FCF(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
    }
}
