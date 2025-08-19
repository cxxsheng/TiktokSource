package com.bytedance.android.livesdk.ktvimpl.base.sei;

import X.AbstractC650230PVq;
import X.C0PR7;
import X.C0PRG;
import X.C0PVX;
import X.C0PXP;
import X.C269880Ab9;
import X.C651190PZi;
import X.C651200PZj;
import X.C651210PZk;
import X.C651230PZm;
import X.C668970Q5s;
import X.InterfaceC497810JXk;
import Y.AConsumerS102S0100000_15;
import Y.AOSubscribeS766S0100000_15;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.schedulers.SingleScheduler;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadFactory;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class KtvSeiProcessor implements C0PR7, C0PVX, InterfaceC497810JXk {
    public final C651190PZi a;
    public String b;
    public Disposable c;
    public final List<Pair<C0PXP, Float>> d;
    public final Scheduler e;
    public final int f;
    public final ArrayBlockingQueue<C651210PZk> g;
    public final Function1<String, String> h;
    public FunctionReferenceImpl i;
    public boolean j;
    public final boolean k;
    public int l;

    public final void LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releaseAll");
        sb.append(", invoke class :");
        sb.append(KtvSeiProcessor.class.getSimpleName());
        ALogger.i("logKtvMainPath", StringBuilderCache.release(sb));
        this.j = true;
        this.g.clear();
        this.c.dispose();
        this.e.shutdown();
        ((ArrayList) this.a.a).clear();
        ((ArrayList) this.d).clear();
    }

    public final void LJFF() {
        if (this.g.isEmpty()) {
            return;
        }
        Observable observableSubscribeOn = Observable.create(new AOSubscribeS766S0100000_15(this, 3)).subscribeOn(this.e);
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        Disposable disposableSubscribe = RxUtilKt.LJ(observableSubscribeOn).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 484), 202), new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 485), 202));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.c = disposableSubscribe;
    }

    @Override // X.InterfaceC497810JXk
    public final void LIZIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        LIZLLL(this, info);
    }

    public final void LJI(C0PXP listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerByPriority:");
        sb.append(listener);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(KtvSeiProcessor.class.getSimpleName());
        ALogger.i("logKtvMainPath", StringBuilderCache.release(sb2));
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (Intrinsics.areEqual(pair.getFirst(), listener)) {
                ((ArrayList) this.d).remove(pair);
                return;
            }
        }
    }

    public KtvSeiProcessor(C651190PZi modelRepo) {
        Scheduler schedulerComputation;
        Intrinsics.checkNotNullParameter(modelRepo, "modelRepo");
        this.a = modelRepo;
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.c = emptyDisposable;
        this.d = new ArrayList();
        ReadOnlyProperty readOnlyProperty = C668970Q5s.i;
        KProperty<?>[] kPropertyArr = C668970Q5s.LIZ;
        if (!((Boolean) readOnlyProperty.getValue(null, kPropertyArr[241])).booleanValue()) {
            schedulerComputation = new SingleScheduler(new ThreadFactory() { // from class: X.0Gum
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    TransmitThread transmitThread = new TransmitThread(runnable, "ktv_sei_process_thread");
                    ThreadMethodProxy.setPriority(transmitThread, 10);
                    return transmitThread;
                }
            });
        } else {
            schedulerComputation = Schedulers.computation();
            Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation(...)");
        }
        this.e = schedulerComputation;
        int iIntValue = ((Number) C668970Q5s.LLZZ.getValue(null, kPropertyArr[228])).intValue();
        this.f = iIntValue;
        this.g = new ArrayBlockingQueue<>(iIntValue);
        C651230PZm c651230PZm = C651230PZm.LIZ;
        c651230PZm.getClass();
        this.h = new SeiDataInterceptor$ktvRoomInstance$1(c651230PZm);
        this.i = new SeiDataInterceptor$instance$1(c651230PZm);
        this.k = ((Boolean) C668970Q5s.h.getValue(null, kPropertyArr[240])).booleanValue();
        ((Boolean) C668970Q5s.d.getValue(null, kPropertyArr[236])).booleanValue();
    }

    @Override // X.InterfaceC497810JXk
    public final Pair<String, Integer> LIZ(JSONObject info) {
        Intrinsics.checkNotNullParameter(info, "info");
        try {
            C651190PZi c651190PZi = this.a;
            c651190PZi.getClass();
            C651200PZj c651200PZj = new C651200PZj(c651190PZi);
            while (c651200PZj.hasNext()) {
                Pair<? extends String, ? extends Class<? extends AbstractC650230PVq>> next = c651200PZj.next();
                String first = next.getFirst();
                next.getSecond();
                JSONObject jSONObjectOptJSONObject = info.optJSONObject(first);
                if (jSONObjectOptJSONObject != null) {
                    String str = first + '_' + jSONObjectOptJSONObject.optString("cmd") + '_' + jSONObjectOptJSONObject.optString("state");
                    int iOptInt = jSONObjectOptJSONObject.optInt("sync_index", -1);
                    if (iOptInt == -1) {
                        return null;
                    }
                    return new Pair<>(str, Integer.valueOf(iOptInt));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.sei.ktv30", "gstr1ipar", "java/lang/Exception", ProfileManager.VERSION);
            int i = this.l + 1;
            this.l = i;
            if (i < 5) {
                ALogger.e("getStreamInfoParam", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(info));
            }
        }
        return null;
    }

    @Override // X.C0PR7
    public final void LIZJ(C0PXP listener, float f) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerByPriority:");
        sb.append(listener);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(KtvSeiProcessor.class.getSimpleName());
        ALogger.i("logKtvMainPath", StringBuilderCache.release(sb2));
        ((ArrayList) this.d).add(TuplesKt.to(listener, Float.valueOf(f)));
        ArrayList arrayList = (ArrayList) this.d;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02Bg
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((Float) ((Pair) t2).getSecond(), (Float) ((Pair) t3).getSecond());
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.FunctionReferenceImpl] */
    public final void LIZLLL(C0PVX source, String seiData) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(seiData, "seiData");
        String str = (String) this.i.invoke(seiData);
        if (str == null) {
            return;
        }
        if (this.k && this.j) {
            ALogger.i("ktvseiprocessor", "has release");
            return;
        }
        if (this.g.size() >= this.f) {
            C0PRG.LJJJJ(C0PRG.LIZIZ, "cache_full", null, null, this.g, 22);
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addRawSeiData over size");
            sb.append(", invoke class :");
            sb.append(KtvSeiProcessor.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            this.g.clear();
        }
        this.g.offer(new C651210PZk(str, System.currentTimeMillis()));
        LJFF();
    }
}
