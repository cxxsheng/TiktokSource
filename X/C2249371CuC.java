package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249371CuC {

    @SerializedName("live_card_bottom_type")
    public int LIZ;

    @SerializedName("benefit_info")
    public C0AZ4 LIZIZ;

    @SerializedName("product_info")
    public C2262208mv LIZJ;

    @SerializedName("life_product_info")
    public C409400Fuh LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2249371CuC)) {
            return false;
        }
        C2249371CuC c2249371CuC = (C2249371CuC) obj;
        return this.LIZ == c2249371CuC.LIZ && Intrinsics.areEqual(this.LIZIZ, c2249371CuC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2249371CuC.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2249371CuC.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C0AZ4 c0az4 = this.LIZIZ;
        int iHashCode = (i + (c0az4 == null ? 0 : c0az4.hashCode())) * 31;
        C2262208mv c2262208mv = this.LIZJ;
        int iHashCode2 = (iHashCode + (c2262208mv == null ? 0 : c2262208mv.hashCode())) * 31;
        C409400Fuh c409400Fuh = this.LIZLLL;
        return iHashCode2 + (c409400Fuh != null ? c409400Fuh.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCardInfo(liveCardBottomType=");
        sb.append(this.LIZ);
        sb.append(", benefitInfo=");
        sb.append(this.LIZIZ);
        sb.append(", productInfo=");
        sb.append(this.LIZJ);
        sb.append(", lifeProductInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0AZ4 LIZ() {
        return this.LIZIZ;
    }

    public final C409400Fuh LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final C2262208mv LJFF() {
        return this.LIZJ;
    }

    public C2249371CuC() {
        this(0, null, null, null);
    }

    public final String LIZLLL() {
        Integer numLIZ;
        int i = this.LIZ;
        if (i != 1) {
            if (i == 2 && this.LIZJ != null) {
                return "product";
            }
            return "other";
        }
        C0AZ4 c0az4 = this.LIZIZ;
        if (c0az4 != null && (numLIZ = c0az4.LIZ()) != null) {
            if (numLIZ.intValue() != 1 && numLIZ.intValue() != 2 && numLIZ.intValue() != 3 && numLIZ.intValue() != 4 && numLIZ.intValue() != 5 && numLIZ.intValue() != 6 && numLIZ.intValue() != 7) {
                if (numLIZ.intValue() != 8 && numLIZ.intValue() != 9) {
                    if (numLIZ.intValue() == 10) {
                        return "lottery";
                    }
                    return "other";
                }
                return "redpackage";
            }
            return "coupon";
        }
        return "other";
    }

    public final String LJ() {
        Integer numLIZ;
        int i = this.LIZ;
        if (i != 1) {
            if (i == 2 && this.LIZJ != null) {
                return "product_info";
            }
            return "";
        }
        C0AZ4 c0az4 = this.LIZIZ;
        if (c0az4 != null && (numLIZ = c0az4.LIZ()) != null) {
            if (numLIZ.intValue() != 1 && numLIZ.intValue() != 2 && numLIZ.intValue() != 3 && numLIZ.intValue() != 4 && numLIZ.intValue() != 5 && numLIZ.intValue() != 6 && numLIZ.intValue() != 7) {
                if (numLIZ.intValue() != 8 && numLIZ.intValue() != 9) {
                    if (numLIZ.intValue() == 10) {
                        return "lucky_bag";
                    }
                    return "";
                }
                return "red_envelope";
            }
            return "coupon";
        }
        return "";
    }

    public C2249371CuC(int i, C0AZ4 c0az4, C2262208mv c2262208mv, C409400Fuh c409400Fuh) {
        this.LIZ = i;
        this.LIZIZ = c0az4;
        this.LIZJ = c2262208mv;
        this.LIZLLL = c409400Fuh;
    }
}
