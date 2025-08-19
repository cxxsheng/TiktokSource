package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PU0, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PU0 {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PU0)) {
            return false;
        }
        C0PU0 c0pu0 = (C0PU0) obj;
        return Intrinsics.areEqual(this.LIZ, c0pu0.LIZ) && this.LIZIZ == c0pu0.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0pu0.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenInfo(source=");
        sb.append(this.LIZ);
        sb.append(", isAdjust=");
        sb.append(this.LIZIZ);
        sb.append(", tabName=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0PU0(String source, boolean z, String str) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
        this.LIZIZ = z;
        this.LIZJ = str;
    }
}
