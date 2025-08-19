package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bfH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986320bfH {
    public final boolean LIZ;
    public final C986250bfA LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C986320bfH)) {
            return false;
        }
        C986320bfH c986320bfH = (C986320bfH) obj;
        return this.LIZ == c986320bfH.LIZ && Intrinsics.areEqual(this.LIZIZ, c986320bfH.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C986250bfA c986250bfA = this.LIZIZ;
        return i + (c986250bfA == null ? 0 : c986250bfA.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Result(putSuccess=");
        sb.append(this.LIZ);
        sb.append(", previousCard=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C986320bfH(boolean z, C986250bfA c986250bfA) {
        this.LIZ = z;
        this.LIZIZ = c986250bfA;
    }
}
