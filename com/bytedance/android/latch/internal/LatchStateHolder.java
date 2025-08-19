package com.bytedance.android.latch.internal;

import X.AbstractC1517550pU6;
import X.AbstractC1537010pzU;
import X.AbstractC1537130pzg;
import X.C1449160nhn;
import X.C1537140pzh;
import X.C1537160pzj;
import X.C1629430sOY;
import X.C607202Ih;
import X.InterfaceC1516730pSm;
import Y.AConsumerS145S0300000_31;
import android.text.TextUtils;
import com.bytedance.android.latch.LatchProcessOptions;
import com.bytedance.android.latch.internal.perf.LatchPerfMetricCollector;
import com.bytedance.android.latch.internal.util.LatchException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Maybe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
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
import kotlin.jvm.internal.ALambdaS607S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LatchStateHolder extends AbstractC1537010pzU implements InterfaceC1516730pSm {
    public final AbstractC1517550pU6 b;
    public final Function0<Unit> c;
    public final Function0<Unit> d;
    public final Function1<LatchException, Unit> e;
    public final Function0<AbstractC1537130pzg> f;
    public final LatchPerfMetricCollector g;
    public final CompositeDisposable h;
    public final BehaviorSubject<JSONObject> i;
    public final AtomicInteger j;
    public final PublishSubject<Pair<String, JSONObject>> k;
    public final Set<JsonPath> l;

    /* renamed from: m, reason: collision with root package name */
    public final C1449160nhn f5556m;
    public String n;

    @Override // X.InterfaceC1516730pSm
    public final Set<JsonPath> LIZ() {
        Set<JsonPath> _jsbPaths = this.l;
        Intrinsics.checkNotNullExpressionValue(_jsbPaths, "_jsbPaths");
        return _jsbPaths;
    }

    @Override // X.AbstractC1537010pzU
    public final void LIZLLL() {
        this.h.dispose();
    }

    /* loaded from: classes54.dex */
    public static final class JsonPath {
        public static final JsonPath LIZJ = new JsonPath("__root", null);
        public final String LIZ;
        public final JsonPath LIZIZ;

        public final Sequence<JsonPath> LIZ() {
            return SequencesKt__SequenceBuilderKt.sequence(new LatchStateHolder$JsonPath$walkBottomUp$1(this, null));
        }

        public JsonPath(String key, JsonPath jsonPath) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.LIZ = key;
            this.LIZIZ = jsonPath;
        }
    }

    @Override // X.InterfaceC1516730pSm
    public final Maybe<JSONObject> LIZJ() {
        AbstractC1537130pzg abstractC1537130pzgInvoke = this.f.invoke();
        if (abstractC1537130pzgInvoke instanceof C1537160pzj) {
            C1629430sOY c1629430sOYLJIIIIZZ = Maybe.LJIIIIZZ(new LatchException(-1003, "Script content still loading", null));
            Intrinsics.checkNotNullExpressionValue(c1629430sOYLJIIIIZZ, "error(\n            Latch…\"\n            )\n        )");
            return c1629430sOYLJIIIIZZ;
        }
        if (abstractC1537130pzgInvoke instanceof C1537140pzh) {
            C1629430sOY c1629430sOYLJIIIIZZ2 = Maybe.LJIIIIZZ(((C1537140pzh) abstractC1537130pzgInvoke).LIZ);
            Intrinsics.checkNotNullExpressionValue(c1629430sOYLJIIIIZZ2, "error(state.exception)");
            return c1629430sOYLJIIIIZZ2;
        }
        Maybe<JSONObject> maybeFirstElement = this.i.firstElement();
        Intrinsics.checkNotNullExpressionValue(maybeFirstElement, "jsonValueSubject.firstElement()");
        return maybeFirstElement;
    }

    public final List<Pair<JsonPath, JSONObject>> LJ(Object obj) {
        if ((obj instanceof JSONObject) && Intrinsics.areEqual(((JSONObject) obj).optString("__type"), "jsb")) {
            return CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to(JsonPath.LIZJ, obj));
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1516730pSm
    public final void LIZIZ(JSONObject json) {
        String str;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(json, "json");
        C1449160nhn c1449160nhn = this.f5556m;
        Boolean bool = Boolean.TRUE;
        String str2 = c1449160nhn.LIZ.get(c1449160nhn.LIZIZ);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        Comparable comparable = null;
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
            if (str2 == 0) {
                numValueOf = null;
            } else {
                try {
                    numValueOf = Integer.valueOf(Integer.parseInt(str2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.lat.in.lat3", "attcom2", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (numValueOf instanceof Boolean) {
                comparable = numValueOf;
            }
            Boolean bool2 = (Boolean) comparable;
            if (bool2 != null) {
                bool = bool2;
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            if (str2 != 0 && !Intrinsics.areEqual(str2, ProfileManager.VERSION) && Intrinsics.areEqual(str2, "0")) {
                bool = Boolean.FALSE;
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
            boolean z = str2 instanceof Boolean;
            Boolean bool3 = str2;
            if (!z) {
                bool3 = null;
            }
            Boolean bool4 = bool3;
            if (bool4 != null) {
                bool = bool4;
            }
        }
        if (bool.booleanValue() && (str = this.n) != null && !TextUtils.equals(str, json.optString("version"))) {
            this.e.invoke(new LatchException(-1004, "template version is invalid.", null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI(JSONObject returnValue) throws JSONException {
        List<Pair<JsonPath, JSONObject>> listEmptyList;
        LatchPerfMetricCollector.TransferType transferType;
        Intrinsics.checkNotNullParameter(returnValue, "returnValue");
        if (returnValue.has("data")) {
            Object result = returnValue.get("data");
            if (result instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) result;
                if (Intrinsics.areEqual(jSONObject.optString("__type"), "jsb")) {
                    listEmptyList = LJ(result);
                } else {
                    listEmptyList = new ArrayList<>();
                    LJFF(jSONObject, JsonPath.LIZJ, new ALambdaS607S0200000_31(this, (LatchStateHolder) listEmptyList, (List<Pair<JsonPath, JSONObject>>) 3));
                }
            } else {
                Intrinsics.checkNotNullExpressionValue(result, "result");
                listEmptyList = LJ(result);
            }
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LatchPerfMetricCollector latchPerfMetricCollector = this.g;
        if (!listEmptyList.isEmpty()) {
            transferType = LatchPerfMetricCollector.TransferType.OPTIMIZE;
        } else {
            transferType = LatchPerfMetricCollector.TransferType.NORMAL;
        }
        latchPerfMetricCollector.LJFF(transferType);
        Iterator<T> it = listEmptyList.iterator();
        while (it.hasNext()) {
            this.l.add(((Pair) it.next()).getFirst());
        }
        this.i.onNext(returnValue);
        this.j.set(listEmptyList.size());
        Iterator<T> it2 = listEmptyList.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            JsonPath jsonPath = (JsonPath) pair.getFirst();
            JSONObject jSONObject2 = (JSONObject) pair.getSecond();
            this.l.add(jsonPath);
            AbstractC1517550pU6 abstractC1517550pU6 = this.b;
            String string = JSONObjectProtectorUtils.getString(jSONObject2, "__callback_id");
            Intrinsics.checkNotNullExpressionValue(string, "this.getString(\"__callback_id\")");
            C607202Ih.LIZLLL(abstractC1517550pU6.LIZ(string).subscribe(new AConsumerS145S0300000_31(jsonPath, this, jSONObject2, 0)), this.h);
        }
        this.c.invoke();
        if (this.j.get() == 0) {
            this.d.invoke();
        }
    }

    public static final void LJFF(JSONObject jSONObject, JsonPath jsonPath, Function2<? super JsonPath, ? super JSONObject, Boolean> function2) throws JSONException {
        JSONObject jSONObject2;
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "this.keys()");
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Object obj = jSONObject.get(key);
            if ((obj instanceof JSONObject) && (jSONObject2 = (JSONObject) obj) != null) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                JsonPath jsonPath2 = new JsonPath(key, jsonPath);
                if (!function2.invoke(jsonPath2, jSONObject2).booleanValue()) {
                    LJFF(jSONObject2, jsonPath2, function2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LatchStateHolder(AbstractC1517550pU6 methodListenerStore, Function0<Unit> jsEvaluationFinishCallback, Function0<Unit> allFinishCallback, Function1<? super LatchException, Unit> errorCallback, Function0<? extends AbstractC1537130pzg> currentState, LatchPerfMetricCollector perfMetric, LatchProcessOptions options) {
        Intrinsics.checkNotNullParameter(methodListenerStore, "methodListenerStore");
        Intrinsics.checkNotNullParameter(jsEvaluationFinishCallback, "jsEvaluationFinishCallback");
        Intrinsics.checkNotNullParameter(allFinishCallback, "allFinishCallback");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        Intrinsics.checkNotNullParameter(perfMetric, "perfMetric");
        Intrinsics.checkNotNullParameter(options, "options");
        this.b = methodListenerStore;
        this.c = jsEvaluationFinishCallback;
        this.d = allFinishCallback;
        this.e = errorCallback;
        this.f = currentState;
        this.g = perfMetric;
        this.h = new CompositeDisposable();
        BehaviorSubject<JSONObject> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create<JSONObject>()");
        this.i = behaviorSubjectCreate;
        this.j = new AtomicInteger(0);
        PublishSubject<Pair<String, JSONObject>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create<Pair<String, JSONObject>>()");
        this.k = publishSubjectCreate;
        this.l = Collections.newSetFromMap(new ConcurrentHashMap());
        this.f5556m = new C1449160nhn(options.LJFF, "enableCheckVersion");
    }
}
