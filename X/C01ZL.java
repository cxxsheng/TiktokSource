package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ZL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01ZL implements InterfaceC610270Npu {
    public final ConcurrentHashMap<String, Boolean> LIZ = new ConcurrentHashMap<>();

    @Override // X.InterfaceC610270Npu
    public final void release() {
        this.LIZ.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC610270Npu
    public final Map<String, Object> LIZ(int i, Map<String, ? extends Object> params) {
        List list;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get("blocked_events");
        if ((obj instanceof List) && (list = (List) obj) != null) {
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!(it.next() instanceof String)) {
                        return MapsKt__MapsKt.emptyMap();
                    }
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                this.LIZ.put(it2.next(), Boolean.TRUE);
            }
            return MapsKt__MapsKt.emptyMap();
        }
        return MapsKt__MapsKt.emptyMap();
    }
}
