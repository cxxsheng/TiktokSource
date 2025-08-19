package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0drr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1071000drr {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public final TextExtraStruct LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1071000drr)) {
            return false;
        }
        C1071000drr c1071000drr = (C1071000drr) obj;
        return this.LIZ == c1071000drr.LIZ && Intrinsics.areEqual(this.LIZIZ, c1071000drr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1071000drr.LIZJ) && this.LIZLLL == c1071000drr.LIZLLL && Intrinsics.areEqual(this.LJ, c1071000drr.LJ) && Intrinsics.areEqual(this.LJFF, c1071000drr.LJFF) && this.LJI == c1071000drr.LJI && Intrinsics.areEqual(this.LJII, c1071000drr.LJII);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJI) * 31;
        TextExtraStruct textExtraStruct = this.LJII;
        return iHashCode4 + (textExtraStruct != null ? textExtraStruct.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionSpanParam(color=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", id=");
        sb.append(this.LIZJ);
        sb.append(", type=");
        sb.append(this.LIZLLL);
        sb.append(", atUserType=");
        sb.append(this.LJ);
        sb.append(", secid=");
        sb.append(this.LJFF);
        sb.append(", followStatus=");
        sb.append(this.LJI);
        sb.append(", textExtra=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1071000drr(int i, int i2, int i3, String str, String str2, String str3, String str4) {
        this(i, str, str2, i2, str3, str4, i3, null);
    }

    public C1071000drr(int i, String str, String str2, int i2, String str3, String str4, int i3, TextExtraStruct textExtraStruct) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = i3;
        this.LJII = textExtraStruct;
    }
}
