package X;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zfx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909860Zfx<STATE, EVENT, SIDE_EFFECT> {
    public STATE LIZ;
    public final LinkedHashMap<C909990ZgA<STATE, STATE>, C909870Zfy<STATE, EVENT, SIDE_EFFECT>> LIZIZ;
    public final ArrayList<Function1<AbstractC909830Zfu<? extends STATE, ? extends EVENT, ? extends SIDE_EFFECT>, Unit>> LIZJ;

    public C909860Zfx() {
        this(null);
    }

    public final void LIZ(Function1<? super AbstractC909830Zfu<? extends STATE, ? extends EVENT, ? extends SIDE_EFFECT>, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ.add(listener);
    }

    public C909860Zfx(C909850Zfw<STATE, EVENT, SIDE_EFFECT> c909850Zfw) {
        STATE state;
        List<Function1<AbstractC909830Zfu<? extends STATE, ? extends EVENT, ? extends SIDE_EFFECT>, Unit>> list;
        Map<C909990ZgA<STATE, STATE>, C909870Zfy<STATE, EVENT, SIDE_EFFECT>> map;
        if (c909850Zfw != null) {
            state = c909850Zfw.LIZ;
        } else {
            state = null;
        }
        this.LIZ = state;
        this.LIZIZ = new LinkedHashMap<>((c909850Zfw == null || (map = c909850Zfw.LIZIZ) == null) ? MapsKt__MapsKt.emptyMap() : map);
        this.LIZJ = new ArrayList<>((c909850Zfw == null || (list = c909850Zfw.LIZJ) == null) ? CollectionsKt__CollectionsKt.emptyList() : list);
    }

    /* renamed from: X.0Zfx$a */
    public final class a<S extends STATE> {
        public final C909870Zfy<STATE, EVENT, SIDE_EFFECT> LIZ = new C909870Zfy<>();

        public final <E extends EVENT> void LIZ(C909990ZgA<EVENT, ? extends E> eventMatcher, final Function2<? super S, ? super E, ? extends C909530ZfQ<? extends STATE, ? extends SIDE_EFFECT>> createTransitionTo) {
            Intrinsics.checkNotNullParameter(eventMatcher, "eventMatcher");
            Intrinsics.checkNotNullParameter(createTransitionTo, "createTransitionTo");
            this.LIZ.LIZJ.put(eventMatcher, new Function2() { // from class: X.0Zg0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object state, Object event) {
                    Function2 function2 = createTransitionTo;
                    Intrinsics.checkNotNullParameter(state, "state");
                    Intrinsics.checkNotNullParameter(event, "event");
                    return function2.invoke(state, event);
                }
            });
        }

        public static C909530ZfQ LIZIZ(Object obj, Object state, Object obj2) {
            Intrinsics.checkNotNullParameter(obj, "<this>");
            Intrinsics.checkNotNullParameter(state, "state");
            return new C909530ZfQ(state, obj2);
        }
    }

    public final <S extends STATE> void LIZIZ(C909990ZgA<STATE, ? extends S> stateMatcher, Function1<? super C909860Zfx<STATE, EVENT, SIDE_EFFECT>.a<S>, Unit> init) {
        Intrinsics.checkNotNullParameter(stateMatcher, "stateMatcher");
        Intrinsics.checkNotNullParameter(init, "init");
        LinkedHashMap<C909990ZgA<STATE, STATE>, C909870Zfy<STATE, EVENT, SIDE_EFFECT>> linkedHashMap = this.LIZIZ;
        a aVar = new a();
        init.invoke(aVar);
        linkedHashMap.put(stateMatcher, aVar.LIZ);
    }
}
