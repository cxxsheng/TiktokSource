package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FC0, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FC0 {
    public final C0FC8 LIZ;
    public final Object LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FC0)) {
            return false;
        }
        C0FC0 c0fc0 = (C0FC0) obj;
        return Intrinsics.areEqual(this.LIZ, c0fc0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0fc0.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Object obj = this.LIZIZ;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key(font=");
        sb.append(this.LIZ);
        sb.append(", loaderKey=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0FC0(C0FC8 c0fc8, Object obj) {
        this.LIZ = c0fc8;
        this.LIZIZ = obj;
    }
}
