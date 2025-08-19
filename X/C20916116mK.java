package X;

import com.bytedance.android.live.revlink.impl.mergepk.params.BattleInviteType;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16mK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20916116mK {
    public final BattleInviteType LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final long LJ;
    public final IClientAttachedInfo LJFF;
    public final long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20916116mK)) {
            return false;
        }
        C20916116mK c20916116mK = (C20916116mK) obj;
        return this.LIZ == c20916116mK.LIZ && this.LIZIZ == c20916116mK.LIZIZ && this.LIZJ == c20916116mK.LIZJ && this.LIZLLL == c20916116mK.LIZLLL && this.LJ == c20916116mK.LJ && Intrinsics.areEqual(this.LJFF, c20916116mK.LJFF) && this.LJI == c20916116mK.LJI;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31;
        int i2 = this.LIZLLL ? 1231 : 1237;
        long j2 = this.LJ;
        int i3 = (((i + i2) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        IClientAttachedInfo iClientAttachedInfo = this.LJFF;
        int iHashCode2 = iClientAttachedInfo == null ? 0 : iClientAttachedInfo.hashCode();
        long j3 = this.LJI;
        return ((i3 + iHashCode2) * 31) + ((int) (j3 ^ (j3 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonParams(inviteType=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", multiPkMode=");
        sb.append(this.LIZJ);
        sb.append(", isOnceMore=");
        sb.append(this.LIZLLL);
        sb.append(", decideDuration=");
        sb.append(this.LJ);
        sb.append(", clientAttachedInfo=");
        sb.append(this.LJFF);
        sb.append(", activityType=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20916116mK(BattleInviteType inviteType, long j, int i, boolean z, long j2, IClientAttachedInfo iClientAttachedInfo, int i2) {
        inviteType = (i2 & 1) != 0 ? BattleInviteType.UNKNOWN : inviteType;
        i = (i2 & 4) != 0 ? 0 : i;
        z = (i2 & 8) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(inviteType, "inviteType");
        this.LIZ = inviteType;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = z;
        this.LJ = j2;
        this.LJFF = iClientAttachedInfo;
        this.LJI = 0L;
    }
}
