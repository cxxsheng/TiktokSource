package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZER, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZER {
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ZER)) {
            return false;
        }
        C0ZER c0zer = (C0ZER) obj;
        return Intrinsics.areEqual(this.LIZ, c0zer.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0zer.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0zer.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0zer.LIZLLL) && Intrinsics.areEqual(this.LJ, c0zer.LJ) && Intrinsics.areEqual(this.LJFF, c0zer.LJFF) && Intrinsics.areEqual(this.LJI, c0zer.LJI);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.LJI;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardInfo(card_data_type=");
        sb.append(this.LIZ);
        sb.append(", card_render_type=");
        sb.append(this.LIZIZ);
        sb.append(", card_data_id=");
        sb.append(this.LIZJ);
        sb.append(", card_render_id=");
        sb.append(this.LIZLLL);
        sb.append(", business_id=");
        sb.append(this.LJ);
        sb.append(", container_id=");
        sb.append(this.LJFF);
        sb.append(", card_position=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0ZER(Integer num, String str, String str2, String str3, String str4, String str5, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = num2;
    }
}
