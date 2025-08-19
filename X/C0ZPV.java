package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZPV, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZPV {
    public final boolean LIZ = false;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ZPV)) {
            return false;
        }
        C0ZPV c0zpv = (C0ZPV) obj;
        return this.LIZ == c0zpv.LIZ && Intrinsics.areEqual(this.LIZIZ, c0zpv.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Integer num = this.LIZIZ;
        return i + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PkProgressBarOption(transForPkBar=");
        sb.append(this.LIZ);
        sb.append(", pkBarHeight=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0ZPV(Integer num) {
        this.LIZIZ = num;
    }
}
