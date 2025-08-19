package X;

import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16mN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20916416mN {
    public final long LIZ;
    public final IVoteSetting LIZIZ;
    public final IClientAttachedInfo LIZJ;

    public C20916416mN() {
        this(0L, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20916416mN)) {
            return false;
        }
        C20916416mN c20916416mN = (C20916416mN) obj;
        return this.LIZ == c20916416mN.LIZ && Intrinsics.areEqual(this.LIZIZ, c20916416mN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20916416mN.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        IVoteSetting iVoteSetting = this.LIZIZ;
        int iHashCode = (i + (iVoteSetting == null ? 0 : iVoteSetting.hashCode())) * 31;
        IClientAttachedInfo iClientAttachedInfo = this.LIZJ;
        return iHashCode + (iClientAttachedInfo != null ? iClientAttachedInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoteOpenData(duration=");
        sb.append(this.LIZ);
        sb.append(", voteSetting=");
        sb.append(this.LIZIZ);
        sb.append(", clientAttachedInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20916416mN(long j, IVoteSetting iVoteSetting, int i) {
        j = (i & 1) != 0 ? 300L : j;
        iVoteSetting = (i & 2) != 0 ? null : iVoteSetting;
        this.LIZ = j;
        this.LIZIZ = iVoteSetting;
        this.LIZJ = null;
    }
}
