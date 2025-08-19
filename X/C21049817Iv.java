package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Iv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21049817Iv {
    public final int LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final int LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21049817Iv)) {
            return false;
        }
        C21049817Iv c21049817Iv = (C21049817Iv) obj;
        return this.LIZ == c21049817Iv.LIZ && this.LIZIZ == c21049817Iv.LIZIZ && this.LIZJ == c21049817Iv.LIZJ && this.LIZLLL == c21049817Iv.LIZLLL && this.LJ == c21049817Iv.LJ && this.LJFF == c21049817Iv.LJFF && Intrinsics.areEqual(this.LJI, c21049817Iv.LJI) && Intrinsics.areEqual(this.LJII, c21049817Iv.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c21049817Iv.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c21049817Iv.LJIIIZ);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31;
        long j = this.LIZLLL;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        int iHashCode = (((((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJFF) * 31) + this.LJI.hashCode()) * 31;
        String str = this.LJII;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIIZ;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadingUserInfo(scene=");
        sb.append(this.LIZ);
        sb.append(", needAsk=");
        sb.append(this.LIZIZ);
        sb.append(", timeSum=");
        sb.append(this.LIZJ);
        sb.append(", channelId=");
        sb.append(this.LIZLLL);
        sb.append(", roomId=");
        sb.append(this.LJ);
        sb.append(", inviteType=");
        sb.append(this.LJFF);
        sb.append(", inviteUserId=");
        sb.append(this.LJI);
        sb.append(", secInviteUserId=");
        sb.append(this.LJII);
        sb.append(", gameText=");
        sb.append(this.LJIIIIZZ);
        sb.append(", innerDialogTitle=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21049817Iv(int i, boolean z, long j, long j2, int i2, String inviteUserId, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(inviteUserId, "inviteUserId");
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = 10;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = i2;
        this.LJI = inviteUserId;
        this.LJII = str;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = str3;
    }
}
