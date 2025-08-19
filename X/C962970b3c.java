package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962970b3c {
    public final boolean LIZ;
    public final List<Integer> LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public C962970b3c() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C962970b3c)) {
            return false;
        }
        C962970b3c c962970b3c = (C962970b3c) obj;
        return this.LIZ == c962970b3c.LIZ && Intrinsics.areEqual(this.LIZIZ, c962970b3c.LIZIZ) && this.LIZJ == c962970b3c.LIZJ && this.LIZLLL == c962970b3c.LIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        List<Integer> list = this.LIZIZ;
        return ((((i + (list == null ? 0 : list.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScalpelRemoteDumpConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", func=");
        sb.append(this.LIZIZ);
        sb.append(", ddl=");
        sb.append(this.LIZJ);
        sb.append(", saveMaxSize=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C962970b3c(int i) {
        this(false, null, 3, 5);
    }

    public C962970b3c(boolean z, List<Integer> list, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
