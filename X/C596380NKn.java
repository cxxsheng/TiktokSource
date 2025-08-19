package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NKn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C596380NKn<T> {
    public static final ConcurrentHashMap<LifecycleOwner, Map<Class<?>, C596380NKn<?>>> LIZJ = new ConcurrentHashMap<>();
    public static final C596370NKm LIZLLL = new LifecycleEventObserver() { // from class: X.0NKm
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner owner, Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event != Lifecycle.Event.ON_DESTROY) {
                return;
            }
            owner.getLifecycle().removeObserver(this);
            Map<Class<?>, C596380NKn<?>> mapRemove = C596380NKn.LIZJ.remove(owner);
            if (mapRemove != null) {
                Iterator<Map.Entry<Class<?>, C596380NKn<?>>> it = mapRemove.entrySet().iterator();
                while (it.hasNext()) {
                    C596380NKn<?> value = it.next().getValue();
                    Set<?> resources = value.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(resources, "resources");
                    Function1<?, Unit> function1 = value.LIZ;
                    Iterator<T> it2 = resources.iterator();
                    while (it2.hasNext()) {
                        function1.invoke(it2.next());
                    }
                    value.LIZIZ.clear();
                }
            }
        }
    };
    public final Function1<T, Unit> LIZ;
    public final Set<T> LIZIZ;

    public C596380NKn() {
        throw null;
    }

    public C596380NKn(Function1 function1) {
        this.LIZ = function1;
        this.LIZIZ = Collections.synchronizedSet(new LinkedHashSet());
    }

    public final T LIZ(Function0<? extends T> generator) {
        Intrinsics.checkNotNullParameter(generator, "generator");
        Set<T> resources = this.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(resources, "resources");
        if (!resources.isEmpty()) {
            Set<T> resources2 = this.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(resources2, "resources");
            T t2 = (T) CollectionsKt___CollectionsKt.firstOrNull(resources2);
            if (t2 != null) {
                return t2;
            }
        }
        T tInvoke = generator.invoke();
        this.LIZIZ.add(tInvoke);
        return tInvoke;
    }
}
