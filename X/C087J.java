package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.087J, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087J {
    public final long LIZ;
    public final String[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C087J)) {
            return false;
        }
        C087J c087j = (C087J) obj;
        return this.LIZ == c087j.LIZ && Intrinsics.areEqual(this.LIZIZ, c087j.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        return (((int) (j ^ (j >>> 32))) * 31) + Arrays.hashCode(this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreadSuspendParams(duration=");
        sb.append(this.LIZ);
        sb.append(", nameArray=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C087J(long j, String[] nameArray) {
        Intrinsics.checkNotNullParameter(nameArray, "nameArray");
        this.LIZ = j;
        this.LIZIZ = nameArray;
    }
}
