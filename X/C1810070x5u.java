package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.minigame.merge.bdp.service.share.MiniAppShareState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1810070x5u {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public boolean LIZLLL;
    public MiniAppShareState LJ;
    public final C1810030x5q LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1810070x5u)) {
            return false;
        }
        C1810070x5u c1810070x5u = (C1810070x5u) obj;
        return Intrinsics.areEqual(this.LIZ, c1810070x5u.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1810070x5u.LIZIZ) && this.LIZJ == c1810070x5u.LIZJ && this.LIZLLL == c1810070x5u.LIZLLL && this.LJ == c1810070x5u.LJ && Intrinsics.areEqual(this.LJFF, c1810070x5u.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int i = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        MiniAppShareState miniAppShareState = this.LJ;
        int iHashCode2 = (i + (miniAppShareState == null ? 0 : miniAppShareState.hashCode())) * 31;
        C1810030x5q c1810030x5q = this.LJFF;
        return iHashCode2 + (c1810030x5q != null ? c1810030x5q.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppShareTask(miniAppId=");
        sb.append(this.LIZ);
        sb.append(", shareId=");
        sb.append(this.LIZIZ);
        sb.append(", startTime=");
        sb.append(this.LIZJ);
        sb.append(", isBackToMiniApp=");
        sb.append(this.LIZLLL);
        sb.append(", shareState=");
        sb.append(this.LJ);
        sb.append(", shareResultHandler=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1810070x5u(String miniAppId, String shareId, long j, MiniAppShareState miniAppShareState, C1810030x5q c1810030x5q) {
        Intrinsics.checkNotNullParameter(miniAppId, "miniAppId");
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        this.LIZ = miniAppId;
        this.LIZIZ = shareId;
        this.LIZJ = j;
        this.LIZLLL = false;
        this.LJ = miniAppShareState;
        this.LJFF = c1810030x5q;
    }
}
