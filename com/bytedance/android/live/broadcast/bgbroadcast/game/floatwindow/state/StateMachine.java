package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.state;

import X.AbstractC1456370ntQ;
import X.AbstractC1458910nxW;
import X.AbstractC1459050nxk;
import X.AbstractC909960Zg7;
import X.C909900Zg1;
import X.C909910Zg2;
import X.C909920Zg3;
import X.C909940Zg5;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class StateMachine<STATE, EVENT, SIDE_EFFECT> {
    public static final /* synthetic */ int LIZJ = 0;
    public final C909910Zg2<STATE, EVENT, SIDE_EFFECT> LIZ;
    public final AtomicReference<STATE> LIZIZ;

    public static final class GraphBuilder<STATE, EVENT, SIDE_EFFECT> {
        public STATE LIZ;
        public final LinkedHashMap<Matcher<STATE, STATE>, C909900Zg1<STATE, EVENT, SIDE_EFFECT>> LIZIZ;
        public final ArrayList<Function1<AbstractC909960Zg7<? extends STATE, ? extends EVENT, ? extends SIDE_EFFECT>, Unit>> LIZJ;

        public GraphBuilder() {
            this(null);
        }

        public GraphBuilder(C909910Zg2<STATE, EVENT, SIDE_EFFECT> c909910Zg2) {
            STATE state;
            List<Function1<AbstractC909960Zg7<? extends STATE, ? extends EVENT, ? extends SIDE_EFFECT>, Unit>> list;
            Map<Matcher<STATE, STATE>, C909900Zg1<STATE, EVENT, SIDE_EFFECT>> map;
            if (c909910Zg2 != null) {
                state = c909910Zg2.LIZ;
            } else {
                state = null;
            }
            this.LIZ = state;
            this.LIZIZ = new LinkedHashMap<>((c909910Zg2 == null || (map = c909910Zg2.LIZIZ) == null) ? MapsKt__MapsKt.emptyMap() : map);
            this.LIZJ = new ArrayList<>((c909910Zg2 == null || (list = c909910Zg2.LIZJ) == null) ? CollectionsKt__CollectionsKt.emptyList() : list);
        }

        public final class StateDefinitionBuilder<S extends STATE> {
            public final C909900Zg1<STATE, EVENT, SIDE_EFFECT> LIZ = new C909900Zg1<>();

            public final <E extends EVENT> void LIZ(Matcher<EVENT, ? extends E> eventMatcher, Function2<? super S, ? super E, ? extends C909920Zg3<? extends STATE, ? extends SIDE_EFFECT>> createTransitionTo) {
                Intrinsics.checkNotNullParameter(eventMatcher, "eventMatcher");
                Intrinsics.checkNotNullParameter(createTransitionTo, "createTransitionTo");
                this.LIZ.LIZJ.put(eventMatcher, new ALambdaS959S0100000_22((Function2) createTransitionTo, 7));
            }

            public static C909920Zg3 LIZIZ(Object obj, AbstractC1456370ntQ state, AbstractC1458910nxW abstractC1458910nxW) {
                Intrinsics.checkNotNullParameter(obj, "<this>");
                Intrinsics.checkNotNullParameter(state, "state");
                return new C909920Zg3(state, abstractC1458910nxW);
            }
        }

        public final <S extends STATE> void LIZ(Matcher<STATE, ? extends S> stateMatcher, Function1<? super GraphBuilder<STATE, EVENT, SIDE_EFFECT>.StateDefinitionBuilder<S>, Unit> init) {
            Intrinsics.checkNotNullParameter(stateMatcher, "stateMatcher");
            Intrinsics.checkNotNullParameter(init, "init");
            LinkedHashMap<Matcher<STATE, STATE>, C909900Zg1<STATE, EVENT, SIDE_EFFECT>> linkedHashMap = this.LIZIZ;
            StateDefinitionBuilder stateDefinitionBuilder = new StateDefinitionBuilder();
            init.invoke(stateDefinitionBuilder);
            linkedHashMap.put(stateMatcher, stateDefinitionBuilder.LIZ);
        }
    }

    public StateMachine(C909910Zg2 c909910Zg2) {
        this.LIZ = c909910Zg2;
        this.LIZIZ = new AtomicReference<>(c909910Zg2.LIZ);
    }

    public static final class Matcher<T, R extends T> {
        public static final /* synthetic */ int LIZJ = 0;
        public final Class<R> LIZ;
        public final List<Function1<T, Boolean>> LIZIZ;

        public Matcher() {
            throw null;
        }

        public Matcher(Class cls) {
            this.LIZ = cls;
            this.LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(new ALambdaS906S0100000_22((Matcher) this, 52));
        }

        public final boolean LIZ(T value) {
            Intrinsics.checkNotNullParameter(value, "value");
            List<Function1<T, Boolean>> list = this.LIZIZ;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (!((Boolean) ((Function1) it.next()).invoke(value)).booleanValue()) {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    public final C909900Zg1<STATE, EVENT, SIDE_EFFECT> LIZ(STATE state) {
        Map<Matcher<STATE, STATE>, C909900Zg1<STATE, EVENT, SIDE_EFFECT>> map = this.LIZ.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Matcher<STATE, STATE>, C909900Zg1<STATE, EVENT, SIDE_EFFECT>> entry : map.entrySet()) {
            if (entry.getKey().LIZ(state)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getValue());
        }
        C909900Zg1<STATE, EVENT, SIDE_EFFECT> c909900Zg1 = (C909900Zg1) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (c909900Zg1 != null) {
            return c909900Zg1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Missing definition for state ");
        sb.append(state.getClass().getSimpleName());
        sb.append('!');
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AbstractC909960Zg7 LIZIZ(final Object obj, final AbstractC1459050nxk abstractC1459050nxk) {
        for (Map.Entry<Matcher<EVENT, EVENT>, Function2<STATE, EVENT, C909920Zg3<STATE, SIDE_EFFECT>>> entry : LIZ(obj).LIZJ.entrySet()) {
            Matcher<EVENT, EVENT> key = entry.getKey();
            Function2<STATE, EVENT, C909920Zg3<STATE, SIDE_EFFECT>> value = entry.getValue();
            if (key.LIZ(abstractC1459050nxk)) {
                C909920Zg3<STATE, SIDE_EFFECT> c909920Zg3Invoke = value.invoke(obj, abstractC1459050nxk);
                return new C909940Zg5(obj, abstractC1459050nxk, c909920Zg3Invoke.LIZ, c909920Zg3Invoke.LIZIZ);
            }
        }
        return new AbstractC909960Zg7<STATE, EVENT, SIDE_EFFECT>(obj, abstractC1459050nxk) { // from class: X.0Zg6
            public final STATE LIZ;
            public final EVENT LIZIZ;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, this.LIZIZ};
            }

            public final boolean equals(Object obj2) {
                if (this == obj2) {
                    return true;
                }
                if (obj2 instanceof C909950Zg6) {
                    return CheckNpe.checkEqual(((C909950Zg6) obj2).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("StateMachine$Transition$Invalid:%s,%s", LIZ());
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(obj, "fromState");
                Intrinsics.checkNotNullParameter(abstractC1459050nxk, "event");
                this.LIZ = obj;
                this.LIZIZ = abstractC1459050nxk;
            }
        };
    }
}
