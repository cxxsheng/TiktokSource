package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.16xt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20987816xt {
    public final int LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20987816xt)) {
            return false;
        }
        C20987816xt c20987816xt = (C20987816xt) obj;
        return this.LIZ == c20987816xt.LIZ && this.LIZIZ == c20987816xt.LIZIZ && this.LIZJ == c20987816xt.LIZJ && this.LIZLLL == c20987816xt.LIZLLL && Intrinsics.areEqual(this.LJ, c20987816xt.LJ) && Intrinsics.areEqual(this.LJFF, c20987816xt.LJFF) && Intrinsics.areEqual(this.LJI, c20987816xt.LJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (((i + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31;
        long j2 = this.LIZLLL;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.LJ;
        int iHashCode = (i3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PermitParams(scene=");
        sb.append(this.LIZ);
        sb.append(", channelId=");
        sb.append(this.LIZIZ);
        sb.append(", permitStatus=");
        sb.append(this.LIZJ);
        sb.append(", roomId=");
        sb.append(this.LIZLLL);
        sb.append(", applyUserId=");
        sb.append(this.LJ);
        sb.append(", applyAnchorSecId=");
        sb.append(this.LJFF);
        sb.append(", applyFromInteractId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C20988016xv LIZ() {
        long jLongValue;
        Long longOrNull;
        C20988016xv c20988016xv = new C20988016xv();
        c20988016xv.LJII(this.LIZIZ);
        c20988016xv.LJIIIIZZ(this.LIZJ);
        c20988016xv.LJIIIZ(this.LIZLLL);
        String str = this.LJ;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        c20988016xv.LJI(jLongValue);
        String str2 = this.LJFF;
        if (str2 == null) {
            str2 = "";
        }
        c20988016xv.LJIIJJI(str2);
        c20988016xv.LJIIJ(this.LIZ);
        return c20988016xv;
    }

    public C20987816xt(int i, String str, long j, String str2, long j2, int i2, String str3) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = i2;
        this.LIZLLL = j2;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
    }
}
