package X;

import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1062860dej {
    public final CommentRoot<?> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final InterfaceC1062900den LIZLLL;
    public final long LJ;
    public Long LJFF;
    public final String LJI;
    public final boolean LJII;
    public Boolean LJIIIIZZ;
    public Integer LJIIIZ;
    public final boolean LJIIJ;

    public C1062860dej() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1062860dej)) {
            return false;
        }
        C1062860dej c1062860dej = (C1062860dej) obj;
        return Intrinsics.areEqual(this.LIZ, c1062860dej.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1062860dej.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1062860dej.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1062860dej.LIZLLL) && this.LJ == c1062860dej.LJ && Intrinsics.areEqual(this.LJFF, c1062860dej.LJFF) && Intrinsics.areEqual(this.LJI, c1062860dej.LJI) && this.LJII == c1062860dej.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1062860dej.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1062860dej.LJIIIZ) && this.LJIIJ == c1062860dej.LJIIJ;
    }

    public final int hashCode() {
        CommentRoot<?> commentRoot = this.LIZ;
        int iHashCode = (commentRoot == null ? 0 : commentRoot.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        InterfaceC1062900den interfaceC1062900den = this.LIZLLL;
        int iHashCode3 = interfaceC1062900den == null ? 0 : interfaceC1062900den.hashCode();
        long j = this.LJ;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Long l = this.LJFF;
        int iHashCode4 = (((((i + (l == null ? 0 : l.hashCode())) * 31) + this.LJI.hashCode()) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        Boolean bool = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.LJIIIZ;
        return ((iHashCode5 + (num != null ? num.hashCode() : 0)) * 31) + (this.LJIIJ ? 1231 : 1237);
    }

    public final String toString() {
        return "AtUserListMonitor(group=" + this.LIZ + ", enterFrom=" + this.LIZIZ + ", publishScene=" + this.LIZJ + ", presenter=" + this.LIZLLL + ", beginTime=" + this.LJ + ", endTime=" + this.LJFF + ", action=" + this.LJI + ", isLoadMore=" + this.LJII + ", isSuccess=" + this.LJIIIIZZ + ", error=" + this.LJIIIZ + ", isTimeout=" + this.LJIIJ + ')';
    }

    public C1062860dej(CommentRoot commentRoot, String str, String publishScene, InterfaceC1062900den interfaceC1062900den, long j, String action, boolean z) {
        Intrinsics.checkNotNullParameter(publishScene, "publishScene");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = commentRoot;
        this.LIZIZ = str;
        this.LIZJ = publishScene;
        this.LIZLLL = interfaceC1062900den;
        this.LJ = j;
        this.LJFF = null;
        this.LJI = action;
        this.LJII = z;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = false;
    }
}
