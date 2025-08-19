package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b0l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961200b0l {
    public final long LIZ;
    public final Object LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C961200b0l)) {
            return false;
        }
        C961200b0l c961200b0l = (C961200b0l) obj;
        return this.LIZ == c961200b0l.LIZ && Intrinsics.areEqual(this.LIZIZ, c961200b0l.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        Object obj = this.LIZIZ;
        return i + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventStruct(time=");
        sb.append(this.LIZ);
        sb.append(", payload=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C961200b0l(long j, Object obj) {
        this.LIZ = j;
        this.LIZIZ = obj;
    }
}
