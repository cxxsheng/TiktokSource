package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fZg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1136610fZg {
    public final boolean LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1136610fZg)) {
            return false;
        }
        C1136610fZg c1136610fZg = (C1136610fZg) obj;
        return this.LIZ == c1136610fZg.LIZ && Intrinsics.areEqual(this.LIZIZ, c1136610fZg.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StartCountBean(startCount=");
        sb.append(this.LIZ);
        sb.append(", aid=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1136610fZg(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
