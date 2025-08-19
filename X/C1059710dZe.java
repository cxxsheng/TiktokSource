package X;

import androidx.arch.core.internal.FastSafeIterableMap;
import androidx.arch.core.util.Function;
import androidx.core.util.Consumer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dZe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059710dZe {
    public static final void LIZ(AbstractC1042930d8a abstractC1042930d8a, Class eventClass, final Consumer observer) {
        Intrinsics.checkNotNullParameter(abstractC1042930d8a, "<this>");
        Intrinsics.checkNotNullParameter(eventClass, "eventClass");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Consumer<InterfaceC1042890d8W> consumer = new Consumer() { // from class: X.0Yd7
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                Consumer<T> consumer2 = observer;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.comment.adapter.base.AdapterExtKt.observe");
                consumer2.accept(obj);
            }
        };
        C1059690dZc c1059690dZc = abstractC1042930d8a.z;
        c1059690dZc.getClass();
        C1899780zQb c1899780zQb = (C1899780zQb) ((LinkedHashMap) c1059690dZc.LIZ).get(eventClass);
        if (c1899780zQb == null) {
            Map<Class<? extends InterfaceC1042890d8W>, FastSafeIterableMap<Consumer<InterfaceC1042890d8W>, Consumer<InterfaceC1042890d8W>>> map = c1059690dZc.LIZ;
            FastSafeIterableMap<Consumer<InterfaceC1042890d8W>, Consumer<InterfaceC1042890d8W>> fastSafeIterableMap = new FastSafeIterableMap<>();
            fastSafeIterableMap.LIZ(consumer, consumer);
            map.put(eventClass, fastSafeIterableMap);
            return;
        }
        c1899780zQb.LIZ(consumer, consumer);
    }

    public static final void LIZIZ(AbstractC1042930d8a abstractC1042930d8a, Class eventClass, final Function observer) {
        Intrinsics.checkNotNullParameter(abstractC1042930d8a, "<this>");
        Intrinsics.checkNotNullParameter(eventClass, "eventClass");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Function<InterfaceC1042890d8W, Object> function = new Function() { // from class: X.0dZg
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                Function<Object, Object> function2 = observer;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.comment.adapter.base.AdapterExtKt.observeReturned");
                return function2.apply(obj);
            }
        };
        C1059690dZc c1059690dZc = abstractC1042930d8a.z;
        c1059690dZc.getClass();
        C1899780zQb c1899780zQb = (C1899780zQb) ((LinkedHashMap) c1059690dZc.LIZIZ).get(eventClass);
        if (c1899780zQb == null) {
            Map<Class<? extends InterfaceC1042890d8W>, FastSafeIterableMap<Function<InterfaceC1042890d8W, Object>, Function<InterfaceC1042890d8W, Object>>> map = c1059690dZc.LIZIZ;
            FastSafeIterableMap<Function<InterfaceC1042890d8W, Object>, Function<InterfaceC1042890d8W, Object>> fastSafeIterableMap = new FastSafeIterableMap<>();
            fastSafeIterableMap.LIZ(function, function);
            map.put(eventClass, fastSafeIterableMap);
            return;
        }
        c1899780zQb.LIZ(function, function);
    }
}
