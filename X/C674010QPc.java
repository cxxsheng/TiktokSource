package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QPc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C674010QPc implements InterfaceC19675511ri {
    public final Integer LIZ;

    public C674010QPc() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C674010QPc) && Intrinsics.areEqual(this.LIZ, ((C674010QPc) obj).LIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailShowIntent(nothing=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C674010QPc(int i) {
        this.LIZ = 0;
    }
}
