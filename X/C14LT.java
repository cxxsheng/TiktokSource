package X;

import Y.ACallableS68S0300000_40;
import Y.AFunctionS472S0100000_40;
import android.os.Looper;
import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.observers.LambdaObserver;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS263S0300000_40;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14LT, reason: invalid class name */
/* loaded from: classes36.dex */
public class C14LT implements Disposable {
    public static final Scheduler e;
    public final C14LV a;
    public final SparseArray<LinkedList<RecyclerView.ViewHolder>> b;
    public final LinkedHashMap<Integer, C14LU> c;
    public final CompositeDisposable d;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d.isDisposed();
    }

    static {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.LJFF = 60L;
        Scheduler schedulerFrom = Schedulers.from(ThreadPoolHelper.createExecutor(builderNewBuilder.build()));
        Intrinsics.checkNotNullExpressionValue(schedulerFrom, "from(...)");
        e = schedulerFrom;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.d.dispose();
        try {
            this.b.clear();
            this.c.clear();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.uti.vie46", "rel", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e2);
        }
    }

    public final void LIZ() {
        if (this.c.size() == 0) {
            return;
        }
        Collection<C14LU> collectionValues = this.c.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((C14LU) it.next()).dispose();
        }
    }

    public final void LIZLLL() {
        LambdaObserver lambdaObserverLIZIZ;
        if (isDisposed() || this.c.size() == 0) {
            return;
        }
        Collection<C14LU> collectionValues = this.c.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (C14LU c14lu : collectionValues) {
            c14lu.dispose();
            C14LT c14lt = c14lu.d;
            if (c14lt.isDisposed()) {
                lambdaObserverLIZIZ = null;
            } else {
                lambdaObserverLIZIZ = c14lt.LIZIZ(0L, new ALambdaS565S0200000_40(c14lu, c14lt, 30));
            }
            c14lu.b = lambdaObserverLIZIZ;
        }
    }

    public C14LT(C14LV preloadHelper) {
        Intrinsics.checkNotNullParameter(preloadHelper, "preloadHelper");
        this.a = preloadHelper;
        this.b = new SparseArray<>();
        this.c = new LinkedHashMap<>();
        this.d = new CompositeDisposable();
    }

    public final RecyclerView.ViewHolder LIZJ(int i) {
        String str;
        RecyclerView.ViewHolder viewHolderPoll = null;
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            return null;
        }
        LinkedList<RecyclerView.ViewHolder> linkedList = this.b.get(i);
        if (linkedList != null) {
            synchronized (linkedList) {
                viewHolderPoll = linkedList.poll();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        if (viewHolderPoll != null) {
            str = "cache hit: ";
        } else {
            str = "no cache: ";
        }
        sb.append(str);
        sb.append(i);
        StringBuilderCache.release(sb);
        return viewHolderPoll;
    }

    public final void LJ(C143W config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C14LU c14lu = this.c.get(Integer.valueOf(config.LIZ));
        if (c14lu != null) {
            c14lu.dispose();
        }
        this.c.put(Integer.valueOf(config.LIZ), new C14LU(this, config));
    }

    public final void LJFF(C14LU c14lu, boolean z) {
        LinkedList<RecyclerView.ViewHolder> linkedList = this.b.get(c14lu.a.LIZ);
        if (linkedList != null) {
            synchronized (linkedList) {
                if (!z) {
                    linkedList.clear();
                } else {
                    while (linkedList.size() > 0) {
                        RecyclerView.ViewHolder viewHolderPoll = linkedList.poll();
                        if (viewHolderPoll != null) {
                            this.a.LIZIZ(viewHolderPoll);
                        }
                    }
                }
            }
        }
    }

    public final LambdaObserver LIZIZ(long j, Function0 function0) {
        C925940a5t c925940a5t = Functions.LIZLLL;
        LambdaObserver lambdaObserver = new LambdaObserver(c925940a5t, c925940a5t, Functions.LIZJ, c925940a5t);
        if (j <= 0) {
            Observable.fromCallable(new ACallableS68S0300000_40(function0, this, lambdaObserver, 7)).subscribeOn(e).subscribe(lambdaObserver);
        } else {
            Observable.just(1).delay(j, TimeUnit.MILLISECONDS).map(new AFunctionS472S0100000_40(new ALambdaS263S0300000_40(function0, (Function0<Unit>) this, (C14LT) lambdaObserver, (LambdaObserver<Object>) 24), 17)).subscribeOn(e).subscribe(lambdaObserver);
        }
        this.d.add(lambdaObserver);
        return lambdaObserver;
    }
}
