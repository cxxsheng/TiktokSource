package X;

import androidx.arch.core.internal.FastSafeIterableMap;
import androidx.arch.core.util.Function;
import androidx.core.util.Consumer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dZc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059690dZc {
    public final Map<Class<? extends InterfaceC1042890d8W>, FastSafeIterableMap<Consumer<InterfaceC1042890d8W>, Consumer<InterfaceC1042890d8W>>> LIZ;
    public final Map<Class<? extends InterfaceC1042890d8W>, FastSafeIterableMap<Function<InterfaceC1042890d8W, Object>, Function<InterfaceC1042890d8W, Object>>> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0dZf] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0dZd] */
    public C1059690dZc(C1059660dZZ lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.LIZ = new LinkedHashMap();
        this.LIZIZ = new LinkedHashMap();
        lifecycle.LIZ(new Consumer() { // from class: X.0dZf
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                C1899780zQb c1899780zQb = (C1899780zQb) ((LinkedHashMap) this.LIZ.LIZ).get(obj.getClass());
                if (c1899780zQb != null) {
                    Iterator it = c1899780zQb.iterator();
                    while (it.hasNext()) {
                        ((Consumer) ((Map.Entry) it.next()).getValue()).accept(obj);
                    }
                }
            }
        });
        lifecycle.LIZIZ(new Function() { // from class: X.0dZd
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                C1899780zQb c1899780zQb = (C1899780zQb) ((LinkedHashMap) this.LIZ.LIZIZ).get(obj.getClass());
                if (c1899780zQb != null) {
                    Iterator it = c1899780zQb.iterator();
                    while (it.hasNext()) {
                        Object objApply = ((Function) ((Map.Entry) it.next()).getValue()).apply(obj);
                        if (objApply != null && !Intrinsics.areEqual(objApply, Boolean.FALSE)) {
                            return objApply;
                        }
                    }
                    return null;
                }
                return null;
            }
        });
    }
}
