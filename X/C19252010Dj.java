package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Dj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19252010Dj {
    public final String LIZ;
    public final C19251910Di LIZIZ;

    public /* synthetic */ C19252010Dj() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19252010Dj)) {
            return false;
        }
        C19252010Dj c19252010Dj = (C19252010Dj) obj;
        return Intrinsics.areEqual(this.LIZ, c19252010Dj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19252010Dj.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C19251910Di c19251910Di = this.LIZIZ;
        return iHashCode + (c19251910Di == null ? 0 : c19251910Di.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadFullFeedConfig(requestPath=");
        sb.append(this.LIZ);
        sb.append(", skyLightConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19252010Dj(String requestPath, C19251910Di c19251910Di) {
        Intrinsics.checkNotNullParameter(requestPath, "requestPath");
        this.LIZ = requestPath;
        this.LIZIZ = c19251910Di;
    }
}
