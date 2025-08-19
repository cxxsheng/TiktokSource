package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U8x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771720U8x {
    public final List<C0U9H> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C771720U8x) && Intrinsics.areEqual(this.LIZ, ((C771720U8x) obj).LIZ);
    }

    public final int hashCode() {
        List<C0U9H> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateList(tabList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C771720U8x() {
        this(null);
    }

    public C771720U8x(List<C0U9H> list) {
        this.LIZ = list;
    }
}
