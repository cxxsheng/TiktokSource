package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o9v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466600o9v {
    public final List<C1475170oNk> LIZ;
    public final List<C1475160oNj> LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final List<Integer> LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1466600o9v)) {
            return false;
        }
        C1466600o9v c1466600o9v = (C1466600o9v) obj;
        return Intrinsics.areEqual(this.LIZ, c1466600o9v.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1466600o9v.LIZIZ) && this.LIZJ == c1466600o9v.LIZJ && this.LIZLLL == c1466600o9v.LIZLLL && Intrinsics.areEqual(this.LJ, c1466600o9v.LJ) && Intrinsics.areEqual(this.LJFF, c1466600o9v.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        List<Integer> list = this.LJ;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameScopeInfo(info=");
        sb.append(this.LIZ);
        sb.append(", domainList=");
        sb.append(this.LIZIZ);
        sb.append(", disableInteractIm=");
        sb.append(this.LIZJ);
        sb.append(", blockConsumeList=");
        sb.append(this.LIZLLL);
        sb.append(", supportLiveSceneList=");
        sb.append(this.LJ);
        sb.append(", gameType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1466600o9v(String gameType, boolean z, boolean z2, List info, List domainList, List list) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(domainList, "domainList");
        Intrinsics.checkNotNullParameter(gameType, "gameType");
        this.LIZ = info;
        this.LIZIZ = domainList;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = list;
        this.LJFF = gameType;
    }
}
