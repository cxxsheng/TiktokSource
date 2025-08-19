package com.bytedance.android.latch.prefetch.internal;

import X.AbstractC1517550pU6;
import X.AbstractC1537130pzg;
import X.C1536900pzJ;
import X.C1537090pzc;
import X.C1537140pzh;
import X.C1537160pzj;
import X.C1537170pzk;
import X.C607202Ih;
import X.C618202Mn;
import X.InterfaceC1527470pk6;
import X.InterfaceC1537020pzV;
import X.InterfaceC1537030pzW;
import X.InterfaceC617402Mf;
import X.InterfaceC618002Ml;
import Y.AConsumerS145S0300000_31;
import Y.AConsumerS282S0200000_31;
import android.content.Context;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.android.latch.LatchProcessOptions;
import com.bytedance.android.latch.internal.AbsLatchProcess;
import com.bytedance.android.latch.internal.LatchStateHolder;
import com.bytedance.android.latch.internal.perf.LatchPerfMetricCollector;
import com.bytedance.android.latch.internal.util.LatchException;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS968S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class NativePrefetchProcess extends AbsLatchProcess {
    public final InterfaceC1537020pzV j;
    public final Context k;
    public final InterfaceC618002Ml l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f5557m;
    public final C1537090pzc n;
    public final AtomicBoolean o;
    public final BehaviorSubject<AbstractC1537130pzg> p;
    public final Lazy<NativePrefetchProcess$lynxModuleCreation$1$1> q;

    @Override // X.AbstractC1537010pzU
    public void LIZLLL() {
    }

    public abstract InterfaceC617402Mf LJFF();

    @Override // com.bytedance.android.latch.internal.AbsLatchProcess, X.InterfaceC1527580pkH
    public final List<InterfaceC1527470pk6> LLJJIII() {
        List<InterfaceC1527470pk6> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(this.q.getValue());
        listMutableListOf.addAll(super.LLJJIII());
        return listMutableListOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJII() throws JSONException {
        List<Pair<LatchStateHolder.JsonPath, JSONObject>> listEmptyList;
        LatchPerfMetricCollector.TransferType transferType;
        this.g.LIZIZ();
        this.g.LIZJ();
        JSONObject returnValue = C607202Ih.LIZ(TuplesKt.to("data", this.j.LIZIZ(this.c, this.l, LJFF())));
        this.g.LJIIIIZZ();
        C1537090pzc c1537090pzc = this.n;
        c1537090pzc.getClass();
        Intrinsics.checkNotNullParameter(returnValue, "returnValue");
        if (returnValue.has("data")) {
            Object result = returnValue.get("data");
            if (result instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) result;
                if (C618202Mn.LIZLLL(jSONObject)) {
                    listEmptyList = c1537090pzc.LJ(result);
                } else {
                    listEmptyList = new ArrayList<>();
                    C1537090pzc.LJFF(jSONObject, LatchStateHolder.JsonPath.LIZJ, new ALambdaS968S0100000_31(listEmptyList, (List<Pair<LatchStateHolder.JsonPath, JSONObject>>) 3));
                }
            } else {
                Intrinsics.checkNotNullExpressionValue(result, "result");
                listEmptyList = c1537090pzc.LJ(result);
            }
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LatchPerfMetricCollector latchPerfMetricCollector = c1537090pzc.e;
        if (true ^ listEmptyList.isEmpty()) {
            transferType = LatchPerfMetricCollector.TransferType.OPTIMIZE;
        } else {
            transferType = LatchPerfMetricCollector.TransferType.NORMAL;
        }
        latchPerfMetricCollector.LJFF(transferType);
        Iterator<T> it = listEmptyList.iterator();
        while (it.hasNext()) {
            c1537090pzc.j.add(((Pair) it.next()).getFirst());
        }
        c1537090pzc.i.onNext(returnValue);
        c1537090pzc.h.set(listEmptyList.size());
        Iterator<T> it2 = listEmptyList.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            LatchStateHolder.JsonPath jsonPath = (LatchStateHolder.JsonPath) pair.getFirst();
            JSONObject jSONObject2 = (JSONObject) pair.getSecond();
            c1537090pzc.j.add(jsonPath);
            C607202Ih.LIZLLL(c1537090pzc.b.LIZ(C618202Mn.LIZJ(jSONObject2)).subscribe(new AConsumerS145S0300000_31(jsonPath, c1537090pzc, jSONObject2, 1)), c1537090pzc.f);
        }
        c1537090pzc.h.get();
        LJIIIIZZ(C1537170pzk.LIZ);
    }

    private final void LJIIIIZZ(AbstractC1537130pzg abstractC1537130pzg) {
        AbstractC1537130pzg value = this.p.getValue();
        if (value != null) {
            if (value instanceof C1537140pzh) {
                return;
            }
            this.p.onNext(abstractC1537130pzg);
            return;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public final void LJ(Function1<? super JSONObject, Unit> updateListener) {
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
        C607202Ih.LIZLLL(this.n.g.filter(new Predicate() { // from class: X.0pzf
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return this.a.o.get();
            }
        }).subscribe(new AConsumerS282S0200000_31(this, updateListener, 2)), this.f5557m);
    }

    public final void LJI(JSONObject jSONObject) {
        C1536900pzJ c1536900pzJ;
        InterfaceC1537030pzW interfaceC1537030pzW;
        String version = jSONObject.optString("version", "");
        InterfaceC1537020pzV interfaceC1537020pzV = this.j;
        Intrinsics.checkNotNullExpressionValue(version, "version");
        if (!interfaceC1537020pzV.LIZ(version)) {
            this.f.put("prefetchStatusCode", -2006);
            this.f.put("prefetchErrMsg", "prefetch: version not match");
            LJIIIIZZ(new C1537140pzh(new LatchException(-2006, "prefetch: version not match", null)));
            LatchOptions latchOptions = this.b;
            if ((latchOptions instanceof C1536900pzJ) && (c1536900pzJ = (C1536900pzJ) latchOptions) != null && (interfaceC1537030pzW = c1536900pzJ.LJ) != null) {
                interfaceC1537030pzW.LJJZ(this.c);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativePrefetchProcess(InterfaceC1537020pzV handler, Context context, LatchOptions options, String pageUrl, InterfaceC618002Ml dataHolder, LatchPerfMetricCollector perfMetric, LatchProcessOptions processOptions, AbstractC1517550pU6 methodListenerStore) {
        super(options, pageUrl, "native", perfMetric, methodListenerStore, processOptions);
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(perfMetric, "perfMetric");
        Intrinsics.checkNotNullParameter(processOptions, "processOptions");
        Intrinsics.checkNotNullParameter(methodListenerStore, "methodListenerStore");
        this.j = handler;
        this.k = context;
        this.l = dataHolder;
        this.f5557m = new CompositeDisposable();
        this.n = new C1537090pzc(this.d, new ALambdaS862S0100000_31(this, 69), new NativePrefetchProcess$createStateHolder$2(this), perfMetric);
        this.o = new AtomicBoolean(false);
        BehaviorSubject<AbstractC1537130pzg> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(C1537160pzj.LIZ);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(BaseLatchProcess.State.Loading)");
        this.p = behaviorSubjectCreateDefault;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 70));
    }
}
