package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.16tj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20962016tj {
    public final int LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final String LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20962016tj)) {
            return false;
        }
        C20962016tj c20962016tj = (C20962016tj) obj;
        return this.LIZ == c20962016tj.LIZ && this.LIZIZ == c20962016tj.LIZIZ && this.LIZJ == c20962016tj.LIZJ && Intrinsics.areEqual(this.LIZLLL, c20962016tj.LIZLLL) && Intrinsics.areEqual(this.LJ, c20962016tj.LJ) && this.LJFF == c20962016tj.LJFF && Intrinsics.areEqual(this.LJI, c20962016tj.LJI) && Intrinsics.areEqual(this.LJII, c20962016tj.LJII);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.LIZLLL;
        int iHashCode = (i3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJFF) * 31) + this.LJI.hashCode()) * 31;
        String str3 = this.LJII;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CancelParams(scene=");
        sb.append(this.LIZ);
        sb.append(", channelId=");
        sb.append(this.LIZIZ);
        sb.append(", toRoomId=");
        sb.append(this.LIZJ);
        sb.append(", toUserId=");
        sb.append(this.LIZLLL);
        sb.append(", secToUserId=");
        sb.append(this.LJ);
        sb.append(", cancelType=");
        sb.append(this.LJFF);
        sb.append(", reqSrc=");
        sb.append(this.LJI);
        sb.append(", inviteeUserIds=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        boolean z;
        String str = this.LJII;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final C20962116tk LIZIZ() {
        long jLongValue;
        Long longOrNull;
        C20962116tk c20962116tk = new C20962116tk();
        c20962116tk.LJII(this.LIZIZ);
        c20962116tk.LJIIJJI(this.LIZJ);
        String str = this.LIZLLL;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        c20962116tk.LJIIL(jLongValue);
        String str2 = this.LJ;
        if (str2 == null) {
            str2 = "";
        }
        c20962116tk.LJIIJ(str2);
        c20962116tk.LJIIIZ(this.LIZ);
        c20962116tk.LJI(this.LJFF);
        c20962116tk.LJIIIIZZ(this.LJI);
        return c20962116tk;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C20962016tj(int i, String str, long j, String str2, long j2, int i2, String reqSrc) {
        this(j, j2, i, str, str2, reqSrc, null, i2);
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
    }

    public C20962016tj(long j, long j2, int i, String str, String str2, String reqSrc, String str3, int i2) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = i2;
        this.LJI = reqSrc;
        this.LJII = str3;
    }
}
