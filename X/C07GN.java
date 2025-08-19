package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07GN, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07GN {
    public final boolean LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C07GN)) {
            return false;
        }
        C07GN c07gn = (C07GN) obj;
        return this.LIZ == c07gn.LIZ && Intrinsics.areEqual(this.LIZIZ, c07gn.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponInfoOnMorePanel(showEntrance=");
        sb.append(this.LIZ);
        sb.append(", jumpUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C07GN() {
        this(false, null);
    }

    public C07GN(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
