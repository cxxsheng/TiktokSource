package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02l5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C722002l5 {
    public static final C722002l5 LJ = new C722002l5(0);
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final List<String> LIZLLL;

    public C722002l5() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C722002l5)) {
            return false;
        }
        C722002l5 c722002l5 = (C722002l5) obj;
        return this.LIZ == c722002l5.LIZ && this.LIZIZ == c722002l5.LIZIZ && this.LIZJ == c722002l5.LIZJ && Intrinsics.areEqual(this.LIZLLL, c722002l5.LIZLLL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        ?? r02 = this.LIZIZ;
        int i2 = r02;
        if (r02 != 0) {
            i2 = 1;
        }
        int i3 = (((i + i2) * 31) + (this.LIZJ ? 1 : 0)) * 31;
        List<String> list = this.LIZLLL;
        return i3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"useFFF\"=");
        sb.append(this.LIZ);
        sb.append(",\"enableSelectCache\"=");
        sb.append(this.LIZIZ);
        sb.append(",\"useRuleFFF\"=");
        sb.append(this.LIZJ);
        sb.append(", \"reportParams\":");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C722002l5(int i) {
        this(false, false, false, null);
    }

    public C722002l5(boolean z, boolean z2, boolean z3, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = list;
    }
}
