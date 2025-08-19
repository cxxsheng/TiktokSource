package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F5A, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F5A {
    public final float LIZ;
    public final C0F22 LIZIZ;

    public final int hashCode() {
        return (Float.floatToIntBits(this.LIZ) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BorderStroke(width=");
        sb.append((Object) C386750EzG.LIZJ(this.LIZ));
        sb.append(", brush=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0F5A)) {
            return false;
        }
        C0F5A c0f5a = (C0F5A) obj;
        if (C386750EzG.LIZIZ(this.LIZ, c0f5a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0f5a.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C0F5A(float f, C0F4U c0f4u) {
        this.LIZ = f;
        this.LIZIZ = c0f4u;
    }
}
