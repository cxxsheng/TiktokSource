package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0MCj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568780MCj<T> extends MutableLiveData<T> {
    public int a = -1;
    public final Map<Observer, C568780MCj<T>.a<T>> b = new HashMap();

    @Override // androidx.lifecycle.LiveData
    public final void observeForever(Observer<? super T> observer) {
        observeForever(observer, false);
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        this.a++;
        super.setValue(t2);
    }

    /* renamed from: X.0MCj$a */
    public class a<R> implements Observer<R> {
        public final int a;
        public final Observer<? super R> b;
        public final boolean c = false;

        @Override // androidx.lifecycle.Observer
        public final void onChanged(R r) {
            if (!this.c && this.a >= C568780MCj.this.a) {
                return;
            }
            this.b.onChanged(r);
        }

        public a(int i, Observer observer) {
            this.a = i;
            this.b = observer;
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void removeObserver(Observer<? super T> observer) {
        a aVar = (a) ((HashMap) this.b).remove(observer);
        if (aVar != null) {
            super.removeObserver(aVar);
            return;
        }
        if (observer instanceof a) {
            for (Map.Entry entry : ((HashMap) this.b).entrySet()) {
                if (observer.equals(entry.getValue())) {
                    Object key = entry.getKey();
                    super.removeObserver(observer);
                    if (key != null) {
                        ((HashMap) this.b).remove(key);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void observe(LifecycleOwner lifecycleOwner, Observer<? super T> observer) {
        observe(lifecycleOwner, observer, false);
    }

    public final void observeForever(Observer<? super T> observer, boolean z) {
        if (((HashMap) this.b).containsKey(observer)) {
            return;
        }
        a aVar = new a(this.a, observer);
        ((HashMap) this.b).put(observer, aVar);
        super.observeForever(aVar);
    }

    public final void observe(LifecycleOwner lifecycleOwner, Observer<? super T> observer, boolean z) {
        if (((HashMap) this.b).containsKey(observer)) {
            return;
        }
        a aVar = new a(this.a, observer);
        ((HashMap) this.b).put(observer, aVar);
        super.observe(lifecycleOwner, aVar);
    }
}
