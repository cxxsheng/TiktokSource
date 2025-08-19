package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03lw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public class C982103lw<T> extends LiveData<T> {
    public int a = -1;
    public final Map<Observer<?>, C982103lw<T>.a<T>> b = new HashMap();
    public final TransmitHandler c;

    public C982103lw() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "QArchLiveDataImmutable_<init>_sMainHandler");
        this.c = transmitHandler;
    }

    /* renamed from: X.03lw$a */
    public final class a<R> implements Observer<R> {
        public final int a;
        public final Observer<? super R> b;
        public final boolean c;
        public final /* synthetic */ C982103lw<T> d;

        @Override // androidx.lifecycle.Observer
        public final void onChanged(R r) {
            if (!this.c && this.a >= this.d.a) {
                return;
            }
            this.b.onChanged(r);
        }

        public a(C982103lw c982103lw, int i, Observer observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            this.d = c982103lw;
            this.a = i;
            this.b = observer;
            this.c = false;
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void observeForever(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!((HashMap) this.b).containsKey(observer)) {
            a aVar = new a(this, this.a, observer);
            ((HashMap) this.b).put(observer, aVar);
            super.observeForever(aVar);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void removeObserver(Observer<? super T> observer) {
        T next;
        Object key;
        Intrinsics.checkNotNullParameter(observer, "observer");
        a aVar = (a) ((HashMap) this.b).remove(observer);
        if (aVar != null) {
            super.removeObserver(aVar);
            return;
        }
        super.removeObserver(observer);
        Iterator<T> it = ((HashMap) this.b).entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Map.Entry) next).getValue(), observer)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null && (key = entry.getKey()) != null) {
            ((HashMap) this.b).remove(key);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void observe(LifecycleOwner owner, Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!((HashMap) this.b).containsKey(observer)) {
            a aVar = new a(this, this.a, observer);
            ((HashMap) this.b).put(observer, aVar);
            super.observe(owner, aVar);
        }
    }
}
