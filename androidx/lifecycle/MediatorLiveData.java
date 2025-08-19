package androidx.lifecycle;

import X.C1899780zQb;
import X.C2181661AJt;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes42.dex */
public class MediatorLiveData<T> extends MutableLiveData<T> {
    public final C1899780zQb<LiveData<?>, C2181661AJt<?>> a;

    public MediatorLiveData() {
        this.a = new C1899780zQb<>();
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        Iterator<Map.Entry<LiveData<?>, C2181661AJt<?>>> it = this.a.iterator();
        while (it.hasNext()) {
            C2181661AJt<?> value = it.next().getValue();
            value.a.observeForever(value);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        Iterator<Map.Entry<LiveData<?>, C2181661AJt<?>>> it = this.a.iterator();
        while (it.hasNext()) {
            C2181661AJt<?> value = it.next().getValue();
            value.a.removeObserver(value);
        }
    }

    public MediatorLiveData(T t2) {
        super(t2);
        this.a = new C1899780zQb<>();
    }

    public <S> void removeSource(LiveData<S> liveData) {
        C2181661AJt<?> c2181661AJtLIZLLL = this.a.LIZLLL(liveData);
        if (c2181661AJtLIZLLL != null) {
            c2181661AJtLIZLLL.a.removeObserver(c2181661AJtLIZLLL);
        }
    }

    public <S> void addSource(LiveData<S> liveData, Observer<? super S> observer) {
        if (liveData != null) {
            C2181661AJt<?> c2181661AJt = new C2181661AJt<>(liveData, observer);
            C2181661AJt<?> c2181661AJtLIZ = this.a.LIZ(liveData, c2181661AJt);
            if (c2181661AJtLIZ != null) {
                if (c2181661AJtLIZ.b == observer) {
                    return;
                } else {
                    throw new IllegalArgumentException("This source was already added with the different observer");
                }
            } else {
                if (hasActiveObservers()) {
                    liveData.observeForever(c2181661AJt);
                    return;
                }
                return;
            }
        }
        throw new NullPointerException("source cannot be null");
    }
}
