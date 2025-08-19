package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19664111ps implements InterfaceC673990QPa {
    public final int LIZ;
    public final Float LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19664111ps)) {
            return false;
        }
        C19664111ps c19664111ps = (C19664111ps) obj;
        return this.LIZ == c19664111ps.LIZ && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c19664111ps.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Float f = this.LIZIZ;
        return i + (f == null ? 0 : f.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailDragBarProps(dragBarStyle=");
        sb.append(this.LIZ);
        sb.append(", dialogSlideOffset=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19664111ps() {
        this(2, null);
    }

    public C19664111ps(int i, Float f) {
        this.LIZ = i;
        this.LIZIZ = f;
    }
}
