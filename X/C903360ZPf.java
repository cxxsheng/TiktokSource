package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZPf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903360ZPf {
    public final boolean LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C903360ZPf)) {
            return false;
        }
        C903360ZPf c903360ZPf = (C903360ZPf) obj;
        return this.LIZ == c903360ZPf.LIZ && Intrinsics.areEqual(this.LIZIZ, c903360ZPf.LIZIZ);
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

    public C903360ZPf(boolean z, Integer num) {
        this.LIZ = z;
        this.LIZIZ = num;
    }
}
