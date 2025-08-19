package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UXx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778220UXx {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final C1694340u5F LIZLLL;
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C778220UXx)) {
            return false;
        }
        C778220UXx c778220UXx = (C778220UXx) obj;
        return Intrinsics.areEqual(this.LIZ, c778220UXx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c778220UXx.LIZIZ) && this.LIZJ == c778220UXx.LIZJ && Intrinsics.areEqual(this.LIZLLL, c778220UXx.LIZLLL) && Intrinsics.areEqual(this.LJ, c778220UXx.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        C1694340u5F c1694340u5F = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c1694340u5F == null ? 0 : c1694340u5F.hashCode())) * 31;
        Integer num = this.LJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenEntBillData(schema=");
        sb.append(this.LIZ);
        sb.append(", tag=");
        sb.append(this.LIZIZ);
        sb.append(", currencyType=");
        sb.append(this.LIZJ);
        sb.append(", currentOrderPayRes=");
        sb.append(this.LIZLLL);
        sb.append(", forceShowValue=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C778220UXx(String schema, String tag, int i, C1694340u5F c1694340u5F, Integer num) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = schema;
        this.LIZIZ = tag;
        this.LIZJ = i;
        this.LIZLLL = c1694340u5F;
        this.LJ = num;
    }
}
