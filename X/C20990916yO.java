package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16yO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20990916yO {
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
        if (!(obj instanceof C20990916yO)) {
            return false;
        }
        C20990916yO c20990916yO = (C20990916yO) obj;
        return this.LIZ == c20990916yO.LIZ && this.LIZIZ == c20990916yO.LIZIZ && this.LIZJ == c20990916yO.LIZJ && Intrinsics.areEqual(this.LIZLLL, c20990916yO.LIZLLL) && Intrinsics.areEqual(this.LJ, c20990916yO.LJ) && this.LJFF == c20990916yO.LJFF && Intrinsics.areEqual(this.LJI, c20990916yO.LJI) && Intrinsics.areEqual(this.LJII, c20990916yO.LJII);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int iHashCode = (((((((((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31) + this.LJI.hashCode()) * 31;
        String str = this.LJII;
        return iHashCode + (str == null ? 0 : str.hashCode());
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C20990916yO(int i, String toUserId, long j, String secToUserId, long j2, int i2, String reqSrc) {
        this(j, j2, i, toUserId, secToUserId, reqSrc, null, i2);
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
    }

    public C20990916yO(long j, long j2, int i, String toUserId, String secToUserId, String reqSrc, String str, int i2) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = toUserId;
        this.LJ = secToUserId;
        this.LJFF = i2;
        this.LJI = reqSrc;
        this.LJII = str;
    }
}
