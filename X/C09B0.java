package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.09B0, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09B0<T> extends MutableLiveData<T> {
    public static final TransmitHandler c;
    public int a = -1;
    public final Map<Observer<? super T>, C09B0<T>.b<? super T>> b = new HashMap();

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OLiveData_<clinit>_sMainHandler");
        c = transmitHandler;
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void postValue(final T t2) {
        c.post(new Runnable() { // from class: X.09B1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.setValue(t2);
            }
        });
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        this.a++;
        super.setValue(t2);
    }

    /* renamed from: X.09B0$b */
    public class b<R> implements Observer<R> {
        public final int a;
        public final Observer<R> b;
        public final boolean c;

        @Override // androidx.lifecycle.Observer
        public final void onChanged(R r) {
            if (!this.c && this.a >= C09B0.this.a) {
                return;
            }
            this.b.onChanged(r);
        }

        public b(int i, Observer<R> observer, boolean z) {
            this.a = i;
            this.b = observer;
            this.c = z;
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void observeForever(Observer<? super T> observer) {
        if (!((HashMap) this.b).containsKey(observer)) {
            b bVar = new b(this.a, observer, false);
            ((HashMap) this.b).put(observer, bVar);
            super.observeForever(bVar);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void removeObserver(Observer<? super T> observer) {
        b bVar = (b) ((HashMap) this.b).remove(observer);
        if (bVar != null) {
            super.removeObserver(bVar);
            return;
        }
        if (observer instanceof b) {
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
        observe(lifecycleOwner, observer, true);
    }

    public final void observe(LifecycleOwner lifecycleOwner, Observer<? super T> observer, boolean z) {
        if (((HashMap) this.b).containsKey(observer)) {
            return;
        }
        b bVar = new b(this.a, observer, z);
        ((HashMap) this.b).put(observer, bVar);
        super.observe(lifecycleOwner, bVar);
    }
}
