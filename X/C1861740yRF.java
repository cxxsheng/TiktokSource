package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yRF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1861740yRF {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1861740yRF)) {
            return false;
        }
        C1861740yRF c1861740yRF = (C1861740yRF) obj;
        return Intrinsics.areEqual(this.LIZ, c1861740yRF.LIZ) && this.LIZIZ == c1861740yRF.LIZIZ && this.LIZJ == c1861740yRF.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1861740yRF.LIZLLL);
    }

    public final int hashCode() {
        return (((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode();
    }

    public C1861740yRF() {
        this("", 0, 0, "");
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[moduleName:");
        sb.append(this.LIZ);
        sb.append(", cellUnreadCount:");
        sb.append(this.LIZIZ);
        sb.append(", tabUnreadCount:");
        sb.append(this.LIZJ);
        sb.append("], groups:");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public C1861740yRF(String moduleName, int i, int i2, String groups) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(groups, "groups");
        this.LIZ = moduleName;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = groups;
    }
}
