package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0ZbP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C907040ZbP<T> extends MutableLiveData<T> {
    public int a = -1;
    public final Map<Observer, C907080ZbT> b = new HashMap();

    @Override // androidx.lifecycle.LiveData
    public void observeForever(Observer<? super T> observer) {
        observeForever(observer, false);
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        this.a++;
        super.setValue(t2);
    }

    @Override // androidx.lifecycle.LiveData
    public void removeObserver(Observer<? super T> observer) {
        C907080ZbT c907080ZbT = (C907080ZbT) ((HashMap) this.b).remove(observer);
        if (c907080ZbT != null) {
            super.removeObserver(c907080ZbT);
            return;
        }
        super.removeObserver(observer);
        if (observer instanceof C907080ZbT) {
            for (Map.Entry entry : ((HashMap) this.b).entrySet()) {
                if (observer.equals(entry.getValue())) {
                    Object key = entry.getKey();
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
    public void observe(LifecycleOwner lifecycleOwner, Observer<? super T> observer) {
        observe(lifecycleOwner, observer, false);
    }

    public void observeForever(Observer<? super T> observer, boolean z) {
        if (((HashMap) this.b).containsKey(observer)) {
            return;
        }
        C907080ZbT c907080ZbT = new C907080ZbT(this, this.a, observer, false);
        ((HashMap) this.b).put(observer, c907080ZbT);
        super.observeForever(c907080ZbT);
    }

    public void observe(LifecycleOwner lifecycleOwner, Observer<? super T> observer, boolean z) {
        if (((HashMap) this.b).containsKey(observer)) {
            return;
        }
        C907080ZbT c907080ZbT = new C907080ZbT(this, this.a, observer, z);
        ((HashMap) this.b).put(observer, c907080ZbT);
        super.observe(lifecycleOwner, c907080ZbT);
    }
}
