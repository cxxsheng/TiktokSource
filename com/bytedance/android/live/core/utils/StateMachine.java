package com.bytedance.android.live.core.utils;

import X.AbstractC909630Zfa;
import X.C909520ZfP;
import X.C909580ZfV;
import X.C909590ZfW;
import X.C909610ZfY;
import X.C909620ZfZ;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class StateMachine<STATE, EVENT, SIDE_EFFECT> {
    public static final /* synthetic */ int LIZJ = 0;
    public final C909590ZfW<STATE, EVENT, SIDE_EFFECT> LIZ;
    public final AtomicReference<STATE> LIZIZ;

    public StateMachine() {
        throw null;
    }

    public static final class GraphBuilder<STATE, EVENT, SIDE_EFFECT> {
        public STATE LIZ;
        public final LinkedHashMap<Matcher<STATE, STATE>, C909580ZfV<STATE, EVENT, SIDE_EFFECT>> LIZIZ;
        public final ArrayList<Function1<AbstractC909630Zfa<? extends STATE, ? extends EVENT, ? extends SIDE_EFFECT>, Unit>> LIZJ;

        public GraphBuilder() {
            this(null);
        }

        public final void LIZ(STATE initialState) {
            Intrinsics.checkNotNullParameter(initialState, "initialState");
            this.LIZ = initialState;
        }

        public final void LIZIZ(Function1<? super AbstractC909630Zfa<? extends STATE, ? extends EVENT, ? extends SIDE_EFFECT>, Unit> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.LIZJ.add(listener);
        }

        public final class StateDefinitionBuilder<S extends STATE> {
            public final C909580ZfV<STATE, EVENT, SIDE_EFFECT> LIZ = new C909580ZfV<>();

            public final void LIZJ(Function2 listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                ((ArrayList) this.LIZ.LIZ).add(new ALambdaS950S0100000_13(listener, (Function2<Object, Object, Unit>) 0));
            }

            public static C909520ZfP LIZ(StateDefinitionBuilder stateDefinitionBuilder, Object obj) {
                stateDefinitionBuilder.getClass();
                Intrinsics.checkNotNullParameter(obj, "<this>");
                return LIZLLL(obj, obj, null);
            }

            public final <E extends EVENT> void LIZIZ(Matcher<EVENT, ? extends E> eventMatcher, Function2<? super S, ? super E, ? extends C909520ZfP<? extends STATE, ? extends SIDE_EFFECT>> createTransitionTo) {
                Intrinsics.checkNotNullParameter(eventMatcher, "eventMatcher");
                Intrinsics.checkNotNullParameter(createTransitionTo, "createTransitionTo");
                this.LIZ.LIZJ.put(eventMatcher, new ALambdaS959S0100000_22((Function2) createTransitionTo, 9));
            }

            public static C909520ZfP LIZLLL(Object obj, Object state, Object obj2) {
                Intrinsics.checkNotNullParameter(obj, "<this>");
                Intrinsics.checkNotNullParameter(state, "state");
                return new C909520ZfP(state, obj2);
            }
        }

        public GraphBuilder(C909590ZfW<STATE, EVENT, SIDE_EFFECT> c909590ZfW) {
            STATE state;
            List<Function1<AbstractC909630Zfa<? extends STATE, ? extends EVENT, ? extends SIDE_EFFECT>, Unit>> list;
            Map<Matcher<STATE, STATE>, C909580ZfV<STATE, EVENT, SIDE_EFFECT>> map;
            if (c909590ZfW != null) {
                state = c909590ZfW.LIZ;
            } else {
                state = null;
            }
            this.LIZ = state;
            this.LIZIZ = new LinkedHashMap<>((c909590ZfW == null || (map = c909590ZfW.LIZIZ) == null) ? MapsKt__MapsKt.emptyMap() : map);
            this.LIZJ = new ArrayList<>((c909590ZfW == null || (list = c909590ZfW.LIZJ) == null) ? CollectionsKt__CollectionsKt.emptyList() : list);
        }

        public final <S extends STATE> void LIZJ(Matcher<STATE, ? extends S> stateMatcher, Function1<? super GraphBuilder<STATE, EVENT, SIDE_EFFECT>.StateDefinitionBuilder<S>, Unit> init) {
            Intrinsics.checkNotNullParameter(stateMatcher, "stateMatcher");
            Intrinsics.checkNotNullParameter(init, "init");
            LinkedHashMap<Matcher<STATE, STATE>, C909580ZfV<STATE, EVENT, SIDE_EFFECT>> linkedHashMap = this.LIZIZ;
            StateDefinitionBuilder stateDefinitionBuilder = new StateDefinitionBuilder();
            init.invoke(stateDefinitionBuilder);
            linkedHashMap.put(stateMatcher, stateDefinitionBuilder.LIZ);
        }
    }

    public final STATE LIZIZ() {
        STATE state = this.LIZIZ.get();
        Intrinsics.checkNotNullExpressionValue(state, "get(...)");
        return state;
    }

    public StateMachine(C909590ZfW c909590ZfW) {
        this.LIZ = c909590ZfW;
        this.LIZIZ = new AtomicReference<>(c909590ZfW.LIZ);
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
            this.LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(new ALambdaS906S0100000_22((Matcher) this, 81));
        }

        public final void LIZIZ(Function1 predicate) {
            Intrinsics.checkNotNullParameter(predicate, "predicate");
            this.LIZIZ.add(new ALambdaS885S0100000_1(predicate, (Function1<? super Boolean, Unit>) 9));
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

    public final C909580ZfV<STATE, EVENT, SIDE_EFFECT> LIZ(STATE state) {
        Map<Matcher<STATE, STATE>, C909580ZfV<STATE, EVENT, SIDE_EFFECT>> map = this.LIZ.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Matcher<STATE, STATE>, C909580ZfV<STATE, EVENT, SIDE_EFFECT>> entry : map.entrySet()) {
            if (entry.getKey().LIZ(state)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getValue());
        }
        C909580ZfV<STATE, EVENT, SIDE_EFFECT> c909580ZfV = (C909580ZfV) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (c909580ZfV != null) {
            return c909580ZfV;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Missing definition for state ");
        sb.append(state.getClass().getSimpleName());
        sb.append('!');
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public final AbstractC909630Zfa<STATE, EVENT, SIDE_EFFECT> LIZJ(STATE state, EVENT event) {
        for (Map.Entry<Matcher<EVENT, EVENT>, Function2<STATE, EVENT, C909520ZfP<STATE, SIDE_EFFECT>>> entry : LIZ(state).LIZJ.entrySet()) {
            Matcher<EVENT, EVENT> key = entry.getKey();
            Function2<STATE, EVENT, C909520ZfP<STATE, SIDE_EFFECT>> value = entry.getValue();
            if (key.LIZ(event)) {
                C909520ZfP<STATE, SIDE_EFFECT> c909520ZfPInvoke = value.invoke(state, event);
                return new C909610ZfY(state, event, c909520ZfPInvoke.LIZ, c909520ZfPInvoke.LIZIZ);
            }
        }
        return new C909620ZfZ(state, event);
    }

    public final AbstractC909630Zfa<STATE, EVENT, SIDE_EFFECT> transition(EVENT event, Function1<? super AbstractC909630Zfa<? extends STATE, ? extends EVENT, ? extends SIDE_EFFECT>, Unit> function1) {
        AbstractC909630Zfa<STATE, EVENT, SIDE_EFFECT> abstractC909630ZfaLIZJ;
        Intrinsics.checkNotNullParameter(event, "event");
        synchronized (this) {
            STATE state = this.LIZIZ.get();
            Intrinsics.checkNotNull(state);
            abstractC909630ZfaLIZJ = LIZJ(state, event);
            if (function1 != null) {
                function1.invoke(abstractC909630ZfaLIZJ);
            }
            if (abstractC909630ZfaLIZJ instanceof C909610ZfY) {
                this.LIZIZ.set(((C909610ZfY) abstractC909630ZfaLIZJ).LIZJ);
            }
        }
        try {
            Iterator<T> it = this.LIZ.LIZJ.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(abstractC909630ZfaLIZJ);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.sta22", "nootra6", "java/lang/Throwable", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHereOrThrow("StateMachine notifyOnTransition error", th);
        }
        if (abstractC909630ZfaLIZJ instanceof C909610ZfY) {
            C909610ZfY c909610ZfY = (C909610ZfY) abstractC909630ZfaLIZJ;
            STATE state2 = c909610ZfY.LIZ;
            try {
                Iterator it2 = ((ArrayList) LIZ(state2).LIZIZ).iterator();
                while (it2.hasNext()) {
                    ((Function2) it2.next()).invoke(state2, event);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.l.co.ut.sta22", "nooexi", "java/lang/Throwable", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHereOrThrow("StateMachine notifyOnExit error", th2);
            }
            STATE state3 = c909610ZfY.LIZJ;
            try {
                Iterator it3 = ((ArrayList) LIZ(state3).LIZ).iterator();
                while (it3.hasNext()) {
                    ((Function2) it3.next()).invoke(state3, event);
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.a.l.co.ut.sta22", "nooen", "java/lang/Throwable", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHereOrThrow("StateMachine notifyOnEnter error", th3);
            }
        }
        return abstractC909630ZfaLIZJ;
    }
}
