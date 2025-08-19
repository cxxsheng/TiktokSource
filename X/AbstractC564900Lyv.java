package X;

import X.C564810Lym;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lyv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC564900Lyv<T, K extends C564810Lym<T>> extends ViewModel {
    public static final /* synthetic */ int q = 0;
    public final C564890Lyu a;
    public final NextLiveData<K> b;
    public final MutableLiveData<Boolean> c;
    public final MutableLiveData<Boolean> d;
    public final MutableLiveData<Boolean> e;
    public final MutableLiveData<Boolean> f;
    public final NextLiveData<Boolean> g;
    public final NextLiveData<Boolean> h;
    public final NextLiveData<Boolean> i;
    public final NextLiveData<Boolean> j;
    public final NextLiveData<Boolean> k;
    public final NextLiveData<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final NextLiveData<Boolean> f1661m;
    public boolean n;
    public boolean o;
    public final AbstractC564900Lyv<T, K>.b p;

    public abstract Object Yk1(HashMap<String, Object> map, Continuation<? super List<? extends T>> continuation);

    public abstract Object Zk1(HashMap<String, Object> map, Continuation<? super List<? extends T>> continuation);

    public abstract Object al1(HashMap<String, Object> map, Continuation<? super List<? extends T>> continuation);

    public abstract C034B cl1();

    public final List<T> bl1() {
        List<T> list;
        K value = this.b.getValue();
        if (value == null || (list = value.LIZIZ) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public final void fl1() {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            NextLiveData<K> nextLiveData = this.b;
            nextLiveData.setValue(nextLiveData.getValue());
        } else {
            NextLiveData<K> nextLiveData2 = this.b;
            nextLiveData2.postValue(nextLiveData2.getValue());
        }
    }

    /* renamed from: X.0Lyv$b */
    public final class b {
        public final /* synthetic */ AbstractC564900Lyv<T, K> LIZ;

        public b(AbstractC564910Lyw abstractC564910Lyw) {
            this.LIZ = abstractC564910Lyw;
        }
    }

    public AbstractC564900Lyv(C564890Lyu config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        NextLiveData<K> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(cl1());
        this.b = nextLiveData;
        Boolean bool = Boolean.FALSE;
        this.c = new MutableLiveData<>(bool);
        this.d = new MutableLiveData<>(bool);
        this.e = new MutableLiveData<>(bool);
        this.f = new MutableLiveData<>(bool);
        this.g = new NextLiveData<>();
        this.h = new NextLiveData<>();
        this.i = new NextLiveData<>();
        new NextLiveData();
        new NextLiveData();
        this.j = new NextLiveData<>();
        this.k = new NextLiveData<>();
        this.l = new NextLiveData<>();
        this.f1661m = new NextLiveData<>();
        this.n = config.LIZIZ;
        this.o = config.LIZJ;
        this.p = new b((AbstractC564910Lyw) this);
    }

    public static void hl1(WatchLaterDataFlow watchLaterDataFlow, AbstractC564800Lyl operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        K value = watchLaterDataFlow.b.getValue();
        if (value != null) {
            value.LIZ(operation, "flow_unknown");
        }
    }

    public final Object dl1(HashMap<String, Object> map, Continuation<? super List<? extends T>> continuation) {
        if (this.a.LIZIZ) {
            Boolean value = this.e.getValue();
            Boolean bool = Boolean.FALSE;
            if (Intrinsics.areEqual(value, bool) && this.n && Intrinsics.areEqual(this.c.getValue(), bool)) {
                C619702Nc.LIZ(this.e, Boxing.boxBoolean(true));
                return Yk1(map, continuation);
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final Object el1(HashMap<String, Object> map, Continuation<? super List<? extends T>> continuation) {
        if (this.a.LIZJ) {
            Boolean value = this.f.getValue();
            Boolean bool = Boolean.FALSE;
            if (Intrinsics.areEqual(value, bool) && this.o && Intrinsics.areEqual(this.c.getValue(), bool)) {
                C619702Nc.LIZ(this.f, Boxing.boxBoolean(true));
                return Zk1(map, continuation);
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final Object il1(HashMap<String, Object> map, Continuation<? super List<? extends T>> continuation) {
        if (this.a.LIZ && !Intrinsics.areEqual(this.c.getValue(), Boxing.boxBoolean(true))) {
            Boolean value = this.c.getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value, bool)) {
                C619702Nc.LIZ(this.c, Boolean.FALSE);
            }
            if (Intrinsics.areEqual(this.d.getValue(), bool)) {
                C619702Nc.LIZ(this.d, Boolean.FALSE);
            }
            if (Intrinsics.areEqual(this.e.getValue(), bool)) {
                C619702Nc.LIZ(this.e, Boolean.FALSE);
            }
            if (Intrinsics.areEqual(this.f.getValue(), bool)) {
                C619702Nc.LIZ(this.f, Boolean.FALSE);
            }
            C619702Nc.LIZ(this.c, Boxing.boxBoolean(true));
            return al1(map, continuation);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void gl1(List<T> list, boolean z, boolean z2) {
        CrashlyticsWrapper.log("BaseDataFlowWithSuspend", "BaseDataFlowWithSuspend.onRefreshSuccess()");
        this.n = z;
        this.o = false;
        if (list.isEmpty()) {
            C619702Nc.LIZ(this.g, Boolean.TRUE);
        }
        K value = this.b.getValue();
        if (value != null) {
            value.LIZ(new C564850Lyq(list), "flow_refresh");
        }
        if (bl1().isEmpty() && !list.isEmpty()) {
            C619702Nc.LIZ(this.g, Boolean.TRUE);
        }
        C619702Nc.LIZ(this.i, Boolean.TRUE);
        C619702Nc.LIZ(this.c, Boolean.FALSE);
        fl1();
    }
}
