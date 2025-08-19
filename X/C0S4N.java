package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S4N, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S4N {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;

    /* JADX WARN: Multi-variable type inference failed */
    public C0S4N() {
        this(255, (Integer) null, (Integer) (0 == true ? 1 : 0), (Integer) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0S4N)) {
            return false;
        }
        C0S4N c0s4n = (C0S4N) obj;
        return Intrinsics.areEqual(this.LIZ, c0s4n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0s4n.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0s4n.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0s4n.LIZLLL) && Intrinsics.areEqual(this.LJ, c0s4n.LJ) && Intrinsics.areEqual(this.LJFF, c0s4n.LJFF) && Intrinsics.areEqual(this.LJI, c0s4n.LJI) && Intrinsics.areEqual(this.LJII, c0s4n.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubtitleStyle(uuid=");
        sb.append(this.LIZ);
        sb.append(", color=");
        sb.append(this.LIZIZ);
        sb.append(", bgMode=");
        sb.append(this.LIZJ);
        sb.append(", align=");
        sb.append(this.LIZLLL);
        sb.append(", fontId=");
        sb.append(this.LJ);
        sb.append(", fontType=");
        sb.append(this.LJFF);
        sb.append(", fontPath=");
        sb.append(this.LJI);
        sb.append(", content=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0S4N(Integer num, Integer num2, Integer num3, String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0S4N(int i, Integer num, Integer num2, Integer num3, String str, String str2, String str3, String str4) {
        String str5 = str4;
        String str6 = str3;
        String str7 = str2;
        Integer num4 = num3;
        Integer num5 = num2;
        Integer num6 = num;
        this((i & 2) != 0 ? null : num6, (i & 4) != 0 ? null : num5, (i & 8) != 0 ? null : num4, (i & 1) != 0 ? null : str, (i & 16) != 0 ? null : str7, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str5, (String) null);
    }
}
