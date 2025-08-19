package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M7Y, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M7Y implements InterfaceC567600M7v<InterfaceC568000M9j> {
    public final List<C0M7Z> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0M7Y(List<? extends C0M7Z> realFilters) {
        Intrinsics.checkNotNullParameter(realFilters, "realFilters");
        this.LIZIZ = realFilters;
    }

    @Override // X.InterfaceC567600M7v
    public final boolean LIZ(InterfaceC568000M9j data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            C567410M7c c567410M7c = (C567410M7c) ((C0M7Z) it.next());
            boolean zLIZ = c567410M7c.LIZ(data);
            if (zLIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ImCursorParseFilterChain should filter:");
                sb.append(zLIZ);
                sb.append(" cursorFilter:");
                sb.append(C567410M7c.class.getCanonicalName());
                C566920M5f.LIZ(StringBuilderCache.release(sb));
                c567410M7c.LIZIZ++;
                return true;
            }
        }
        return false;
    }
}
