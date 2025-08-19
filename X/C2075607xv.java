package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07xv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2075607xv {
    public final Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2075607xv) && Intrinsics.areEqual(this.LIZ, ((C2075607xv) obj).LIZ);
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
        sb.append("AIGCLoraUgcKeywordsJumperBizData(topMargin=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2075607xv() {
        this(null);
    }

    public C2075607xv(Integer num) {
        this.LIZ = num;
    }
}
