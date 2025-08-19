package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rsa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C713850Rsa {
    public final String LIZ;
    public Integer LIZIZ;
    public Integer LIZJ;
    public Integer LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public Float LJIIIIZZ;
    public Float LJIIIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C713850Rsa() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 1023);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C713850Rsa)) {
            return false;
        }
        C713850Rsa c713850Rsa = (C713850Rsa) obj;
        return Intrinsics.areEqual(this.LIZ, c713850Rsa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c713850Rsa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c713850Rsa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c713850Rsa.LIZLLL) && Intrinsics.areEqual(this.LJ, c713850Rsa.LJ) && Intrinsics.areEqual(this.LJFF, c713850Rsa.LJFF) && Intrinsics.areEqual(this.LJI, c713850Rsa.LJI) && Intrinsics.areEqual(this.LJII, c713850Rsa.LJII) && Intrinsics.areEqual((Object) this.LJIIIIZZ, (Object) c713850Rsa.LJIIIIZZ) && Intrinsics.areEqual((Object) this.LJIIIZ, (Object) c713850Rsa.LJIIIZ);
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
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Float f = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LJIIIZ;
        return iHashCode9 + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubTitleStyleParams(uuid=");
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
        sb.append(", initWidth=");
        sb.append(this.LJIIIIZZ);
        sb.append(", initHeight=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C713850Rsa(String str, Integer num, Integer num2, Integer num3, String str2, String str3, String str4, String str5, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : num3, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, null, null);
    }

    public C713850Rsa(String str, Integer num, Integer num2, Integer num3, String str2, String str3, String str4, String str5, Float f, Float f2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = f;
        this.LJIIIZ = f2;
    }

    public static C713850Rsa LIZ(C713850Rsa c713850Rsa, Integer num, Integer num2, Integer num3, String str, String str2, String str3, String str4, Float f, Float f2, int i) {
        String str5;
        Float f3 = f2;
        Float f4 = f;
        String str6 = str4;
        String str7 = str3;
        String str8 = str2;
        String str9 = str;
        Integer num4 = num3;
        Integer num5 = num2;
        Integer num6 = num;
        if ((i & 1) != 0) {
            str5 = c713850Rsa.LIZ;
        } else {
            str5 = null;
        }
        if ((i & 2) != 0) {
            num6 = c713850Rsa.LIZIZ;
        }
        if ((i & 4) != 0) {
            num5 = c713850Rsa.LIZJ;
        }
        if ((i & 8) != 0) {
            num4 = c713850Rsa.LIZLLL;
        }
        if ((i & 16) != 0) {
            str9 = c713850Rsa.LJ;
        }
        if ((i & 32) != 0) {
            str8 = c713850Rsa.LJFF;
        }
        if ((i & 64) != 0) {
            str7 = c713850Rsa.LJI;
        }
        if ((i & 128) != 0) {
            str6 = c713850Rsa.LJII;
        }
        if ((i & 256) != 0) {
            f4 = c713850Rsa.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            f3 = c713850Rsa.LJIIIZ;
        }
        return new C713850Rsa(str5, num6, num5, num4, str9, str8, str7, str6, f4, f3);
    }
}
