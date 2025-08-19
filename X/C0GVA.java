package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GVA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GVA {
    public final int LIZ;
    public final List<C421110GWk> LIZIZ;
    public final List<C421110GWk> LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GVA)) {
            return false;
        }
        C0GVA c0gva = (C0GVA) obj;
        return this.LIZ == c0gva.LIZ && Intrinsics.areEqual(this.LIZIZ, c0gva.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gva.LIZJ) && this.LIZLLL == c0gva.LIZLLL;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<C421110GWk> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<C421110GWk> list2 = this.LIZJ;
        return ((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomKeywordsToBeModified(id=");
        sb.append(this.LIZ);
        sb.append(", keywordsToBeRemoved=");
        sb.append(this.LIZIZ);
        sb.append(", keywordsToBeAdded=");
        sb.append(this.LIZJ);
        sb.append(", currentSelectedKeywordsCount=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GVA(int i, int i2, List list, List list2) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = i2;
    }
}
