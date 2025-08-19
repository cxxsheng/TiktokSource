package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zqb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915900zqb<T> extends LiveData<T> {
    public String a = null;
    public InterfaceC1910930zia b = null;
    public final Map<Observer<? super T>, Observer<? super T>> c = new WeakHashMap();

    @Override // androidx.lifecycle.LiveData
    public final synchronized void removeObserver(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Observer<? super T> observer2 = (Observer) ((WeakHashMap) this.c).remove(observer);
        if (observer2 != null) {
            super.removeObserver(observer2);
        } else {
            super.removeObserver(observer);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final synchronized void observeForever(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        WeakHashMap weakHashMap = (WeakHashMap) this.c;
        Object c1915890zqa = weakHashMap.get(observer);
        if (c1915890zqa == null) {
            c1915890zqa = new C1915890zqa(observer, this.a, this.b);
            weakHashMap.put(observer, c1915890zqa);
        }
        super.observeForever((Observer) c1915890zqa);
    }

    @Override // androidx.lifecycle.LiveData
    public final synchronized void observe(LifecycleOwner owner, Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        WeakHashMap weakHashMap = (WeakHashMap) this.c;
        Object c1915890zqa = weakHashMap.get(observer);
        if (c1915890zqa == null) {
            c1915890zqa = new C1915890zqa(observer, this.a, this.b);
            weakHashMap.put(observer, c1915890zqa);
        }
        super.observe(owner, (Observer) c1915890zqa);
    }
}
