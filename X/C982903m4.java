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

/* renamed from: X.03m4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public class C982903m4<T> extends LiveData<T> {
    public int a = -1;
    public final Map<Observer<?>, C982903m4<T>.a<T>> b = new HashMap();
    public final TransmitHandler c;

    public C982903m4() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "QArchLiveDataImmutable_<init>_sMainHandler");
        this.c = transmitHandler;
    }

    @Override // androidx.lifecycle.LiveData
    public final void observeForever(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        observeForever(observer, false);
    }

    /* renamed from: X.03m4$a */
    public final class a<R> implements Observer<R> {
        public final int a;
        public final Observer<? super R> b;
        public final boolean c;
        public final /* synthetic */ C982903m4<T> d;

        @Override // androidx.lifecycle.Observer
        public final void onChanged(R r) {
            if (!this.c && this.a >= this.d.a) {
                return;
            }
            this.b.onChanged(r);
        }

        public a(C982903m4 c982903m4, int i, Observer<? super R> observer, boolean z) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            this.d = c982903m4;
            this.a = i;
            this.b = observer;
            this.c = z;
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
        observe(owner, observer, false);
    }

    public final void observeForever(Observer<? super T> observer, boolean z) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (((HashMap) this.b).containsKey(observer)) {
            return;
        }
        a aVar = new a(this, this.a, observer, z);
        ((HashMap) this.b).put(observer, aVar);
        super.observeForever(aVar);
    }

    public final void observe(LifecycleOwner owner, Observer observer, boolean z) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (((HashMap) this.b).containsKey(observer)) {
            return;
        }
        a aVar = new a(this, this.a, observer, z);
        ((HashMap) this.b).put(observer, aVar);
        super.observe(owner, aVar);
    }
}
