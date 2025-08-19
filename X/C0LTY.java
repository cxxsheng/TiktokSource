package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LTY, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LTY {
    public final boolean LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LTY)) {
            return false;
        }
        C0LTY c0lty = (C0LTY) obj;
        return this.LIZ == c0lty.LIZ && Intrinsics.areEqual(this.LIZIZ, c0lty.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SnapShotResult(isSuccess=");
        sb.append(this.LIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0LTY(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
