package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z2B, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z2B {
    public final C0Z2A LIZ;
    public final LinkedList<C0Z2D> LIZIZ;

    public C0Z2B() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Z2B)) {
            return false;
        }
        C0Z2B c0z2b = (C0Z2B) obj;
        return Intrinsics.areEqual(this.LIZ, c0z2b.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0z2b.LIZIZ);
    }

    public final int hashCode() {
        C0Z2A c0z2a = this.LIZ;
        return ((c0z2a == null ? 0 : c0z2a.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(identifier=");
        sb.append(this.LIZ);
        sb.append(", history=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0Z2B(C0Z26 c0z26) {
        LinkedList<C0Z2D> linkedList = new LinkedList<>();
        this.LIZ = c0z26;
        this.LIZIZ = linkedList;
    }
}
