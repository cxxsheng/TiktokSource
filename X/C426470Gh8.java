package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gh8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426470Gh8<T> {
    public final T LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C426470Gh8)) {
            return false;
        }
        C426470Gh8 c426470Gh8 = (C426470Gh8) obj;
        return Intrinsics.areEqual(this.LIZ, c426470Gh8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c426470Gh8.LIZIZ);
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        return ((t2 == null ? 0 : t2.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HandlerWrapper(handler=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C426470Gh8(T t2, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = t2;
        this.LIZIZ = name;
    }
}
