package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cIN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1010560cIN {
    public final int LIZ = R.drawable.__res_0x7f084a6c;
    public final int LIZIZ = R.drawable.__res_0x7f084a6d;
    public final int LIZJ = R.drawable.__res_0x7f084a65;
    public final int LIZLLL = R.drawable.__res_0x7f084a63;
    public final int LJ = R.drawable.__res_0x7f084a64;
    public final int LJFF = -1;
    public final int LJI = R.color.__res_0x7f0614d9;
    public final String LJII = "nearby_resource_feeds_shop_card";
    public final String LJIIIIZZ = null;
    public final String LJIIIZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1010560cIN)) {
            return false;
        }
        C1010560cIN c1010560cIN = (C1010560cIN) obj;
        return this.LIZ == c1010560cIN.LIZ && this.LIZIZ == c1010560cIN.LIZIZ && this.LIZJ == c1010560cIN.LIZJ && this.LIZLLL == c1010560cIN.LIZLLL && this.LJ == c1010560cIN.LJ && this.LJFF == c1010560cIN.LJFF && this.LJI == c1010560cIN.LJI && Intrinsics.areEqual(this.LJII, c1010560cIN.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1010560cIN.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1010560cIN.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII.hashCode()) * 31;
        String str = this.LJIIIIZZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIZ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiMallCardTheme(tagMallDrawableRes=");
        sb.append(this.LIZ);
        sb.append(", tagStreetDrawableRes=");
        sb.append(this.LIZIZ);
        sb.append(", tagIconDrawableRes=");
        sb.append(this.LIZJ);
        sb.append(", fallbackBgDrawableRes=");
        sb.append(this.LIZLLL);
        sb.append(", moreBtnBgDrawableRes=");
        sb.append(this.LJ);
        sb.append(", moreBtnArrowDrawableRes=");
        sb.append(this.LJFF);
        sb.append(", moreBtnTextColor=");
        sb.append(this.LJI);
        sb.append(", geckoResChannel=");
        sb.append(this.LJII);
        sb.append(", listBgPath=");
        sb.append(this.LJIIIIZZ);
        sb.append(", locationBitmapPath=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
