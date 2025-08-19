package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M9G, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M9G {
    public final int LIZ;
    public final C0IFC LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0M9G)) {
            return false;
        }
        C0M9G c0m9g = (C0M9G) obj;
        return this.LIZ == c0m9g.LIZ && Intrinsics.areEqual(this.LIZIZ, c0m9g.LIZIZ) && this.LIZJ == c0m9g.LIZJ;
    }

    public final int hashCode() {
        return (((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0M9G(int i, C0IFC materialCursor, int i2) {
        Intrinsics.checkNotNullParameter(materialCursor, "materialCursor");
        this.LIZ = i;
        this.LIZIZ = materialCursor;
        this.LIZJ = i2;
    }
}
