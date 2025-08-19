package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;

/* renamed from: X.1AJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2181661AJt<V> implements Observer<V> {
    public final LiveData<V> a;
    public final Observer<? super V> b;
    public int c = -1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(V v) {
        if (this.c != this.a.getVersion()) {
            this.c = this.a.getVersion();
            this.b.onChanged(v);
        }
    }

    public C2181661AJt(LiveData<V> liveData, Observer<? super V> observer) {
        this.a = liveData;
        this.b = observer;
    }
}
