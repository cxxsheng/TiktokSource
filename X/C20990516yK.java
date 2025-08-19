package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16yK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20990516yK {
    public final int LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Boolean LJI;
    public final Integer LJII;
    public final C20990416yJ LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20990516yK)) {
            return false;
        }
        C20990516yK c20990516yK = (C20990516yK) obj;
        return this.LIZ == c20990516yK.LIZ && this.LIZIZ == c20990516yK.LIZIZ && this.LIZJ == c20990516yK.LIZJ && this.LIZLLL == c20990516yK.LIZLLL && Intrinsics.areEqual(this.LJ, c20990516yK.LJ) && Intrinsics.areEqual(this.LJFF, c20990516yK.LJFF) && Intrinsics.areEqual(this.LJI, c20990516yK.LJI) && Intrinsics.areEqual(this.LJII, c20990516yK.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20990516yK.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int iHashCode = (((((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31;
        String str = this.LJFF;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LJI;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.LJII;
        return ((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31) + this.LJIIIIZZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplyParams(scene=");
        sb.append(this.LIZ);
        sb.append(", channelId=");
        sb.append(this.LIZIZ);
        sb.append(", roomId=");
        sb.append(this.LIZJ);
        sb.append(", replyStats=");
        sb.append(this.LIZLLL);
        sb.append(", inviteUserId=");
        sb.append(this.LJ);
        sb.append(", secInviteUserId=");
        sb.append(this.LJFF);
        sb.append(", auto=");
        sb.append(this.LJI);
        sb.append(", multiPkMode=");
        sb.append(this.LJII);
        sb.append(", anchorParams=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C20990516yK(int i, long j, long j2, int i2, String str, String str2) {
        this(i, j, j2, i2, str, str2, null, null, new C20990416yJ(0));
    }

    public C20990516yK(int i, long j, long j2, int i2, String inviteUserId, String str, Boolean bool, Integer num, C20990416yJ anchorParams) {
        Intrinsics.checkNotNullParameter(inviteUserId, "inviteUserId");
        Intrinsics.checkNotNullParameter(anchorParams, "anchorParams");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i2;
        this.LJ = inviteUserId;
        this.LJFF = str;
        this.LJI = bool;
        this.LJII = num;
        this.LJIIIIZZ = anchorParams;
    }
}
