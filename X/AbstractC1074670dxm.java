package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0dxm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1074670dxm<T> extends LiveData<T> {
    public static final TransmitHandler c;
    public final HashMap<Observer<? super T>, AbstractC1074670dxm<T>.b<? super T>> a;
    public int b;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HandyLiveData_<clinit>_mainHandler");
        c = transmitHandler;
    }

    public AbstractC1074670dxm() {
        this.a = new HashMap<>();
        this.b = -1;
    }

    public AbstractC1074670dxm(T t2) {
        super(t2);
        this.a = new HashMap<>();
        this.b = -1;
    }

    @Override // androidx.lifecycle.LiveData
    public void postValue(final T t2) {
        c.post(new Runnable(this) { // from class: X.0Auo
            public CallbackRunnable _d_p;
            public final /* synthetic */ AbstractC1074670dxm<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setValue(t2);
            }
        });
    }

    @Override // androidx.lifecycle.LiveData
    public void setValue(T t2) {
        this.b++;
        super.setValue(t2);
    }

    public final void LJ(com.ss.android.ugc.aweme.compat.nullable.Observer observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZJ(observer, AFLambdaS377S0000000_19.get$arr$(106));
    }

    @Override // androidx.lifecycle.LiveData
    @Deprecated(message = "Deprecated", replaceWith = @ReplaceWith(expression = "observeLastForever", imports = {}))
    public final void observeForever(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZJ(observer, AFLambdaS377S0000000_19.get$arr$(106));
    }

    /* renamed from: X.0dxm$b */
    public final class b<T> implements Observer<T> {
        public final int a;
        public final Observer<? super T> b;
        public final boolean c;
        public final Function1<T, Boolean> d;
        public final /* synthetic */ AbstractC1074670dxm<T> e;

        @Override // androidx.lifecycle.Observer
        public final void onChanged(T t2) {
            if ((!this.c && this.a >= this.e.b) || !this.d.invoke(t2).booleanValue()) {
                return;
            }
            this.b.onChanged(t2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC1074670dxm abstractC1074670dxm, int i, Observer<? super T> originObserver, boolean z, Function1<? super T, Boolean> check) {
            Intrinsics.checkNotNullParameter(originObserver, "originObserver");
            Intrinsics.checkNotNullParameter(check, "check");
            this.e = abstractC1074670dxm;
            this.a = i;
            this.b = originObserver;
            this.c = z;
            this.d = check;
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void removeObserver(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        AbstractC1074670dxm<T>.b<? super T> bVarRemove = this.a.remove(observer);
        if (bVarRemove != null) {
            super.removeObserver(bVarRemove);
            return;
        }
        if (b.class.isAssignableFrom(observer.getClass())) {
            Set<Map.Entry<Observer<? super T>, AbstractC1074670dxm<T>.b<? super T>>> setEntrySet = this.a.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Intrinsics.checkNotNull(entry);
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                if (Intrinsics.areEqual(observer, value)) {
                    super.removeObserver(observer);
                    TypeIntrinsics.asMutableMap(this.a).remove(key);
                    return;
                }
            }
        }
    }

    public final void LIZJ(Observer observer, Function1 function1) {
        if (this.a.containsKey(observer)) {
            return;
        }
        AbstractC1074670dxm<T>.b<? super T> bVar = new b<>(this, this.b, observer, true, function1);
        this.a.put(observer, bVar);
        super.observeForever(bVar);
    }

    public final void LIZLLL(LifecycleOwner owner, Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZ(owner, observer, true, AFLambdaS377S0000000_19.get$arr$(105));
    }

    public final void LJFF(LifecycleOwner owner, Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZ(owner, observer, false, AFLambdaS377S0000000_19.get$arr$(105));
    }

    @Override // androidx.lifecycle.LiveData
    @Deprecated(message = "Deprecated", replaceWith = @ReplaceWith(expression = "observeLast", imports = {}))
    public final void observe(LifecycleOwner owner, Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZ(owner, observer, true, AFLambdaS377S0000000_19.get$arr$(105));
    }

    public final void LJI(LifecycleOwner owner, Function1<? super T, Boolean> check, Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(check, "check");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZ(owner, observer, false, check);
    }

    public final void LIZ(LifecycleOwner lifecycleOwner, Observer<? super T> observer, boolean z, Function1<? super T, Boolean> function1) {
        if (this.a.containsKey(observer)) {
            return;
        }
        AbstractC1074670dxm<T>.b<? super T> bVar = new b<>(this, this.b, observer, z, function1);
        this.a.put(observer, bVar);
        super.observe(lifecycleOwner, bVar);
    }
}
