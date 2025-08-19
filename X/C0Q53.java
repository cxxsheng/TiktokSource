package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q53, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q53 {
    public final C0Q55 LIZ;
    public final C0Q56 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Q53)) {
            return false;
        }
        C0Q53 c0q53 = (C0Q53) obj;
        return Intrinsics.areEqual(this.LIZ, c0q53.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0q53.LIZIZ);
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C0Q53(C0Q55 position, C0Q56 size) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(size, "size");
        this.LIZ = position;
        this.LIZIZ = size;
    }
}
