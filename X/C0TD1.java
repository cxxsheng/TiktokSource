package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TD1, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TD1 {
    public final int LIZ;
    public final Object LIZIZ;

    public C0TD1() {
        this(0, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TD1)) {
            return false;
        }
        C0TD1 c0td1 = (C0TD1) obj;
        return this.LIZ == c0td1.LIZ && Intrinsics.areEqual(this.LIZIZ, c0td1.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Object obj = this.LIZIZ;
        return i + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QuickPublishEvent(type=");
        sb.append(this.LIZ);
        sb.append(", payload=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0TD1(int i, int i2) {
        this.LIZ = (i2 & 1) != 0 ? -1 : i;
        this.LIZIZ = null;
    }
}
