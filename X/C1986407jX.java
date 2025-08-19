package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07jX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1986407jX {
    public final Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1986407jX) && Intrinsics.areEqual(this.LIZ, ((C1986407jX) obj).LIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgWindowPreparedEvent(screenOrientation=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1986407jX() {
        this(1);
    }

    public C1986407jX(Integer num) {
        this.LIZ = num;
    }
}
