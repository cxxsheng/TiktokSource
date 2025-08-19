package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12TZ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12TZ {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12TZ)) {
            return false;
        }
        C12TZ c12tz = (C12TZ) obj;
        return this.LIZ == c12tz.LIZ && Intrinsics.areEqual(this.LIZIZ, c12tz.LIZIZ);
    }

    public final int hashCode() {
        return (this.LIZ * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[errCode:");
        sb.append(this.LIZ);
        sb.append(", errMsg:");
        sb.append(this.LIZIZ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C12TZ(int i, String errMsg) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.LIZ = i;
        this.LIZIZ = errMsg;
    }
}
