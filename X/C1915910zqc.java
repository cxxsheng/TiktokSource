package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zqc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1915910zqc<T> extends MutableLiveData<T> {
    public String a;
    public InterfaceC1910930zia b;
    public final Map<Observer<? super T>, Observer<? super T>> c;

    public C1915910zqc() {
        this(null, null);
    }

    @Override // androidx.lifecycle.LiveData
    public synchronized void removeObserver(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Observer<? super T> observer2 = (Observer) ((WeakHashMap) this.c).remove(observer);
        if (observer2 != null) {
            super.removeObserver(observer2);
        } else {
            super.removeObserver(observer);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public synchronized void observeForever(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        WeakHashMap weakHashMap = (WeakHashMap) this.c;
        Object c1915890zqa = weakHashMap.get(observer);
        if (c1915890zqa == null) {
            c1915890zqa = new C1915890zqa(observer, this.a, this.b);
            weakHashMap.put(observer, c1915890zqa);
        }
        super.observeForever((Observer) c1915890zqa);
    }

    public C1915910zqc(String str, InterfaceC1910930zia interfaceC1910930zia) {
        this.a = str;
        this.b = interfaceC1910930zia;
        this.c = new WeakHashMap();
    }

    @Override // androidx.lifecycle.LiveData
    public synchronized void observe(LifecycleOwner owner, Observer<? super T> observer) {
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
