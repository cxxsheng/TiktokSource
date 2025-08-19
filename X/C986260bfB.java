package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bfB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986260bfB {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final C986250bfA LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C986260bfB)) {
            return false;
        }
        C986260bfB c986260bfB = (C986260bfB) obj;
        return Intrinsics.areEqual(this.LIZ, c986260bfB.LIZ) && this.LIZIZ == c986260bfB.LIZIZ && this.LIZJ == c986260bfB.LIZJ && Intrinsics.areEqual(this.LIZLLL, c986260bfB.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31;
        C986250bfA c986250bfA = this.LIZLLL;
        return iHashCode + (c986250bfA == null ? 0 : c986250bfA.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Result(source=");
        sb.append(this.LIZ);
        sb.append(", isSuccess=");
        sb.append(this.LIZIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZJ);
        sb.append(", renderCard=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C986260bfB(String source, boolean z, int i, C986250bfA c986250bfA) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = c986250bfA;
    }
}
