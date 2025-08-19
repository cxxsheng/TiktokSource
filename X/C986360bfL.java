package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bfL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986360bfL<T> {
    public final int LIZ;
    public final T LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C986360bfL)) {
            return false;
        }
        C986360bfL c986360bfL = (C986360bfL) obj;
        return this.LIZ == c986360bfL.LIZ && Intrinsics.areEqual(this.LIZIZ, c986360bfL.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        T t2 = this.LIZIZ;
        return i + (t2 == null ? 0 : t2.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataKey(cardType=");
        sb.append(this.LIZ);
        sb.append(", dataHash=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C986360bfL(int i, T t2) {
        this.LIZ = i;
        this.LIZIZ = t2;
    }
}
