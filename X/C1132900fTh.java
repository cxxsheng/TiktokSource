package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132900fTh {
    public final List<C1132940fTl> LIZ;
    public final C1126820fJt LIZIZ;
    public final Integer LIZJ;
    public final C1126820fJt LIZLLL;
    public final Integer LJ;
    public final boolean LJFF;
    public final C1133040fTv LJI;
    public final Integer LJII;

    public C1132900fTh() {
        this(null, null, null, null, null, false, null, null, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1132900fTh)) {
            return false;
        }
        C1132900fTh c1132900fTh = (C1132900fTh) obj;
        return Intrinsics.areEqual(this.LIZ, c1132900fTh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1132900fTh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1132900fTh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1132900fTh.LIZLLL) && Intrinsics.areEqual(this.LJ, c1132900fTh.LJ) && this.LJFF == c1132900fTh.LJFF && Intrinsics.areEqual(this.LJI, c1132900fTh.LJI) && Intrinsics.areEqual(this.LJII, c1132900fTh.LJII);
    }

    public final int hashCode() {
        List<C1132940fTl> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C1126820fJt c1126820fJt = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1126820fJt == null ? 0 : c1126820fJt.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        C1126820fJt c1126820fJt2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1126820fJt2 == null ? 0 : c1126820fJt2.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (((iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        C1133040fTv c1133040fTv = this.LJI;
        int iHashCode6 = (iHashCode5 + (c1133040fTv == null ? 0 : c1133040fTv.hashCode())) * 31;
        Integer num3 = this.LJII;
        return iHashCode6 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatTextData(textList=");
        sb.append(this.LIZ);
        sb.append(", leftIconData=");
        sb.append(this.LIZIZ);
        sb.append(", leftIconMarginDip=");
        sb.append(this.LIZJ);
        sb.append(", rightIconData=");
        sb.append(this.LIZLLL);
        sb.append(", rightIconMarginDip=");
        sb.append(this.LJ);
        sb.append(", includeFontPadding=");
        sb.append(this.LJFF);
        sb.append(", scrollNumberData=");
        sb.append(this.LJI);
        sb.append(", minTextWidthDip=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CharSequence LIZIZ() {
        List<C1132940fTl> list = this.LIZ;
        if (list != null) {
            return UIExtKt.LIZ(1.0f, list);
        }
        return null;
    }

    public final boolean LIZ() {
        C1126820fJt c1126820fJt;
        if (C1133240fUF.LIZ(this.LIZ) || ((c1126820fJt = this.LIZIZ) != null && c1126820fJt.LIZ())) {
            return true;
        }
        C1126820fJt c1126820fJt2 = this.LIZLLL;
        if (c1126820fJt2 != null && c1126820fJt2.LIZ()) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ(String str, String str2) {
        List<C1132940fTl> list;
        boolean z = false;
        if (str != null && str.length() != 0 && (list = this.LIZ) != null) {
            for (C1132940fTl c1132940fTl : list) {
                if (Intrinsics.areEqual(c1132940fTl.LJFF(), str) && !Intrinsics.areEqual(c1132940fTl.LIZJ(), str2)) {
                    c1132940fTl.LJII(str2);
                    z = true;
                }
            }
        }
        return z;
    }

    public C1132900fTh(List list, C1126820fJt c1126820fJt, Integer num, C1126820fJt c1126820fJt2, Integer num2, boolean z, C1133040fTv c1133040fTv, Integer num3, int i) {
        list = (i & 1) != 0 ? null : list;
        c1126820fJt = (i & 2) != 0 ? null : c1126820fJt;
        num = (i & 4) != 0 ? null : num;
        c1126820fJt2 = (i & 8) != 0 ? null : c1126820fJt2;
        num2 = (i & 16) != 0 ? null : num2;
        z = (i & 32) != 0 ? true : z;
        c1133040fTv = (i & 64) != 0 ? null : c1133040fTv;
        num3 = (i & 128) != 0 ? null : num3;
        this.LIZ = list;
        this.LIZIZ = c1126820fJt;
        this.LIZJ = num;
        this.LIZLLL = c1126820fJt2;
        this.LJ = num2;
        this.LJFF = z;
        this.LJI = c1133040fTv;
        this.LJII = num3;
    }
}
