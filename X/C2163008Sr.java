package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Sr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2163008Sr {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final Integer LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C2163008Sr() {
        String str = null;
        this(0, str, str, str, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2163008Sr)) {
            return false;
        }
        C2163008Sr c2163008Sr = (C2163008Sr) obj;
        return Intrinsics.areEqual(this.LIZ, c2163008Sr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2163008Sr.LIZIZ) && this.LIZJ == c2163008Sr.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2163008Sr.LIZLLL) && Intrinsics.areEqual(this.LJ, c2163008Sr.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJ;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiscountLabelVO(tag=");
        sb.append(this.LIZ);
        sb.append(", tagHeader=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(", id=");
        sb.append(this.LIZLLL);
        sb.append(", uiType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2163008Sr(String str, String str2, int i, String str3, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = str3;
        this.LJ = num;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C2163008Sr(int i, String str, String str2, String str3, int i2) {
        Integer num;
        int i3 = i;
        String str4 = str2;
        String str5 = (i2 & 1) != 0 ? "" : str;
        str4 = (i2 & 2) != 0 ? "" : str4;
        i3 = (i2 & 4) != 0 ? 1 : i3;
        String str6 = (i2 & 8) == 0 ? str3 : "";
        if ((i2 & 16) != 0) {
            num = 0;
        } else {
            num = null;
        }
        this(str5, str4, i3, str6, num);
    }
}
