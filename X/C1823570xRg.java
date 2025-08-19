package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xRg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823570xRg {
    public final boolean LIZ;
    public final Boolean LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1823570xRg)) {
            return false;
        }
        C1823570xRg c1823570xRg = (C1823570xRg) obj;
        return this.LIZ == c1823570xRg.LIZ && Intrinsics.areEqual(this.LIZIZ, c1823570xRg.LIZIZ) && this.LIZJ == c1823570xRg.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1823570xRg.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Boolean bool = this.LIZIZ;
        return ((((i + (bool == null ? 0 : bool.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeviceState(enable=");
        sb.append(this.LIZ);
        sb.append(", preEnable=");
        sb.append(this.LIZIZ);
        sb.append(", scene=");
        sb.append(this.LIZJ);
        sb.append(", source=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1823570xRg(boolean z, Boolean bool, int i) {
        int i2;
        bool = (i & 2) != 0 ? null : bool;
        if ((i & 4) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        this(i2, bool, (i & 8) != 0 ? "" : null, z);
    }

    public C1823570xRg(int i, Boolean bool, String source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = z;
        this.LIZIZ = bool;
        this.LIZJ = i;
        this.LIZLLL = source;
    }
}
