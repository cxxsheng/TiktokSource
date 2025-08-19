package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EpO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297351EpO {
    public final boolean LIZ;
    public final C2297571Epk LIZIZ;
    public final C2297361EpP LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2297351EpO)) {
            return false;
        }
        C2297351EpO c2297351EpO = (C2297351EpO) obj;
        return this.LIZ == c2297351EpO.LIZ && Intrinsics.areEqual(this.LIZIZ, c2297351EpO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2297351EpO.LIZJ) && this.LIZLLL == c2297351EpO.LIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        C2297571Epk c2297571Epk = this.LIZIZ;
        return ((((i + (c2297571Epk == null ? 0 : c2297571Epk.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CodeBlockScrollableInfo(enableScroll=");
        sb.append(this.LIZ);
        sb.append(", scrollable=");
        sb.append(this.LIZIZ);
        sb.append(", scrollBarTheme=");
        sb.append(this.LIZJ);
        sb.append(", codeTextColor=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2297351EpO(boolean z, C2297571Epk c2297571Epk, C2297361EpP scrollBarTheme, int i) {
        Intrinsics.checkNotNullParameter(scrollBarTheme, "scrollBarTheme");
        this.LIZ = z;
        this.LIZIZ = c2297571Epk;
        this.LIZJ = scrollBarTheme;
        this.LIZLLL = i;
    }
}
