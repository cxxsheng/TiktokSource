package com.bytedance.android.live.browser.jsbridge.state;

import X.AbstractC1428660nAj;
import X.C1426870n7q;
import X.C1428770nAu;
import X.C1455140nrR;
import X.InterfaceC1426920n7v;
import X.InterfaceC1428410nAK;
import X.InterfaceC1481650oYC;
import Y.AConsumerS117S0100000_30;
import android.net.Uri;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.state.StateObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushClient;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS24S2200000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;

/* loaded from: classes25.dex */
public final class StateObserver implements InterfaceC1426920n7v {
    public static final C1428770nAu LJII = new C1428770nAu();
    public StateObservingService LIZ;
    public InterfaceC1481650oYC LIZIZ;
    public JSONArray LIZLLL;
    public Function1<? super String, Unit> LJFF;
    public final boolean LJI;
    public final ConcurrentHashMap<String, Disposable> LIZJ = new ConcurrentHashMap<>();
    public String LJ = "";

    @Override // X.InterfaceC1426920n7v
    public final void release() {
        LIZJ();
    }

    @Override // X.InterfaceC1426920n7v
    public final JsonObject LIZ() {
        JSONArray jSONArray = this.LIZLLL;
        if (jSONArray != null) {
            StateObservingService stateObservingService = this.LIZ;
            if (stateObservingService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateObservingService");
                stateObservingService = null;
            }
            return Companion.LIZ(stateObservingService, jSONArray);
        }
        return new JsonObject();
    }

    public final void LIZJ() {
        synchronized (this) {
            ConcurrentHashMap<String, Disposable> concurrentHashMap = this.LIZJ;
            Collection<Disposable> collectionValues = concurrentHashMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                ((Disposable) it.next()).dispose();
            }
            concurrentHashMap.clear();
        }
    }

    public StateObserver() {
        Boolean boolLIZ = AnnieConfigSettingKeys.LIVE_HYBRID_USE_MONITOR_SAMPLE_RATE.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        this.LJI = boolLIZ.booleanValue();
        BrowserServiceImpl.Companion.getClass();
        C1426870n7q c1426870n7qLIZ = ((C1455140nrR) BrowserServiceImpl.diComponent).LIZ();
        this.LIZ = c1426870n7qLIZ.LIZ.LJII.get();
        this.LIZIZ = c1426870n7qLIZ.LIZ.LJFF.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(String str) {
        Object first = Companion.LIZJ(str).getFirst();
        if (!Intrinsics.areEqual(first, IStateObservingService.ObservableState.RoomMessage.LIZIZ.getKeyString())) {
            str = first;
        }
        Disposable disposable = this.LIZJ.get(str);
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static final class Companion {
        public static Pair LIZJ(String keyParam) {
            Intrinsics.checkNotNullParameter(keyParam, "keyParam");
            boolean zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(keyParam, IStateObservingService.StaticState.Setting.LIZIZ.getKeyString(), false, 2, null);
            String str = Constants.COLON_SEPARATOR;
            if (!zStartsWith$default && !StringsKt__StringsKt.contains$default((CharSequence) keyParam, (CharSequence) Constants.COLON_SEPARATOR, false, 2, (Object) null)) {
                str = ".";
            }
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) keyParam, new String[]{str}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 1) {
                return TuplesKt.to(keyParam, CollectionsKt__CollectionsKt.emptyList());
            }
            return new Pair(listSplit$default.get(0), listSplit$default.subList(1, listSplit$default.size()));
        }

        public static JsonObject LIZIZ(JsonObject jsonObject, JsonObject jsonObject2) {
            Set<String> setKeySet = jsonObject.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            for (String str : setKeySet) {
                JsonElement jsonElement = jsonObject.get(str);
                JsonElement jsonElement2 = jsonObject2.get(str);
                if (jsonElement instanceof JsonObject) {
                    if (jsonElement2 instanceof JsonObject) {
                        C1428770nAu c1428770nAu = StateObserver.LJII;
                        JsonObject jsonObject3 = (JsonObject) jsonElement2;
                        LIZIZ((JsonObject) jsonElement, jsonObject3);
                        jsonObject2.add(str, jsonObject3);
                    } else {
                        jsonObject2.add(str, jsonElement);
                    }
                } else if (jsonElement instanceof JsonArray) {
                    if (jsonElement2 instanceof JsonArray) {
                        JsonArray jsonArray = new JsonArray();
                        jsonArray.addAll((JsonArray) jsonElement2);
                        jsonArray.addAll((JsonArray) jsonElement);
                        jsonObject2.add(str, jsonArray);
                    } else {
                        jsonObject2.add(str, jsonElement);
                    }
                } else {
                    jsonObject2.add(str, jsonElement);
                }
            }
            return jsonObject2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v1, types: [com.google.gson.JsonObject] */
        /* JADX WARN: Type inference failed for: r3v2, types: [com.google.gson.JsonElement] */
        /* JADX WARN: Type inference failed for: r3v3, types: [com.google.gson.JsonElement] */
        /* JADX WARN: Type inference failed for: r6v0, types: [com.google.gson.JsonObject] */
        public static JsonObject LIZ(StateObservingService stateObservingService, final JSONArray jsonArray) {
            AbstractC1428660nAj abstractC1428660nAj;
            AbstractC1428660nAj abstractC1428660nAjLJII;
            ?? jsonObject;
            JsonObject jsonObject2;
            Intrinsics.checkNotNullParameter(stateObservingService, "stateObservingService");
            Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
            ?? jsonObject3 = new JsonObject();
            Sequence<String> sequenceFilter = SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(RangesKt___RangesKt.until(0, jsonArray.length())), new Function1<Integer, String>() { // from class: com.bytedance.android.live.browser.jsbridge.state.StateObserver$Companion$getValuesFromStates$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(Integer num) {
                    return jsonArray.optString(num.intValue());
                }
            }), (StateObserver$Companion$getValuesFromStates$1$2) new Function1<String, Boolean>() { // from class: com.bytedance.android.live.browser.jsbridge.state.StateObserver$Companion$getValuesFromStates$1$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(String str) {
                    Intrinsics.checkNotNull(str);
                    return Boolean.valueOf(!StringsKt__StringsKt.isBlank(r2));
                }
            });
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : sequenceFilter) {
                C1428770nAu c1428770nAu = StateObserver.LJII;
                Intrinsics.checkNotNull(str);
                Object first = LIZJ(str).getFirst();
                Object arrayList = linkedHashMap.get(first);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(first, arrayList);
                }
                Intrinsics.checkNotNull(str);
                ((List) arrayList).add(str);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Object key = entry.getKey();
                List list = (List) entry.getValue();
                Object obj = ((ConcurrentHashMap) stateObservingService.LIZ).get(key);
                if ((obj instanceof AbstractC1428660nAj) && (abstractC1428660nAj = (AbstractC1428660nAj) obj) != null && (abstractC1428660nAjLJII = abstractC1428660nAj.LJII()) != null) {
                    String key2 = abstractC1428660nAjLJII.getKey();
                    if (list.size() == 1) {
                        jsonObject = abstractC1428660nAjLJII.LJFF((String) CollectionsKt___CollectionsKt.single(list));
                    } else {
                        jsonObject = new JsonObject();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            JsonElement jsonElementLJFF = abstractC1428660nAjLJII.LJFF((String) it.next());
                            if ((jsonElementLJFF instanceof JsonObject) && (jsonObject2 = (JsonObject) jsonElementLJFF) != null) {
                                C1428770nAu c1428770nAu2 = StateObserver.LJII;
                                LIZIZ(jsonObject2, jsonObject);
                            }
                        }
                    }
                    jsonObject3.add(key2, jsonObject);
                }
            }
            return jsonObject3;
        }
    }

    public final void LIZLLL(JsonObject jsonObject, String str) {
        IStateObservingService.IObservableState iObservableState;
        Disposable disposableSubscribe;
        String str2 = str;
        String str3 = (String) Companion.LIZJ(str2).getFirst();
        StateObservingService stateObservingService = this.LIZ;
        if (stateObservingService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateObservingService");
            stateObservingService = null;
        }
        InterfaceC1428410nAK interfaceC1428410nAK = (InterfaceC1428410nAK) ((ConcurrentHashMap) stateObservingService.LIZ).get(str3);
        if (interfaceC1428410nAK != null) {
            if (jsonObject != null) {
                jsonObject.addProperty(interfaceC1428410nAK.getKey(), (Number) 1);
            }
            if ((interfaceC1428410nAK instanceof IStateObservingService.IObservableState) && (iObservableState = (IStateObservingService.IObservableState) interfaceC1428410nAK) != null && (disposableSubscribe = iObservableState.LIZ(str2).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS24S2200000_30(this, str3, iObservableState, str2, 1), 336))) != null) {
                String str4 = (String) Companion.LIZJ(str2).getFirst();
                if (!Intrinsics.areEqual(str4, IStateObservingService.ObservableState.RoomMessage.LIZIZ.getKeyString())) {
                    str2 = str4;
                }
                LJ(str2);
                this.LIZJ.put(str2, disposableSubscribe);
            }
        }
    }

    @Override // X.InterfaceC1426920n7v
    public final void LIZIZ(String url, JSONArray jSONArray, Function2<? super String, ? super BaseStatelessMethod<JsonObject, JsonObject>, Unit> jsBridgeRegister, Function1<? super String, Unit> stateSubscriber) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(jsBridgeRegister, "jsBridgeRegister");
        Intrinsics.checkNotNullParameter(stateSubscriber, "stateSubscriber");
        try {
            objCreateFailure = Uri.parse(url).getPath();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.sta3.sta34", "obsw", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "unknown path";
        }
        String str = (String) objCreateFailure;
        if (str == null) {
            str = "";
        }
        this.LJ = str;
        this.LIZLLL = jSONArray;
        LIZJ();
        this.LJFF = stateSubscriber;
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    objCreateFailure2 = JSONArrayProtectorUtils.getString(jSONArray, i);
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.l.bro1.j.sta3.sta34", "refobs5sta27", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                String str2 = (String) objCreateFailure2;
                if (str2 != null) {
                    LIZLLL(null, str2);
                }
            }
        }
        jsBridgeRegister.invoke("__updateStateObserve", new BaseStatelessMethod<JsonObject, JsonObject>() { // from class: X.0nAJ
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final JsonObject invoke(JsonObject jsonObject, CallContext context) {
                JsonArray asJsonArray;
                JsonArray asJsonArray2;
                JsonObject param = jsonObject;
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(context, "context");
                JsonObject jsonObject2 = new JsonObject();
                StateObserver stateObserver = this.a;
                JsonElement jsonElement = param.get(MiPushClient.COMMAND_REGISTER);
                if (jsonElement != null && (asJsonArray2 = jsonElement.getAsJsonArray()) != null) {
                    Iterator<JsonElement> it = asJsonArray2.iterator();
                    while (it.hasNext()) {
                        String asString = it.next().getAsString();
                        if (asString != null) {
                            stateObserver.LIZLLL(jsonObject2, asString);
                        }
                    }
                }
                JsonElement jsonElement2 = param.get(MiPushClient.COMMAND_UNREGISTER);
                if (jsonElement2 != null && (asJsonArray = jsonElement2.getAsJsonArray()) != null) {
                    Iterator<JsonElement> it2 = asJsonArray.iterator();
                    while (it2.hasNext()) {
                        String asString2 = it2.next().getAsString();
                        if (asString2 != null) {
                            stateObserver.LJ(asString2);
                        }
                    }
                }
                return jsonObject2;
            }
        });
    }
}
