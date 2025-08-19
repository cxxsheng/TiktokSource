package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.031s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8189031s {
    public final Integer LIZ;

    public C8189031s() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8189031s) && Intrinsics.areEqual(this.LIZ, ((C8189031s) obj).LIZ);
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
        sb.append("AIGCLoraUgcJumperBizData(topMargin=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C8189031s(int i) {
        this.LIZ = null;
    }
}
