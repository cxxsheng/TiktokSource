package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853780XUn {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final Object LJFF;
    public String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C853780XUn)) {
            return false;
        }
        C853780XUn c853780XUn = (C853780XUn) obj;
        return Intrinsics.areEqual(this.LIZ, c853780XUn.LIZ) && this.LIZIZ == c853780XUn.LIZIZ && Intrinsics.areEqual(this.LIZJ, c853780XUn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c853780XUn.LIZLLL) && Intrinsics.areEqual(this.LJ, c853780XUn.LJ) && Intrinsics.areEqual(this.LJFF, c853780XUn.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        Long l = this.LJ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Object obj = this.LJFF;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DotStruct(type=");
        sb.append(this.LIZ);
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(", bubbleTxt=");
        sb.append(this.LIZJ);
        sb.append(", dotText=");
        sb.append(this.LIZLLL);
        sb.append(", timestamp=");
        sb.append(this.LJ);
        sb.append(", extra=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        String str = this.LIZ;
        int iHashCode = str.hashCode();
        if (iHashCode != -1378241396) {
            if (iHashCode != -1034364087) {
                if (iHashCode == 106845584 && str.equals("point")) {
                    return true;
                }
                return false;
            }
            if (str.equals("number") && this.LIZIZ > 0) {
                return true;
            }
            return false;
        }
        if (str.equals("bubble") && this.LIZJ.length() > 0) {
            return true;
        }
        return false;
    }

    public C853780XUn(String type, int i, String bubbleTxt, String dotText, Object obj, int i2) {
        i = (i2 & 2) != 0 ? 0 : i;
        bubbleTxt = (i2 & 4) != 0 ? "" : bubbleTxt;
        dotText = (i2 & 8) != 0 ? "" : dotText;
        obj = (i2 & 32) != 0 ? null : obj;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(bubbleTxt, "bubbleTxt");
        Intrinsics.checkNotNullParameter(dotText, "dotText");
        this.LIZ = type;
        this.LIZIZ = i;
        this.LIZJ = bubbleTxt;
        this.LIZLLL = dotText;
        this.LJ = null;
        this.LJFF = obj;
        this.LJI = "";
    }
}
