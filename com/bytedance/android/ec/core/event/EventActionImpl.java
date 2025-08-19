package com.bytedance.android.ec.core.event;

import X.C0D8C;
import X.C324260Cgf;
import X.C330070Cq2;
import Y.AActionS70S1200000_7;
import Y.AConsumerS95S0100000_7;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.event.eventdumper.ECEventDumper;
import com.bytedance.android.ec.host.api.log.IECHostLogService;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Completable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS58S1000000_7;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class EventActionImpl implements IEventAction {
    public final Lazy contextParams$delegate;
    public final IECHostLogService hostLogService;

    public EventActionImpl() {
        this(null, 1, null);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void bindMonitorId(Long l) {
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void clearEventParams() {
        getContextParams().clear();
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public Map<String, String> getBaseParams() {
        return getContextParams();
    }

    private final Map<String, String> getContextParams() {
        return (Map) this.contextParams$delegate.getValue();
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public String getBaseParamsJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : getContextParams().entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public EventActionImpl(IECHostLogService hostLogService) {
        Intrinsics.checkNotNullParameter(hostLogService, "hostLogService");
        this.hostLogService = hostLogService;
        this.contextParams$delegate = LazyKt__LazyJVMKt.lazy((EventActionImpl$contextParams$2) new Function0<RenamedArrayMap<String, String>>() { // from class: com.bytedance.android.ec.core.event.EventActionImpl$contextParams$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ RenamedArrayMap<String, String> invoke() {
                RenamedArrayMap<String, String> renamedArrayMap = new RenamedArrayMap<>();
                C330070Cq2.LIZ.getClass();
                renamedArrayMap.put("data_type", C330070Cq2.LIZ("commerce_data"));
                renamedArrayMap.put("EVENT_ORIGIN_FEATURE", C330070Cq2.LIZ("TEMAI"));
                return renamedArrayMap;
            }
        });
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void appendEventParams(Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        MapsKt__MapsKt.putAll(getContextParams(), SequencesKt___SequencesKt.filter(ArraysKt___ArraysKt.asSequence(params), (AnonymousClass1) new Function1<Pair<? extends String, ? extends String>, Boolean>() { // from class: com.bytedance.android.ec.core.event.EventActionImpl.appendEventParams.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends String, ? extends String> pair) {
                Pair<? extends String, ? extends String> it = pair;
                Intrinsics.checkNotNullParameter(it, "it");
                String second = it.getSecond();
                boolean z = false;
                if (second != null && second.length() > 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }));
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void initEventContext(Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        MapsKt__MapsKt.putAll(getContextParams(), SequencesKt___SequencesKt.filter(ArraysKt___ArraysKt.asSequence(params), (C2427791) new Function1<Pair<? extends String, ? extends String>, Boolean>() { // from class: com.bytedance.android.ec.core.event.EventActionImpl.initEventContext.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends String, ? extends String> pair) {
                Pair<? extends String, ? extends String> it = pair;
                Intrinsics.checkNotNullParameter(it, "it");
                String second = it.getSecond();
                boolean z = false;
                if (second != null && second.length() > 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }));
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void appendEventParams(Map<String, String> paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Map<String, String> contextParams = getContextParams();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : paramsMap.entrySet()) {
            String value = entry.getValue();
            if (value != null && value.length() > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        contextParams.putAll(linkedHashMap);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void initEventContext(Map<String, String> paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Map<String, String> contextParams = getContextParams();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : paramsMap.entrySet()) {
            String value = entry.getValue();
            if (value != null && value.length() > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        contextParams.putAll(linkedHashMap);
    }

    public final void logEventIfNeed(String str, Map<String, String> map) {
        if (ECAppInfoService.INSTANCE.isDebug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<<<=========");
            sb.append(str);
            sb.append(" start =========>>>\n");
            new StringBuilder(StringBuilderCache.release(sb));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((String) entry.getKey());
                sb2.append(" -> ");
                sb2.append((String) entry.getValue());
                sb2.append('\n');
                StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("<<<=========");
            sb3.append(str);
            sb3.append(" end =========>>>");
            StringBuilderCache.release(sb3);
        }
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void doEventAction(String actionName, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        Map<String, ? extends Object> mapPlus = MapsKt__MapsKt.plus(getContextParams(), params);
        Completable completableFromAction = Completable.fromAction(new AActionS70S1200000_7(this, actionName, mapPlus, 1));
        Intrinsics.checkNotNullExpressionValue(completableFromAction, "fromAction(...)");
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(completableFromAction).subscribe(new Action() { // from class: X.0D8A
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS95S0100000_7((Function1) new ALambdaS58S1000000_7(actionName, 1), 6));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.globalScope(disposableSubscribe);
        ECEventDumper.Companion.hookHere(actionName, mapPlus, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EventActionImpl(IECHostLogService iECHostLogService, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            C0D8C.LIZ.getClass();
            iECHostLogService = ECEventService.INSTANCE;
        }
        this(iECHostLogService);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.Map] */
    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void doAnyEventAction(String actionName, Map<String, ? extends Object> map, Pair<String, ? extends Object>... params) throws Throwable {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? Plus = MapsKt__MapsKt.plus(getContextParams(), params);
        objectRef.element = Plus;
        if (map != null) {
            objectRef.element = MapsKt__MapsKt.plus((Map) Plus, map);
        }
        Completable completableFromAction = Completable.fromAction(new AActionS70S1200000_7(this, actionName, objectRef, 0));
        Intrinsics.checkNotNullExpressionValue(completableFromAction, "fromAction(...)");
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(completableFromAction).subscribe(new Action() { // from class: X.0D88
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(22), 6));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.globalScope(disposableSubscribe);
        ECEventDumper.Companion.hookHere(actionName, (Map) objectRef.element, 5);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.Map] */
    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void doEventAction(String actionName, Map<String, String> map, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? Plus = MapsKt__MapsKt.plus(getContextParams(), params);
        objectRef.element = Plus;
        if (map != null) {
            objectRef.element = MapsKt__MapsKt.plus((Map) Plus, map);
        }
        Completable completableFromAction = Completable.fromAction(new AActionS70S1200000_7(this, actionName, objectRef, 2));
        Intrinsics.checkNotNullExpressionValue(completableFromAction, "fromAction(...)");
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(completableFromAction).subscribe(new Action() { // from class: X.0D8B
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS95S0100000_7((Function1) new ALambdaS58S1000000_7(actionName, 0), 6));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.globalScope(disposableSubscribe);
        ECEventDumper.Companion.hookHere(actionName, (Map) objectRef.element, 5);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void doEventAction(String actionName, String str, PageFinder pageFinder, Pair<String, String>... params) throws Throwable {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        doEventAction(actionName, str, pageFinder, MapsKt__MapsKt.plus(new LinkedHashMap(), params));
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void doEventAction(final String actionName, final String str, final PageFinder pageFinder, Map<String, String> paramMap) throws Throwable {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        final Map<String, ? extends Object> mapPlus = MapsKt__MapsKt.plus(getContextParams(), paramMap);
        Completable completableFromAction = Completable.fromAction(new Action() { // from class: X.0D87
            @Override // io.reactivex.functions.Action
            public final void run() throws JSONException {
                PageFinder pageFinder2;
                JSONObject jSONObject = new JSONObject(mapPlus);
                String str2 = str;
                if (str2 != null && (pageFinder2 = pageFinder) != null) {
                    for (Map.Entry<String, Object> entry : BtmSDK.INSTANCE.createReportParams(str2, pageFinder2).entrySet()) {
                        jSONObject.putOpt(entry.getKey(), entry.getValue());
                    }
                }
                this.hostLogService.logV3(actionName, jSONObject);
                this.logEventIfNeed(actionName, mapPlus);
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFromAction, "fromAction(...)");
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(completableFromAction).subscribe(C324260Cgf.a, new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.ec.core.event.EventActionImpl.doEventAction.6
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                return Unit.INSTANCE;
            }
        }, 6));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.globalScope(disposableSubscribe);
        ECEventDumper.Companion.hookHere(actionName, mapPlus, 5);
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.util.Map] */
    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void doAnyEventActionWithBtm(final String btm, final PageFinder pageFinder, final String actionName, Map<String, ? extends Object> map, Pair<String, ? extends Object>... params) throws Throwable {
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? Plus = MapsKt__MapsKt.plus(getContextParams(), params);
        objectRef.element = Plus;
        if (map != null) {
            objectRef.element = MapsKt__MapsKt.plus((Map) Plus, map);
        }
        Completable completableFromAction = Completable.fromAction(new Action() { // from class: X.0D48
            @Override // io.reactivex.functions.Action
            public final void run() throws JSONException {
                ECEventService.INSTANCE.logV3(actionName, new JSONObject(objectRef.element), btm, pageFinder);
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFromAction, "fromAction(...)");
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(completableFromAction).subscribe(new Action() { // from class: X.0D89
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(23), 6));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.globalScope(disposableSubscribe);
        ECEventDumper.Companion.hookHere(actionName, (Map) objectRef.element, 5);
    }
}
