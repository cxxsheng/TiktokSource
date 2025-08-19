package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LcT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550980LcT {
    public final List<C1018870cVm> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C550980LcT) && Intrinsics.areEqual(this.LIZ, ((C550980LcT) obj).LIZ);
    }

    public final int hashCode() {
        List<C1018870cVm> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Toolbar(toolList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C550980LcT() {
        this(null);
    }

    public C550980LcT(List<C1018870cVm> list) {
        this.LIZ = list;
    }
}
