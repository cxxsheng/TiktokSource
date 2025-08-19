package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c5p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002780c5p {
    public final InterfaceC1002810c5s LIZ;
    public Long LIZIZ = null;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DispatchDrawProcessData(listener=");
        sb.append(this.LIZ);
        sb.append(", drawEndTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        InterfaceC1002810c5s interfaceC1002810c5s = this.LIZ;
        if (interfaceC1002810c5s != null) {
            return interfaceC1002810c5s.hashCode();
        }
        return super.hashCode();
    }

    public C1002780c5p(InterfaceC1002810c5s interfaceC1002810c5s) {
        this.LIZ = interfaceC1002810c5s;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1002780c5p) {
            return Intrinsics.areEqual(((C1002780c5p) obj).LIZ, this.LIZ);
        }
        return false;
    }
}
