package X;

import com.bytedance.android.latch.internal.LatchStateHolder;
import com.bytedance.android.latch.internal.perf.LatchPerfMetricCollector;
import io.reactivex.Maybe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pzc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537090pzc extends AbstractC1537010pzU implements InterfaceC1516730pSm {
    public final AbstractC1517550pU6 b;
    public final Function0<AbstractC1537130pzg> c;
    public final Function1<JSONObject, Unit> d;
    public final LatchPerfMetricCollector e;
    public final CompositeDisposable f;
    public final PublishSubject<Pair<String, JSONObject>> g;
    public final AtomicInteger h;
    public final BehaviorSubject<JSONObject> i;
    public final Set<LatchStateHolder.JsonPath> j;

    @Override // X.InterfaceC1516730pSm
    public final Set<LatchStateHolder.JsonPath> LIZ() {
        Set<LatchStateHolder.JsonPath> _jsbPaths = this.j;
        Intrinsics.checkNotNullExpressionValue(_jsbPaths, "_jsbPaths");
        return _jsbPaths;
    }

    @Override // X.AbstractC1537010pzU
    public final void LIZLLL() {
        this.f.dispose();
    }

    @Override // X.InterfaceC1516730pSm
    public final Maybe<JSONObject> LIZJ() {
        AbstractC1537130pzg abstractC1537130pzgInvoke = this.c.invoke();
        if (abstractC1537130pzgInvoke instanceof C1537140pzh) {
            C1629430sOY c1629430sOYLJIIIIZZ = Maybe.LJIIIIZZ(((C1537140pzh) abstractC1537130pzgInvoke).LIZ);
            Intrinsics.checkNotNullExpressionValue(c1629430sOYLJIIIIZZ, "error(state.exception)");
            return c1629430sOYLJIIIIZZ;
        }
        Maybe<JSONObject> maybeFirstElement = this.i.firstElement();
        Intrinsics.checkNotNullExpressionValue(maybeFirstElement, "jsonValueSubject.firstElement()");
        return maybeFirstElement;
    }

    @Override // X.InterfaceC1516730pSm
    public final void LIZIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.d.invoke(json);
    }

    public final List<Pair<LatchStateHolder.JsonPath, JSONObject>> LJ(Object obj) {
        if ((obj instanceof JSONObject) && C618202Mn.LIZLLL((JSONObject) obj)) {
            LatchStateHolder.JsonPath jsonPath = LatchStateHolder.JsonPath.LIZJ;
            return CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to(LatchStateHolder.JsonPath.LIZJ, obj));
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final void LJFF(JSONObject jSONObject, LatchStateHolder.JsonPath jsonPath, Function2<? super LatchStateHolder.JsonPath, ? super JSONObject, Boolean> function2) {
        JSONObject jSONObject2;
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "this.keys()");
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Object obj = jSONObject.get(key);
            if ((obj instanceof JSONObject) && (jSONObject2 = (JSONObject) obj) != null) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                LatchStateHolder.JsonPath jsonPath2 = new LatchStateHolder.JsonPath(key, jsonPath);
                if (!function2.invoke(jsonPath2, jSONObject2).booleanValue()) {
                    LJFF(jSONObject2, jsonPath2, function2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1537090pzc(AbstractC1517550pU6 methodListenerStore, Function0<? extends AbstractC1537130pzg> currentState, Function1<? super JSONObject, Unit> componentAttached, LatchPerfMetricCollector perfMetric) {
        Intrinsics.checkNotNullParameter(methodListenerStore, "methodListenerStore");
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        Intrinsics.checkNotNullParameter(componentAttached, "componentAttached");
        Intrinsics.checkNotNullParameter(perfMetric, "perfMetric");
        this.b = methodListenerStore;
        this.c = currentState;
        this.d = componentAttached;
        this.e = perfMetric;
        this.f = new CompositeDisposable();
        PublishSubject<Pair<String, JSONObject>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create<Pair<String, JSONObject>>()");
        this.g = publishSubjectCreate;
        this.h = new AtomicInteger(0);
        BehaviorSubject<JSONObject> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create<JSONObject>()");
        this.i = behaviorSubjectCreate;
        this.j = Collections.newSetFromMap(new ConcurrentHashMap());
    }
}
