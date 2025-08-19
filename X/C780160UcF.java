package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UcF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780160UcF {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780160UcF)) {
            return false;
        }
        C780160UcF c780160UcF = (C780160UcF) obj;
        return this.LIZ == c780160UcF.LIZ && Intrinsics.areEqual(this.LIZIZ, c780160UcF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c780160UcF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c780160UcF.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        Integer num = this.LIZLLL;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrefPageParams(viewHolderHashCode=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(", holderClass=");
        sb.append(this.LIZJ);
        sb.append(", holderType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C780160UcF(int i, Integer num, String str, String holderClass) {
        Intrinsics.checkNotNullParameter(holderClass, "holderClass");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = holderClass;
        this.LIZLLL = num;
    }
}
