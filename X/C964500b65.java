package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b65, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964500b65 {
    public final boolean LIZ;
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964500b65)) {
            return false;
        }
        C964500b65 c964500b65 = (C964500b65) obj;
        return this.LIZ == c964500b65.LIZ && Intrinsics.areEqual(this.LIZIZ, c964500b65.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Long l = this.LIZIZ;
        return i + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishAnimParam(enable=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C964500b65(boolean z, Long l) {
        this.LIZ = z;
        this.LIZIZ = l;
    }
}
