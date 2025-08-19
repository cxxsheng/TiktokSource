package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xen, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1831700xen {
    public final List<C1831660xej> LIZ;
    public final AbstractC1831730xeq LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1831700xen)) {
            return false;
        }
        C1831700xen c1831700xen = (C1831700xen) obj;
        return Intrinsics.areEqual(this.LIZ, c1831700xen.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1831700xen.LIZIZ);
    }

    public final int hashCode() {
        List<C1831660xej> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaList(dataList=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1831700xen(List<C1831660xej> list, AbstractC1831730xeq action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = list;
        this.LIZIZ = action;
    }
}
