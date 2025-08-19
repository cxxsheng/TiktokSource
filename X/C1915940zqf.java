package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zqf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1915940zqf<T> extends MutableLiveData<T> {
    public String a;
    public InterfaceC1911230zj4 b;
    public final Map<Observer<? super T>, Observer<? super T>> c;

    public C1915940zqf() {
        this(null, null);
    }

    @Override // androidx.lifecycle.LiveData
    public synchronized void observeForever(Observer<? super T> observer) {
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
    public synchronized void removeObserver(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Observer<? super T> observer2 = (Observer) ((WeakHashMap) this.c).remove(observer);
        if (observer2 != null) {
            super.removeObserver(observer2);
            if (Unit.INSTANCE == null) {
            }
        }
        super.removeObserver(observer);
    }

    public C1915940zqf(String str, InterfaceC1911230zj4 interfaceC1911230zj4) {
        this.a = str;
        this.b = interfaceC1911230zj4;
        this.c = new WeakHashMap();
    }

    @Override // androidx.lifecycle.LiveData
    public synchronized void observe(LifecycleOwner owner, Observer<? super T> observer) {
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
