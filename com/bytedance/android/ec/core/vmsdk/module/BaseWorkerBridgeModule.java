package com.bytedance.android.ec.core.vmsdk.module;

import X.C0CQ2;
import X.C1516970pTA;
import X.C1517060pTJ;
import X.C1517530pU4;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.JSModule;
import com.bytedance.vmsdk.jsbridge.utils.Callback;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyArray;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableArray;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMapKeySetIterator;
import com.bytedance.vmsdk.jsbridge.utils.ReadableType;
import com.bytedance.vmsdk.jsbridge.utils.WritableArray;
import com.bytedance.vmsdk.jsbridge.utils.WritableMap;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class BaseWorkerBridgeModule extends JSModule implements IDisposableScope {
    public static final C0CQ2 Companion = new Object() { // from class: X.0CQ2
    };
    public final /* synthetic */ DisposableScope $$delegate_0;
    public final ConcurrentHashMap<Js2JavaCall, Callback> callbackRegistry;
    public final EventActionImpl eventAction;
    public final String name;
    public final C1517530pU4 workerBridgeImpl;

    @Override // com.bytedance.android.ec.core.async.IDisposableScope, X.InterfaceC325100Ci1
    public Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.$$delegate_0.add(disposable);
        return disposable;
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public void clearDisposable() {
        this.$$delegate_0.clearDisposable();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public CompositeDisposable compositeDisposable() {
        return this.$$delegate_0.compositeDisposable();
    }

    public void invokeCallback(JSONObject data, Js2JavaCall call) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(call, "call");
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.$$delegate_0.remove(disposable);
    }

    public final ConcurrentHashMap<Js2JavaCall, Callback> getCallbackRegistry() {
        return this.callbackRegistry;
    }

    public final EventActionImpl getEventAction() {
        return this.eventAction;
    }

    public final String getName() {
        return this.name;
    }

    public final C1517530pU4 getWorkerBridgeImpl() {
        return this.workerBridgeImpl;
    }

    public final void release() {
        clearDisposable();
    }

    private final WritableArray toWritableArray(JSONArray jSONArray) {
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray.opt(i);
            if (!(objOpt instanceof Float) && !(objOpt instanceof Double)) {
                if (objOpt instanceof Long) {
                    long j = JSONArrayProtectorUtils.getLong(jSONArray, i);
                    if (j <= 2147483647L && j >= -2147483648L) {
                        javaOnlyArray.pushInt((int) j);
                    } else {
                        javaOnlyArray.pushString(String.valueOf(j));
                    }
                } else if (objOpt instanceof Number) {
                    javaOnlyArray.pushInt(JSONArrayProtectorUtils.getInt(jSONArray, i));
                } else if (objOpt instanceof String) {
                    javaOnlyArray.pushString(JSONArrayProtectorUtils.getString(jSONArray, i));
                } else if (objOpt instanceof Boolean) {
                    javaOnlyArray.pushBoolean(JSONArrayProtectorUtils.getBoolean(jSONArray, i));
                } else if (objOpt instanceof JSONObject) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                    javaOnlyArray.pushMap(toWritableMap(jSONObject));
                } else if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray2 = JSONArrayProtectorUtils.getJSONArray(jSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONArray2, "getJSONArray(...)");
                    javaOnlyArray.pushArray(toWritableArray(jSONArray2));
                } else if (Intrinsics.areEqual(objOpt, JSONObject.NULL)) {
                    javaOnlyArray.pushNull();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Failed to convert value ");
                    sb.append(objOpt);
                    sb.append(" of type ");
                    sb.append(objOpt.getClass());
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
            } else {
                javaOnlyArray.pushDouble(JSONArrayProtectorUtils.getDouble(jSONArray, i));
            }
        }
        return javaOnlyArray;
    }

    public final JSONArray toJSONArray$ec_core_release(ReadableArray readableArray) throws JSONException {
        Intrinsics.checkNotNullParameter(readableArray, "<this>");
        JSONArray jSONArray = new JSONArray();
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            ReadableType type = readableArray.getType(i);
            if (type != null) {
                switch (C1516970pTA.LIZ[type.ordinal()]) {
                    case 1:
                        jSONArray.put(readableArray.getBoolean(i));
                        break;
                    case 2:
                        jSONArray.put(readableArray.getLong(i));
                        break;
                    case 3:
                        jSONArray.put(readableArray.getDouble(i));
                        break;
                    case 4:
                        jSONArray.put(readableArray.getString(i));
                        break;
                    case 5:
                        ReadableMap map = readableArray.getMap(i);
                        Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
                        jSONArray.put(toJSONObject$ec_core_release(map));
                        break;
                    case 6:
                        ReadableArray array = readableArray.getArray(i);
                        Intrinsics.checkNotNullExpressionValue(array, "getArray(...)");
                        jSONArray.put(toJSONArray$ec_core_release(array));
                        break;
                    case 7:
                        jSONArray.put(JSONObject.NULL);
                        break;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to convert type in ReadableMap: ");
            sb.append(type);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        return jSONArray;
    }

    public final JSONObject toJSONObject$ec_core_release(ReadableMap readableMap) throws JSONException {
        Intrinsics.checkNotNullParameter(readableMap, "<this>");
        JSONObject jSONObject = new JSONObject();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            ReadableType type = readableMap.getType(strNextKey);
            if (type != null) {
                switch (C1516970pTA.LIZ[type.ordinal()]) {
                    case 1:
                        jSONObject.put(strNextKey, readableMap.getBoolean(strNextKey));
                        break;
                    case 2:
                        jSONObject.put(strNextKey, readableMap.getLong(strNextKey));
                        break;
                    case 3:
                        jSONObject.put(strNextKey, readableMap.getDouble(strNextKey));
                        break;
                    case 4:
                        jSONObject.put(strNextKey, readableMap.getString(strNextKey));
                        break;
                    case 5:
                        ReadableMap map = readableMap.getMap(strNextKey);
                        Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
                        jSONObject.put(strNextKey, toJSONObject$ec_core_release(map));
                        break;
                    case 6:
                        ReadableArray array = readableMap.getArray(strNextKey);
                        Intrinsics.checkNotNullExpressionValue(array, "getArray(...)");
                        jSONObject.put(strNextKey, toJSONArray$ec_core_release(array));
                        break;
                    case 7:
                        jSONObject.put(strNextKey, JSONObject.NULL);
                        break;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to convert type in ReadableMap: ");
            sb.append(type);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        return jSONObject;
    }

    public final Map<String, String> toStringMap$ec_core_release(ReadableMap readableMap) {
        Intrinsics.checkNotNullParameter(readableMap, "<this>");
        HashMap map = new HashMap();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            ReadableType type = readableMap.getType(strNextKey);
            if (type != null) {
                switch (C1516970pTA.LIZ[type.ordinal()]) {
                    case 1:
                        map.put(strNextKey, String.valueOf(readableMap.getBoolean(strNextKey)));
                        break;
                    case 2:
                        map.put(strNextKey, String.valueOf(readableMap.getLong(strNextKey)));
                        break;
                    case 3:
                        map.put(strNextKey, String.valueOf(readableMap.getDouble(strNextKey)));
                        break;
                    case 4:
                        String string = readableMap.getString(strNextKey);
                        string.toString();
                        map.put(strNextKey, string);
                        break;
                    case 5:
                        ReadableMap map2 = readableMap.getMap(strNextKey);
                        Intrinsics.checkNotNullExpressionValue(map2, "getMap(...)");
                        map.put(strNextKey, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(toJSONObject$ec_core_release(map2)));
                        break;
                    case 6:
                        ReadableArray array = readableMap.getArray(strNextKey);
                        Intrinsics.checkNotNullExpressionValue(array, "getArray(...)");
                        map.put(strNextKey, toJSONArray$ec_core_release(array).toString());
                        break;
                    case 7:
                        map.put(strNextKey, JSONObject.NULL.toString());
                        break;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to convert type in ReadableMap: ");
            sb.append(type);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        return map;
    }

    public final WritableMap toWritableMap(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.String");
                String str = next;
                Object objOpt = jSONObject.opt(str);
                if (!(objOpt instanceof Float) && !(objOpt instanceof Double)) {
                    if (objOpt instanceof Long) {
                        long j = JSONObjectProtectorUtils.getLong(jSONObject, str);
                        if (j <= 2147483647L && j >= -2147483648L) {
                            javaOnlyMap.putInt(str, (int) j);
                        } else {
                            javaOnlyMap.putString(str, String.valueOf(j));
                        }
                    } else if (objOpt instanceof Number) {
                        javaOnlyMap.putInt(str, JSONObjectProtectorUtils.getInt(jSONObject, str));
                    } else if (objOpt instanceof String) {
                        javaOnlyMap.putString(str, JSONObjectProtectorUtils.getString(jSONObject, str));
                    } else if (objOpt instanceof Boolean) {
                        javaOnlyMap.putBoolean(str, JSONObjectProtectorUtils.getBoolean(jSONObject, str));
                    } else if (objOpt instanceof JSONObject) {
                        JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, str);
                        Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                        javaOnlyMap.putMap(str, toWritableMap(jSONObject2));
                    } else if (objOpt instanceof JSONArray) {
                        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, str);
                        Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
                        javaOnlyMap.putArray(str, toWritableArray(jSONArray));
                    } else if (Intrinsics.areEqual(objOpt, JSONObject.NULL)) {
                        javaOnlyMap.putNull(str);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Failed to convert value ");
                        sb.append(objOpt);
                        sb.append(" of type ");
                        sb.append(objOpt.getClass());
                        String strRelease = StringBuilderCache.release(sb);
                        strRelease.toString();
                        throw new IllegalStateException(strRelease);
                    }
                } else {
                    javaOnlyMap.putDouble(str, JSONObjectProtectorUtils.getDouble(jSONObject, str));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.vms.mod.bas178", "twrima", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
        return javaOnlyMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseWorkerBridgeModule(Context context, Object params) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.$$delegate_0 = new DisposableScope();
        C1517530pU4 c1517530pU4 = null;
        this.eventAction = new EventActionImpl(null, 1, null);
        this.callbackRegistry = new ConcurrentHashMap<>();
        C1517060pTJ c1517060pTJ = (C1517060pTJ) params;
        C1517530pU4 c1517530pU42 = c1517060pTJ.LIZ;
        if (c1517530pU42 != null) {
            c1517530pU42.LJIILL.add(this);
            c1517530pU4 = c1517530pU42;
        }
        this.workerBridgeImpl = c1517530pU4;
        this.name = c1517060pTJ.LIZIZ;
    }
}
