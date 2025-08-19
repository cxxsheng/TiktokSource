package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0203, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0203<T> {
    public boolean LIZ;
    public final T LIZIZ;
    public T LIZJ;

    public AnonymousClass0203() {
        this(3, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0203)) {
            return false;
        }
        AnonymousClass0203 anonymousClass0203 = (AnonymousClass0203) obj;
        return this.LIZ == anonymousClass0203.LIZ && Intrinsics.areEqual(this.LIZIZ, anonymousClass0203.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        T t2 = this.LIZIZ;
        return i + (t2 == null ? 0 : t2.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DirtyItemWrapper(isDirty=");
        sb.append(this.LIZ);
        sb.append(", initValue=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(T t2) {
        if (!Intrinsics.areEqual(this.LIZJ, t2)) {
            this.LIZJ = t2;
            this.LIZ = true;
        }
    }

    public AnonymousClass0203(int i, int i2) {
        this.LIZ = (i & 1) != 0;
        this.LIZIZ = null;
        this.LIZJ = null;
    }
}
