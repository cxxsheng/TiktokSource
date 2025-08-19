package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eeg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373990Eeg<A, B> {
    public final A LIZ;
    public final B LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C373990Eeg)) {
            return false;
        }
        C373990Eeg c373990Eeg = (C373990Eeg) obj;
        return Intrinsics.areEqual(this.LIZ, c373990Eeg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c373990Eeg.LIZIZ);
    }

    public final int hashCode() {
        A a = this.LIZ;
        int iHashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b = this.LIZIZ;
        return iHashCode + (b != null ? b.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StateTuple2(a=");
        sb.append(this.LIZ);
        sb.append(", b=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C373990Eeg(A a, B b) {
        this.LIZ = a;
        this.LIZIZ = b;
    }
}
