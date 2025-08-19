package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0doh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1069040doh<T> extends MutableLiveData<T> {
    public int a = -1;
    public final Map<Observer<? super T>, C1069040doh<T>.b> b = new HashMap();

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        this.a++;
        super.setValue(t2);
    }

    /* renamed from: X.0doh$b */
    public final class b implements Observer<T> {
        public final Observer<? super T> a;
        public final int b;

        @Override // androidx.lifecycle.Observer
        public final void onChanged(T t2) {
            Observer<? super T> observer;
            if (this.b < C1069040doh.this.a && (observer = this.a) != null) {
                observer.onChanged(t2);
            }
        }

        public b(Observer<? super T> observer) {
            this.a = observer;
            this.b = C1069040doh.this.a;
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void removeObserver(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (observer instanceof b) {
            Map<Observer<? super T>, C1069040doh<T>.b> map = this.b;
            TypeIntrinsics.asMutableMap(map).remove(((b) observer).a);
            super.removeObserver(observer);
            return;
        }
        b bVar = (b) ((HashMap) this.b).remove(observer);
        if (bVar == null) {
            return;
        }
        super.removeObserver(bVar);
    }

    @Override // androidx.lifecycle.LiveData
    public final void observe(LifecycleOwner owner, Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        b bVar = new b(observer);
        super.observe(owner, bVar);
        ((HashMap) this.b).put(observer, bVar);
    }
}
