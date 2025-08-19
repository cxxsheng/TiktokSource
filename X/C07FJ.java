package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07FJ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07FJ {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final List<C07FK> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C07FJ)) {
            return false;
        }
        C07FJ c07fj = (C07FJ) obj;
        return this.LIZ == c07fj.LIZ && Intrinsics.areEqual(this.LIZIZ, c07fj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c07fj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c07fj.LIZLLL) && Intrinsics.areEqual(this.LJ, c07fj.LJ);
    }

    public final int hashCode() {
        int iHashCode = (((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        List<C07FK> list = this.LJ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectCenterEntranceModel(disable=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", entranceSchema=");
        sb.append(this.LIZLLL);
        sb.append(", items=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C07FJ(String icon, String title, String entranceSchema, List list, boolean z) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(entranceSchema, "entranceSchema");
        this.LIZ = z;
        this.LIZIZ = icon;
        this.LIZJ = title;
        this.LIZLLL = entranceSchema;
        this.LJ = list;
    }
}
