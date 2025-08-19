package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126820fJt {
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final Integer LJFF;
    public final Integer LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C1126820fJt() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1126820fJt)) {
            return false;
        }
        C1126820fJt c1126820fJt = (C1126820fJt) obj;
        return Intrinsics.areEqual(this.LIZ, c1126820fJt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1126820fJt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1126820fJt.LIZJ) && Float.compare(this.LIZLLL, c1126820fJt.LIZLLL) == 0 && Float.compare(this.LJ, c1126820fJt.LJ) == 0 && Intrinsics.areEqual(this.LJFF, c1126820fJt.LJFF) && Intrinsics.areEqual(this.LJI, c1126820fJt.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31;
        Integer num2 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJI;
        return iHashCode4 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UgIconData(iconUrl=");
        sb.append(this.LIZ);
        sb.append(", defaultIconDrawableId=");
        sb.append(this.LIZIZ);
        sb.append(", defaultIconColorHexString=");
        sb.append(this.LIZJ);
        sb.append(", defaultIconRotationX=");
        sb.append(this.LIZLLL);
        sb.append(", defaultIconRotationY=");
        sb.append(this.LJ);
        sb.append(", iconWidthDip=");
        sb.append(this.LJFF);
        sb.append(", iconHeightDip=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        String str = this.LIZ;
        if ((str == null || str.length() == 0) && this.LIZIZ == null) {
            return false;
        }
        return true;
    }

    public /* synthetic */ C1126820fJt(String str, Integer num, String str2, Integer num2, Integer num3, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2, 0.0f, 0.0f, (i & 32) != 0 ? null : num2, (i & 64) == 0 ? num3 : null);
    }

    public C1126820fJt(String str, Integer num, String str2, float f, float f2, Integer num2, Integer num3) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = f;
        this.LJ = f2;
        this.LJFF = num2;
        this.LJI = num3;
    }
}
