package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yKl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857720yKl {
    public final Integer LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1857720yKl)) {
            return false;
        }
        C1857720yKl c1857720yKl = (C1857720yKl) obj;
        return Intrinsics.areEqual(this.LIZ, c1857720yKl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1857720yKl.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectedResInfo(colorId=");
        sb.append(this.LIZ);
        sb.append(", resId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1857720yKl(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
