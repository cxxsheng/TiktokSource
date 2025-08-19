package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F8P, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F8P extends C0F8M {
    public final int hashCode() {
        return (((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoundedCornerShape(topStart = ");
        sb.append(this.LIZ);
        sb.append(", topEnd = ");
        sb.append(this.LIZIZ);
        sb.append(", bottomEnd = ");
        sb.append(this.LIZJ);
        sb.append(", bottomStart = ");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0F8P)) {
            return false;
        }
        C0F8M c0f8m = (C0F8M) obj;
        if (Intrinsics.areEqual(this.LIZ, c0f8m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0f8m.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0f8m.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0f8m.LIZLLL)) {
            return true;
        }
        return false;
    }

    public C0F8P(C0F8Y c0f8y, C0F8Y c0f8y2, C0F8Y c0f8y3, C0F8Y c0f8y4) {
        super(c0f8y, c0f8y2, c0f8y3, c0f8y4);
    }
}
