package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Sc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20564315Sc extends C20564715Sg {
    public final String LJIILJJIL;
    public final long LJIILL;
    public final List<String> LJIILLIIL;
    public final int LJIIZILJ;
    public final List<String> LJIJ;
    public final int LJIJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20564315Sc)) {
            return false;
        }
        C20564315Sc c20564315Sc = (C20564315Sc) obj;
        return Intrinsics.areEqual(this.LJIILJJIL, c20564315Sc.LJIILJJIL) && this.LJIILL == c20564315Sc.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, c20564315Sc.LJIILLIIL) && this.LJIIZILJ == c20564315Sc.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c20564315Sc.LJIJ) && this.LJIJI == c20564315Sc.LJIJI;
    }

    public final int hashCode() {
        int iHashCode = this.LJIILJJIL.hashCode() * 31;
        long j = this.LJIILL;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        List<String> list = this.LJIILLIIL;
        int iHashCode2 = (((i + (list == null ? 0 : list.hashCode())) * 31) + this.LJIIZILJ) * 31;
        List<String> list2 = this.LJIJ;
        return ((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.LJIJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductCommentRequestParams(fromScene=");
        sb.append(this.LJIILJJIL);
        sb.append(", fromKolId=");
        sb.append(this.LJIILL);
        sb.append(", skuSpecName=");
        sb.append(this.LJIILLIIL);
        sb.append(", isSimilarData=");
        sb.append(this.LJIIZILJ);
        sb.append(", topCommentIds=");
        sb.append(this.LJIJ);
        sb.append(", showOrderStat=");
        sb.append(this.LJIJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20564315Sc() {
        this("", 0L, null, 0, null, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20564315Sc(String fromScene, long j, List<String> list, int i, List<String> list2, int i2) {
        super(null);
        Intrinsics.checkNotNullParameter(fromScene, "fromScene");
        this.LJIILJJIL = fromScene;
        this.LJIILL = j;
        this.LJIILLIIL = list;
        this.LJIIZILJ = i;
        this.LJIJ = list2;
        this.LJIJI = i2;
    }
}
