package com.bytedance.android.latch.xbridge.internal;

import X.C1516940pT7;
import X.C1516960pT9;
import X.C1517560pU7;
import X.InterfaceC1510340pIT;
import X.InterfaceC1512310pLe;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.JSModule;
import com.bytedance.vmsdk.jsbridge.utils.Callback;
import com.bytedance.vmsdk.jsbridge.utils.ReadableArray;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMapKeySetIterator;
import com.bytedance.vmsdk.jsbridge.utils.ReadableType;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class WorkerBridgeModuleForXBridgeImpl extends JSModule {
    public final InterfaceC1512310pLe jsBridgeCallHandler;
    public final C1517560pU7 methodListenerStoreForXBridgeImpl;

    private final JavaOnlyArray toReadableArray(ReadableArray readableArray) {
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            ReadableType type = readableArray.getType(i);
            if (type != null) {
                switch (C1516960pT9.LIZ[type.ordinal()]) {
                    case 1:
                        javaOnlyArray.pushBoolean(readableArray.getBoolean(i));
                        break;
                    case 2:
                        javaOnlyArray.pushInt(readableArray.getInt(i));
                        break;
                    case 3:
                        javaOnlyArray.pushLong(readableArray.getLong(i));
                        break;
                    case 4:
                        javaOnlyArray.pushDouble(readableArray.getDouble(i));
                        break;
                    case 5:
                        javaOnlyArray.pushString(readableArray.getString(i));
                        break;
                    case 6:
                        ReadableMap map = readableArray.getMap(i);
                        Intrinsics.checkNotNullExpressionValue(map, "getMap(i)");
                        javaOnlyArray.pushMap(toReadableMap(map));
                        break;
                    case 7:
                        ReadableArray array = readableArray.getArray(i);
                        Intrinsics.checkNotNullExpressionValue(array, "getArray(i)");
                        javaOnlyArray.pushArray(toReadableArray(array));
                        break;
                    case 8:
                        javaOnlyArray.pushNull();
                        break;
                    case 9:
                        javaOnlyArray.pushByteArray((byte[]) readableArray.getByteArray(i).clone());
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
        return javaOnlyArray;
    }

    private final JavaOnlyMap toReadableMap(ReadableMap readableMap) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            ReadableType type = readableMap.getType(strNextKey);
            if (type != null) {
                switch (C1516960pT9.LIZ[type.ordinal()]) {
                    case 1:
                        javaOnlyMap.putBoolean(strNextKey, readableMap.getBoolean(strNextKey));
                        break;
                    case 2:
                        javaOnlyMap.putInt(strNextKey, readableMap.getInt(strNextKey));
                        break;
                    case 3:
                        javaOnlyMap.putLong(strNextKey, readableMap.getLong(strNextKey));
                        break;
                    case 4:
                        javaOnlyMap.putDouble(strNextKey, readableMap.getDouble(strNextKey));
                        break;
                    case 5:
                        javaOnlyMap.putString(strNextKey, readableMap.getString(strNextKey));
                        break;
                    case 6:
                        ReadableMap map = readableMap.getMap(strNextKey);
                        Intrinsics.checkNotNullExpressionValue(map, "getMap(key)");
                        javaOnlyMap.putMap(strNextKey, toReadableMap(map));
                        break;
                    case 7:
                        ReadableArray array = readableMap.getArray(strNextKey);
                        Intrinsics.checkNotNullExpressionValue(array, "getArray(key)");
                        javaOnlyMap.putArray(strNextKey, toReadableArray(array));
                        break;
                    case 8:
                        javaOnlyMap.putNull(strNextKey);
                        break;
                    case 9:
                        javaOnlyMap.putByteArray(strNextKey, (byte[]) readableMap.getByteArray(strNextKey).clone());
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
        return javaOnlyMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkerBridgeModuleForXBridgeImpl(Context context, Object params) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        C1516940pT7 c1516940pT7 = (C1516940pT7) params;
        this.jsBridgeCallHandler = c1516940pT7.LIZ;
        this.methodListenerStoreForXBridgeImpl = c1516940pT7.LIZIZ;
    }

    @JSMethod
    public final void call(final String functionName, ReadableMap params, final Callback callback) {
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String callbackId = params.getString("__callback_id", "0");
        C1517560pU7 c1517560pU7 = this.methodListenerStoreForXBridgeImpl;
        Intrinsics.checkNotNullExpressionValue(callbackId, "callbackId");
        c1517560pU7.LIZLLL(functionName, callbackId);
        try {
            this.jsBridgeCallHandler.LIZ(functionName, toReadableMap(params), new InterfaceC1510340pIT() { // from class: X.0pLa
                public final void LIZIZ(JSONObject jSONObject) {
                    C1517560pU7 c1517560pU72 = this.methodListenerStoreForXBridgeImpl;
                    String str = functionName;
                    String callbackId2 = callbackId;
                    Intrinsics.checkNotNullExpressionValue(callbackId2, "callbackId");
                    c1517560pU72.LIZJ(str, callbackId2, jSONObject);
                }

                @Override // X.InterfaceC1510340pIT
                public final void onFail(String reason) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    LIZIZ(C607202Ih.LIZ(TuplesKt.to("__params", C607202Ih.LIZ(TuplesKt.to("code", 0), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)))));
                    callback.invoke(C1516930pT6.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason))));
                }

                @Override // X.InterfaceC1510340pIT
                public final void LIZ(Map<String, ?> map) throws JSONException {
                    Intrinsics.checkNotNullParameter(map, "map");
                    Object obj = map.get("__jsb2__data__");
                    if (obj != null && (obj instanceof JSONObject)) {
                        JSONObject jSONObject = (JSONObject) obj;
                        int iOptInt = jSONObject.optInt("code");
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                        }
                        jSONObjectOptJSONObject.put("code", iOptInt);
                        LIZIZ(C607202Ih.LIZ(TuplesKt.to("__params", jSONObjectOptJSONObject)));
                        callback.invoke(C1516930pT6.LJI(jSONObject));
                        return;
                    }
                    Object obj2 = map.get("code");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Object obj3 = map.get("data");
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.collections.Map<out kotlin.String, kotlin.Any?>");
                    linkedHashMap.putAll((Map) obj3);
                    linkedHashMap.put("code", obj2);
                    LIZIZ(C607202Ih.LIZ(TuplesKt.to("__params", linkedHashMap)));
                    callback.invoke(C1516930pT6.LIZIZ(map));
                }
            });
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.lat.xb.in.wor16", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
