package X;

import Y.ARunnableS160S0200000_27;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.exp.AdLiveDataObserveScatterExp;
import com.ss.android.ugc.aweme.ad.base.exp.AdLiveDataObserveScatterMob;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0tYA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1673830tYA<T> extends MutableLiveData<T> {
    public static final TransmitHandler h;
    public final String a;
    public int b;
    public final Map<Observer, C1673830tYA<T>.a<T>> c;
    public boolean d;
    public boolean e;
    public long f;
    public int g;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AdLifecycleLiveData_<clinit>_sMainHandler");
        h = transmitHandler;
    }

    public final void LIZ() {
        Iterator it = ((HashMap) this.c).entrySet().iterator();
        while (it.hasNext()) {
            a aVar = (a) ((Map.Entry) it.next()).getValue();
            if (aVar != null) {
                super.removeObserver(aVar);
            }
            it.remove();
        }
    }

    /* renamed from: X.0tYA$a */
    public class a<R> implements Observer<R> {
        public final int a;
        public final Observer<? super R> b;
        public final boolean c;
        public final boolean d;
        public final long e;
        public final LinkedHashMap<R, C1673830tYA<T>.RunnableC0000a<R>.a> f;

        /* renamed from: X.0tYA$a$a, reason: collision with other inner class name */
        public class RunnableC0000a implements Runnable {
            public CallbackRunnable _d_p;
            public final R a;
            public final long b = System.currentTimeMillis();
            public InterfaceC1233920i6d<R> c;
            public final Observer<? super R> d;
            public boolean e;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (!this.e) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        this.d.onChanged(this.a);
                        this.e = true;
                        if (!((Boolean) AdLiveDataObserveScatterMob.LIZ.getValue()).booleanValue()) {
                            C1673830tYA c1673830tYA = C1673830tYA.this;
                            c1673830tYA.f += jCurrentTimeMillis - this.b;
                            c1673830tYA.g++;
                        }
                        InterfaceC1233920i6d<R> interfaceC1233920i6d = this.c;
                        if (interfaceC1233920i6d != null) {
                            ((C1673840tYB) interfaceC1233920i6d).LIZ.remove(this.a);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ba.lif.AdLifecycleLiveData$NextObserver$LiveDataRunnable", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    C1259310ila.LIZ("AdLifecycleLiveData", C1673830tYA.this.a, th);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public RunnableC0000a(Object obj, Observer observer, C1673840tYB c1673840tYB) {
                this.a = obj;
                this.d = observer;
                this.c = c1673840tYB;
            }
        }

        @Override // androidx.lifecycle.Observer
        public final void onChanged(R r) {
            if (!this.c && this.a >= C1673830tYA.this.b) {
                return;
            }
            try {
                LIZ(r);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ba.lif.adl17", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                C1259310ila.LIZ("AdLifecycleLiveData", C1673830tYA.this.a, th);
            }
        }

        public final void LIZ(R r) {
            if (this.e != -1 && !C1673830tYA.this.e) {
                Observer<? super R> observer = this.b;
                LinkedHashMap<R, C1673830tYA<T>.RunnableC0000a<R>.a> linkedHashMap = this.f;
                Objects.requireNonNull(linkedHashMap);
                C1673830tYA<T>.RunnableC0000a<R>.a runnableC0000a = new RunnableC0000a(r, observer, new C1673840tYB(linkedHashMap));
                C1673830tYA<T>.RunnableC0000a<R>.a runnableC0000aRemove = this.f.remove(r);
                if (runnableC0000aRemove != null) {
                    if (this.d) {
                        C19853012fF.LJ(runnableC0000aRemove);
                    } else {
                        QmiHandler.removeCallbacks2(C1673830tYA.h, runnableC0000aRemove);
                    }
                }
                this.f.put(r, runnableC0000a);
                if (this.d) {
                    C19853012fF.LIZ(runnableC0000a);
                    return;
                } else {
                    C1673830tYA.h.postDelayed(runnableC0000a, this.e);
                    return;
                }
            }
            this.b.onChanged(r);
        }

        public a(int i, Observer<? super R> observer, boolean z) {
            boolean zLJ;
            if (!AdLiveDataObserveScatterExp.LIZ().LIZIZ()) {
                zLJ = false;
            } else {
                zLJ = AdLiveDataObserveScatterExp.LIZ().LJ();
            }
            this.d = zLJ;
            this.e = AdLiveDataObserveScatterExp.LIZIZ(C1673830tYA.this.a);
            this.f = new LinkedHashMap<>();
            this.a = i;
            this.b = observer;
            this.c = z;
        }
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void postValue(T t2) {
        h.post(new ARunnableS160S0200000_27(this, t2, 35));
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        this.b++;
        super.setValue(t2);
    }

    public C1673830tYA(String str) {
        this.b = -1;
        this.c = new HashMap();
        this.d = false;
        this.e = false;
        this.f = 0L;
        this.g = 0;
        this.a = str;
    }

    @Override // androidx.lifecycle.LiveData
    public final void observeForever(Observer<? super T> observer) {
        if (!((HashMap) this.c).containsKey(observer)) {
            a aVar = new a(this.b, observer, false);
            ((HashMap) this.c).put(observer, aVar);
            super.observeForever(aVar);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void removeObserver(Observer<? super T> observer) {
        C1673830tYA<T>.a<T> aVarRemove = this.c.remove(observer);
        if (aVarRemove != null) {
            super.removeObserver(aVarRemove);
            return;
        }
        if (observer instanceof a) {
            for (Map.Entry<Observer, C1673830tYA<T>.a<T>> entry : this.c.entrySet()) {
                if (observer.equals(entry.getValue())) {
                    Observer key = entry.getKey();
                    super.removeObserver(observer);
                    if (key != null) {
                        this.c.remove(key);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final void LIZIZ(boolean z) {
        Iterator it = ((HashMap) this.c).entrySet().iterator();
        while (it.hasNext()) {
            a aVar = (a) ((Map.Entry) it.next()).getValue();
            if (aVar != null) {
                Iterator it2 = aVar.f.entrySet().iterator();
                while (it2.hasNext()) {
                    a.RunnableC0000a runnableC0000a = (a.RunnableC0000a) ((Map.Entry) it2.next()).getValue();
                    runnableC0000a.c = null;
                    if (z) {
                        runnableC0000a.run();
                    } else {
                        runnableC0000a.e = true;
                    }
                }
                aVar.f.clear();
            }
        }
        int i = this.g;
        if (i > 0) {
            String str = this.a;
            long j = i;
            long j2 = this.f / j;
            if (AdLiveDataObserveScatterExp.LIZIZ(str) != -1 && !((Boolean) AdLiveDataObserveScatterMob.LIZ.getValue()).booleanValue()) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("avg_delay_time", j2);
                eventMapBuilderNewBuilder.appendParam("dispatch_count", j);
                eventMapBuilderNewBuilder.appendParam("name", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("ad_live_data_dispatch_cost_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ad.base.lifecycle.AdLifecycleLiveData", "com.ss.android.ugc.aweme.ad.base.lifecycle.AdLifecycleLiveData", "sendCostTimeMob", "(Ljava/lang/String;JJ)V", "0");
            }
        }
        this.f = 0L;
        this.g = 0;
    }

    @Override // androidx.lifecycle.LiveData
    public final void observe(LifecycleOwner lifecycleOwner, Observer<? super T> observer) {
        observe(lifecycleOwner, observer, false);
    }

    public C1673830tYA(String str, T t2) {
        super(t2);
        this.b = -1;
        this.c = new HashMap();
        this.d = false;
        this.e = false;
        this.f = 0L;
        this.g = 0;
        this.a = str;
    }

    public final void observe(LifecycleOwner lifecycleOwner, Observer<? super T> observer, boolean z) {
        if (((HashMap) this.c).containsKey(observer)) {
            return;
        }
        a aVar = new a(this.b, observer, z);
        ((HashMap) this.c).put(observer, aVar);
        if (this.d) {
            super.observeForever(aVar);
        } else {
            super.observe(lifecycleOwner, aVar);
        }
    }
}
