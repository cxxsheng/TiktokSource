package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pmw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529230pmw {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1529230pmw)) {
            return false;
        }
        C1529230pmw c1529230pmw = (C1529230pmw) obj;
        return Intrinsics.areEqual(this.LIZ, c1529230pmw.LIZ) && this.LIZIZ == c1529230pmw.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1529230pmw.LIZJ) && this.LIZLLL == c1529230pmw.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        return ((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{file:");
        sb.append(this.LIZ);
        sb.append(",duration:");
        sb.append(this.LIZIZ);
        sb.append(",from:");
        sb.append(this.LIZJ);
        sb.append("},is_disabled=");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public C1529230pmw(String fileName, long j, String from, boolean z) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = fileName;
        this.LIZIZ = j;
        this.LIZJ = from;
        this.LIZLLL = z;
    }
}
