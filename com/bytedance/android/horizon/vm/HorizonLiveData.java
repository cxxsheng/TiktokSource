package com.bytedance.android.horizon.vm;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes18.dex */
public class HorizonLiveData<T> {
    public final MutableLiveData<T> LIZ = new MutableLiveData<>();
    public final HashMap<Observer<? super T>, HorizonLiveData<T>.WrapperObserver<? super T>> LIZIZ = new HashMap<>();
    public int LIZJ = -1;

    public final T getValue() {
        return this.LIZ.getValue();
    }

    public HorizonLiveData() {
    }

    public void LJI(T t2) {
        this.LIZJ++;
        this.LIZ.setValue(t2);
    }

    public HorizonLiveData(T t2) {
        LJI(t2);
    }

    public final class WrapperObserver<T> implements Observer<T> {
        public final int a;
        public final Observer<? super T> b;
        public final boolean c;
        public final Function1<T, Boolean> d;
        public final /* synthetic */ HorizonLiveData e;

        @Override // androidx.lifecycle.Observer
        public final void onChanged(T t2) {
            if ((!this.c && this.a >= this.e.LIZJ) || !this.d.invoke(t2).booleanValue()) {
                return;
            }
            this.b.onChanged(t2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public WrapperObserver(HorizonLiveData horizonLiveData, int i, Observer<? super T> originObserver, boolean z, Function1<? super T, Boolean> check) {
            Intrinsics.checkNotNullParameter(originObserver, "originObserver");
            Intrinsics.checkNotNullParameter(check, "check");
            this.e = horizonLiveData;
            this.a = i;
            this.b = originObserver;
            this.c = z;
            this.d = check;
        }
    }

    public final void LJ(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        AFLambdaS377S0000000_19.get$arr$(34);
        if (!this.LIZIZ.containsKey(observer)) {
            HorizonLiveData<T>.WrapperObserver<? super T> wrapperObserver = new WrapperObserver<>(this, this.LIZJ, observer, false, AFLambdaS381S0000000_23.get$arr$(7));
            this.LIZIZ.put(observer, wrapperObserver);
            this.LIZ.observeForever(wrapperObserver);
        }
    }

    public final void LJFF(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        HorizonLiveData<T>.WrapperObserver<? super T> wrapperObserverRemove = this.LIZIZ.remove(observer);
        if (wrapperObserverRemove != null) {
            this.LIZ.removeObserver(wrapperObserverRemove);
            return;
        }
        if (WrapperObserver.class.isAssignableFrom(observer.getClass())) {
            Set<Map.Entry<Observer<? super T>, HorizonLiveData<T>.WrapperObserver<? super T>>> setEntrySet = this.LIZIZ.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "observerMap.entries");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                if (Intrinsics.areEqual(observer, entry.getValue())) {
                    this.LIZ.removeObserver(observer);
                    if (key != null) {
                        TypeIntrinsics.asMutableMap(this.LIZIZ).remove(key);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final void LIZJ(LifecycleOwner owner, Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZ(owner, observer, false, AFLambdaS377S0000000_19.get$arr$(33));
    }

    public final void LIZLLL(HorizonVHOwner owner, Function1 check, Observer observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(check, "check");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZ(owner, observer, false, check);
    }

    public final void LIZ(LifecycleOwner owner, Observer<? super T> observer, boolean z, Function1<? super T, Boolean> check) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(check, "check");
        if (this.LIZIZ.containsKey(observer)) {
            return;
        }
        HorizonLiveData<T>.WrapperObserver<? super T> wrapperObserver = new WrapperObserver<>(this, this.LIZJ, observer, z, check);
        this.LIZIZ.put(observer, wrapperObserver);
        this.LIZ.observe(owner, wrapperObserver);
    }
}
