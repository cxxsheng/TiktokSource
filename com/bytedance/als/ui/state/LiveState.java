package com.bytedance.als.ui.state;

import X.C08VT;
import X.C689040Qtf;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS574S0200000_49;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* loaded from: classes46.dex */
public class LiveState<T> extends C689040Qtf<T> {
    public final Function0<T> LIZ;
    public Object LIZIZ;
    public final ArrayList<LiveState<T>.a> LIZJ;
    public final HashMap<C08VT<T>, LiveState<T>.a> LIZLLL;
    public final HashMap<LiveState<T>.a, C08VT<T>> LJ;
    public final HashMap<KProperty1<?, ?>, LiveState<?>> LJFF;
    public boolean LJI;
    public int LJII;

    @Override // X.C689040Qtf
    public final synchronized T getValue() {
        if (!this.LJI) {
            this.LIZIZ = this.LIZ.invoke();
            this.LJII++;
            this.LJI = true;
        }
        return (T) this.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LiveState(Function0<? extends T> getValueCallable) {
        Intrinsics.checkNotNullParameter(getValueCallable, "getValueCallable");
        this.LIZ = getValueCallable;
        this.LIZJ = new ArrayList<>();
        this.LIZLLL = new HashMap<>();
        this.LJ = new HashMap<>();
        this.LJFF = new HashMap<>();
    }

    @Override // X.C689040Qtf, com.bytedance.als.LiveValue
    public final void LIZ(C08VT<T> c08vt) {
        LiveState<T>.a aVarRemove;
        if (c08vt != null && this.LIZLLL.size() != 0 && (aVarRemove = this.LIZLLL.remove(c08vt)) != null) {
            this.LIZJ.remove(aVarRemove);
            aVarRemove.a.getLifecycle().removeObserver(aVarRemove);
            this.LJ.remove(aVarRemove);
        }
    }

    public final void LJFF(LiveState<T>.a aVar) {
        C08VT<T> c08vtRemove;
        this.LIZJ.remove(aVar);
        aVar.a.getLifecycle().removeObserver(aVar);
        if (this.LJ.size() != 0 && (c08vtRemove = this.LJ.remove(aVar)) != null) {
            this.LIZLLL.remove(c08vtRemove);
        }
    }

    public final void LIZIZ(boolean z) {
        if (!this.LJI) {
            this.LJI = true;
        }
        T tInvoke = this.LIZ.invoke();
        if (!Intrinsics.areEqual(tInvoke, this.LIZIZ)) {
            this.LIZIZ = tInvoke;
            this.LJII++;
            Iterator<T> it = CollectionsKt___CollectionsKt.toList(this.LIZJ).iterator();
            while (it.hasNext()) {
                ((a) it.next()).LIZ(this.LJII, tInvoke, z);
            }
        }
        Collection<LiveState<?>> collectionValues = this.LJFF.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "mLiveStateMap.values");
        Iterator<T> it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            ((LiveState) it2.next()).LIZIZ(z);
        }
    }

    public final class a implements LifecycleEventObserver {
        public final LifecycleOwner a;
        public final Function1<T, Unit> b;
        public final Lifecycle.State c;
        public int d;
        public final /* synthetic */ LiveState<T> e;

        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                this.e.LJFF(this);
                return;
            }
            int i = this.d;
            LiveState<T> liveState = this.e;
            if (i == liveState.LJII) {
                return;
            }
            LIZ(this.e.LJII, liveState.getValue(), true);
        }

        public final void LIZ(int i, Object obj, boolean z) {
            if (this.a.getLifecycle().getCurrentState().isAtLeast(this.c) && z) {
                this.d = i;
                this.b.invoke(obj);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(LiveState liveState, LifecycleOwner owner, Function1<? super T, Unit> observer, Lifecycle.State targetState) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(observer, "observer");
            Intrinsics.checkNotNullParameter(targetState, "targetState");
            this.e = liveState;
            this.a = owner;
            this.b = observer;
            this.c = targetState;
        }
    }

    public final Function0<Unit> LIZLLL(LifecycleOwner lifecycleOwner, LiveState<T>.a aVar) {
        if (lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return AFLambdaS347S0000000_49.get$arr$(7);
        }
        this.LIZJ.add(aVar);
        aVar.LIZ(this.LJII, getValue(), true);
        lifecycleOwner.getLifecycle().addObserver(aVar);
        return new ALambdaS574S0200000_49(this, aVar, 2);
    }

    public final void LJ(LifecycleOwner lifecycleOwner, C08VT<T> c08vt) {
        if (lifecycleOwner != null && lifecycleOwner.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED && this.LIZLLL.get(c08vt) == null) {
            LiveState<T>.a aVar = new a(this, lifecycleOwner, new ALambdaS896S0100000_12(c08vt, 8), Lifecycle.State.STARTED);
            this.LIZLLL.put(c08vt, aVar);
            this.LJ.put(aVar, c08vt);
            LIZLLL(lifecycleOwner, aVar);
        }
    }

    @Override // X.C689040Qtf, com.bytedance.als.LiveValue
    public final void observe(LifecycleOwner lifecycleOwner, C08VT<T> c08vt) {
        if (lifecycleOwner != null && lifecycleOwner.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED && c08vt != null && this.LIZLLL.get(c08vt) == null) {
            LiveState<T>.a aVar = new a(this, lifecycleOwner, new ALambdaS896S0100000_12(c08vt, 7), Lifecycle.State.STARTED);
            this.LIZLLL.put(c08vt, aVar);
            this.LJ.put(aVar, c08vt);
            LIZLLL(lifecycleOwner, aVar);
        }
    }

    public final Function0<Unit> observe(LifecycleOwner lifecycleOwner, Lifecycle.State targetState, Function1<? super T, Unit> callback) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(targetState, "targetState");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return LIZLLL(lifecycleOwner, new a(this, lifecycleOwner, callback, targetState));
    }
}
