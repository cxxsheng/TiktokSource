package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G81, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G81<T> {
    public final T LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0G81)) {
            return false;
        }
        C0G81 c0g81 = (C0G81) obj;
        return Intrinsics.areEqual(this.LIZ, c0g81.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0g81.LIZIZ);
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        return ((t2 == null ? 0 : t2.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WatchedInfo(id=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0G81(T t2, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = t2;
        this.LIZIZ = eventType;
    }
}
