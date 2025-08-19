package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vYQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750870vYQ {
    public final int LIZ;
    public final int LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final C1855180yGf LJ;
    public final C1855180yGf LJFF;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1750870vYQ() {
        int i = 0;
        Integer num = null;
        this(i, i, num, num, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1750870vYQ)) {
            return false;
        }
        C1750870vYQ c1750870vYQ = (C1750870vYQ) obj;
        return this.LIZ == c1750870vYQ.LIZ && this.LIZIZ == c1750870vYQ.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1750870vYQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1750870vYQ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1750870vYQ.LJ) && Intrinsics.areEqual(this.LJFF, c1750870vYQ.LJFF);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Integer num = this.LIZJ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        C1855180yGf c1855180yGf = this.LJ;
        int iHashCode3 = (iHashCode2 + (c1855180yGf == null ? 0 : c1855180yGf.hashCode())) * 31;
        C1855180yGf c1855180yGf2 = this.LJFF;
        return iHashCode3 + (c1855180yGf2 != null ? c1855180yGf2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveActivityState(privateStatus=");
        sb.append(this.LIZ);
        sb.append(", groupStatus=");
        sb.append(this.LIZIZ);
        sb.append(", bizErrorCode=");
        sb.append(this.LIZJ);
        sb.append(", groupBizErrorCode=");
        sb.append(this.LIZLLL);
        sb.append(", privateActivityInfo=");
        sb.append(this.LJ);
        sb.append(", groupActivityInfo=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZIZ(boolean z) {
        if (z) {
            int i = this.LIZIZ;
            if (i != 2 && i != 5) {
                return false;
            }
        } else {
            int i2 = this.LIZ;
            if (i2 != 2 && i2 != 5) {
                return false;
            }
        }
        return true;
    }

    public /* synthetic */ C1750870vYQ(int i, int i2, Integer num, Integer num2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? null : num, (i3 & 8) != 0 ? null : num2, null, null);
    }

    public C1750870vYQ(int i, int i2, Integer num, Integer num2, C1855180yGf c1855180yGf, C1855180yGf c1855180yGf2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = c1855180yGf;
        this.LJFF = c1855180yGf2;
    }

    public static C1750870vYQ LIZ(C1750870vYQ c1750870vYQ, int i, int i2, Integer num, Integer num2, C1855180yGf c1855180yGf, C1855180yGf c1855180yGf2, int i3) {
        C1855180yGf c1855180yGf3 = c1855180yGf2;
        C1855180yGf c1855180yGf4 = c1855180yGf;
        Integer num3 = num2;
        Integer num4 = num;
        int i4 = i2;
        int i5 = i;
        if ((i3 & 1) != 0) {
            i5 = c1750870vYQ.LIZ;
        }
        if ((i3 & 2) != 0) {
            i4 = c1750870vYQ.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            num4 = c1750870vYQ.LIZJ;
        }
        if ((i3 & 8) != 0) {
            num3 = c1750870vYQ.LIZLLL;
        }
        if ((i3 & 16) != 0) {
            c1855180yGf4 = c1750870vYQ.LJ;
        }
        if ((i3 & 32) != 0) {
            c1855180yGf3 = c1750870vYQ.LJFF;
        }
        return new C1750870vYQ(i5, i4, num4, num3, c1855180yGf4, c1855180yGf3);
    }
}
