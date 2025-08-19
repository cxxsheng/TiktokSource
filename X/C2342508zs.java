package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08zs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2342508zs extends AbstractC2342608zt {
    public final Throwable LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2342508zs) && Intrinsics.areEqual(this.LIZIZ, ((C2342508zs) obj).LIZIZ);
    }

    public final int hashCode() {
        Throwable th = this.LIZIZ;
        if (th == null) {
            return 0;
        }
        return th.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Failed(throwable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2342508zs(Throwable th) {
        this.LIZIZ = th;
    }
}
