package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mIW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1395050mIW {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final List<C0RDW> LIZLLL;
    public final List<C0RDW> LJ;
    public final Boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1395050mIW)) {
            return false;
        }
        C1395050mIW c1395050mIW = (C1395050mIW) obj;
        return this.LIZ == c1395050mIW.LIZ && this.LIZIZ == c1395050mIW.LIZIZ && this.LIZJ == c1395050mIW.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1395050mIW.LIZLLL) && Intrinsics.areEqual(this.LJ, c1395050mIW.LJ) && Intrinsics.areEqual(this.LJFF, c1395050mIW.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        Boolean bool = this.LJFF;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type: ");
        sb.append(this.LIZ);
        sb.append(", position: ");
        sb.append(this.LIZIZ);
        sb.append(", count: ");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1395050mIW(int i, int i2, int i3, List list, List list2) {
        this(i, i2, i3, list, list2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1395050mIW(int i, int i2, int i3, List<? extends C0RDW> oldIds, List<? extends C0RDW> newIds, Boolean bool) {
        Intrinsics.checkNotNullParameter(oldIds, "oldIds");
        Intrinsics.checkNotNullParameter(newIds, "newIds");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = oldIds;
        this.LJ = newIds;
        this.LJFF = bool;
    }
}
