package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16rY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20948516rY {
    public final int LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final C20962016tj LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20948516rY)) {
            return false;
        }
        C20948516rY c20948516rY = (C20948516rY) obj;
        return this.LIZ == c20948516rY.LIZ && this.LIZIZ == c20948516rY.LIZIZ && this.LIZJ == c20948516rY.LIZJ && Intrinsics.areEqual(this.LIZLLL, c20948516rY.LIZLLL) && this.LJ == c20948516rY.LJ && Intrinsics.areEqual(this.LJFF, c20948516rY.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.LIZLLL;
        return ((((i3 + (str == null ? 0 : str.hashCode())) * 31) + this.LJ) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CancelInviteSuccessEvent(scene=");
        sb.append(this.LIZ);
        sb.append(", channelId=");
        sb.append(this.LIZIZ);
        sb.append(", toRoomId=");
        sb.append(this.LIZJ);
        sb.append(", secToUserId=");
        sb.append(this.LIZLLL);
        sb.append(", cancelType=");
        sb.append(this.LJ);
        sb.append(", params=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20948516rY(int i, long j, long j2, String str, int i2, C20962016tj params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = str;
        this.LJ = i2;
        this.LJFF = params;
    }
}
