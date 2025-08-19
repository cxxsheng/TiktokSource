package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZPW, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZPW {
    public final boolean LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ZPW)) {
            return false;
        }
        C0ZPW c0zpw = (C0ZPW) obj;
        return this.LIZ == c0zpw.LIZ && Intrinsics.areEqual(this.LIZIZ, c0zpw.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Integer num = this.LIZIZ;
        return i + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayConfig(forceUsePortrait=");
        sb.append(this.LIZ);
        sb.append(", scaleType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0ZPW() {
        this(false, null);
    }

    public C0ZPW(boolean z, Integer num) {
        this.LIZ = z;
        this.LIZIZ = num;
    }
}
