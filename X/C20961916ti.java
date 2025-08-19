package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20961916ti {
    public final int LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20961916ti)) {
            return false;
        }
        C20961916ti c20961916ti = (C20961916ti) obj;
        return this.LIZ == c20961916ti.LIZ && this.LIZIZ == c20961916ti.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20961916ti.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20961916ti.LIZLLL) && Intrinsics.areEqual(this.LJ, c20961916ti.LJ) && this.LJFF == c20961916ti.LJFF && this.LJI == c20961916ti.LJI;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LIZJ;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31;
        long j2 = this.LJI;
        return iHashCode2 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KickOutParams(scene=");
        sb.append(this.LIZ);
        sb.append(", channelId=");
        sb.append(this.LIZIZ);
        sb.append(", toUserId=");
        sb.append(this.LIZJ);
        sb.append(", secToUserId=");
        sb.append(this.LIZLLL);
        sb.append(", reqSrc=");
        sb.append(this.LJ);
        sb.append(", kickOutSource=");
        sb.append(this.LJFF);
        sb.append(", toRoomId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20961916ti(int i, String str, long j, String str2, long j2, int i2, String reqSrc) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = reqSrc;
        this.LJFF = i2;
        this.LJI = j2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C20961916ti(int i, int i2, int i3, long j, long j2, String str, String str2, String str3) {
        long j3 = j2;
        this(i, str, j, str2, (i3 & 64) != 0 ? 0L : j3, (i3 & 32) != 0 ? 2 : i2, str3);
    }
}
