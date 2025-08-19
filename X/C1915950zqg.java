package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zqg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915950zqg<T> extends LiveData<T> {
    public String a = null;
    public InterfaceC1911230zj4 b = null;
    public final Map<Observer<? super T>, Observer<? super T>> c = new WeakHashMap();

    @Override // androidx.lifecycle.LiveData
    public final synchronized void observeForever(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        WeakHashMap weakHashMap = (WeakHashMap) this.c;
        Object c1915880zqZ = weakHashMap.get(observer);
        if (c1915880zqZ == null) {
            c1915880zqZ = new C1915880zqZ(observer, this.a, this.b);
            weakHashMap.put(observer, c1915880zqZ);
        }
        super.observeForever((Observer) c1915880zqZ);
    }

    @Override // androidx.lifecycle.LiveData
    public final synchronized void removeObserver(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Observer<? super T> observer2 = (Observer) ((WeakHashMap) this.c).remove(observer);
        if (observer2 != null) {
            super.removeObserver(observer2);
            if (Unit.INSTANCE == null) {
            }
        }
        super.removeObserver(observer);
    }

    @Override // androidx.lifecycle.LiveData
    public final synchronized void observe(LifecycleOwner owner, Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        WeakHashMap weakHashMap = (WeakHashMap) this.c;
        Object c1915880zqZ = weakHashMap.get(observer);
        if (c1915880zqZ == null) {
            c1915880zqZ = new C1915880zqZ(observer, this.a, this.b);
            weakHashMap.put(observer, c1915880zqZ);
        }
        super.observe(owner, (Observer) c1915880zqZ);
    }
}
