package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965000b6t extends AbstractC965010b6u {
    public final String LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965000b6t)) {
            return false;
        }
        C965000b6t c965000b6t = (C965000b6t) obj;
        return Intrinsics.areEqual(this.LIZ, c965000b6t.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965000b6t.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Text(text=");
        sb.append(this.LIZ);
        sb.append(", color=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C965000b6t(String text, Integer num) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = num;
    }
}
