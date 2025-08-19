package X;

import androidx.arch.core.internal.FastSafeIterableMap;
import androidx.core.util.Consumer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dZa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059670dZa {
    public final Map<Class<? extends AbstractC1058070dX0>, FastSafeIterableMap<Consumer<AbstractC1058070dX0>, Consumer<AbstractC1058070dX0>>> LIZ;

    public C1059670dZa(C1059650dZY cmtLifecycle) {
        Intrinsics.checkNotNullParameter(cmtLifecycle, "cmtLifecycle");
        this.LIZ = new LinkedHashMap();
        cmtLifecycle.LJII(new Consumer() { // from class: X.0dZb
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
    }

    public final void LIZ(Class<? extends AbstractC1058070dX0> clazz, Consumer<AbstractC1058070dX0> observer) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1899780zQb c1899780zQb = (C1899780zQb) ((LinkedHashMap) this.LIZ).get(clazz);
        if (c1899780zQb == null) {
            Map<Class<? extends AbstractC1058070dX0>, FastSafeIterableMap<Consumer<AbstractC1058070dX0>, Consumer<AbstractC1058070dX0>>> map = this.LIZ;
            FastSafeIterableMap<Consumer<AbstractC1058070dX0>, Consumer<AbstractC1058070dX0>> fastSafeIterableMap = new FastSafeIterableMap<>();
            fastSafeIterableMap.LIZ(observer, observer);
            map.put(clazz, fastSafeIterableMap);
            return;
        }
        c1899780zQb.LIZ(observer, observer);
    }

    public final void LIZIZ(Class<? extends AbstractC1058070dX0> clazz, Consumer<AbstractC1058070dX0> observer) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1899780zQb c1899780zQb = (C1899780zQb) ((LinkedHashMap) this.LIZ).get(clazz);
        if (c1899780zQb != null) {
            c1899780zQb.LIZLLL(observer);
        }
        C1899780zQb c1899780zQb2 = (C1899780zQb) ((LinkedHashMap) this.LIZ).get(clazz);
        if (c1899780zQb2 != null && c1899780zQb2.size() == 0) {
            this.LIZ.remove(clazz);
        }
    }
}
