package com.bytedance.android.latch.internal.jsb.module;

import X.C1516330pS8;
import X.C1516680pSh;
import X.C1516720pSl;
import X.InterfaceC1527480pk7;
import android.content.Context;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.react.bridge.ReadableType;
import com.lynx.react.bridge.WritableArray;
import com.lynx.react.bridge.WritableMap;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LynxLatchModule extends LynxModule {
    public C1516720pSl attachComponentMethodBase;
    public final C1516680pSh params;

    @LynxMethod
    public final int getSDKVersion() {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/android/latch/internal/jsb/module/LynxLatchModule", "getSDKVersion", "()I"}, new Object[0])) {
            return 0;
        }
        InterfaceC1527480pk7.LIZ.getClass();
        lynxBridgeHook.hookReturn(1);
        return 1;
    }

    @LynxMethod
    public final void attachComponent(Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/android/latch/internal/jsb/module/LynxLatchModule", "attachComponent", "(Lcom/lynx/react/bridge/Callback;)V"}, callback)) {
            return;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.params.LIZIZ.LJIIJ(new JSONObject());
        C1516680pSh c1516680pSh = this.params;
        C1516720pSl c1516720pSl = new C1516720pSl(c1516680pSh.LIZ, c1516680pSh.LIZJ, new ALambdaS504S0200000_31(this, callback, 10));
        c1516720pSl.LIZ();
        this.attachComponentMethodBase = c1516720pSl;
        lynxBridgeHook.hookReturn(null);
    }

    private final JSONArray toJSONArray(ReadableArray readableArray) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            ReadableType type = readableArray.getType(i);
            if (type != null) {
                switch (C1516330pS8.LIZ[type.ordinal()]) {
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
                        Intrinsics.checkNotNullExpressionValue(map, "getMap(i)");
                        jSONArray.put(toJSONObject(map));
                        break;
                    case 6:
                        ReadableArray array = readableArray.getArray(i);
                        Intrinsics.checkNotNullExpressionValue(array, "getArray(i)");
                        jSONArray.put(toJSONArray(array));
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

    private final JSONObject toJSONObject(ReadableMap readableMap) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            ReadableType type = readableMap.getType(strNextKey);
            if (type != null) {
                switch (C1516330pS8.LIZ[type.ordinal()]) {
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
                        Intrinsics.checkNotNullExpressionValue(map, "getMap(key)");
                        jSONObject.put(strNextKey, toJSONObject(map));
                        break;
                    case 6:
                        ReadableArray array = readableMap.getArray(strNextKey);
                        Intrinsics.checkNotNullExpressionValue(array, "getArray(key)");
                        jSONObject.put(strNextKey, toJSONArray(array));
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
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(i)");
                    javaOnlyArray.pushMap(toWritableMap(jSONObject));
                } else if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray2 = JSONArrayProtectorUtils.getJSONArray(jSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONArray2, "getJSONArray(i)");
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

    public final WritableMap toWritableMap(JSONObject jSONObject) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys()");
        while (itKeys.hasNext()) {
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
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(key)");
                    javaOnlyMap.putMap(str, toWritableMap(jSONObject2));
                } else if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, str);
                    Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(key)");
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
        }
        return javaOnlyMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxLatchModule(Context context, Object p) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(p, "p");
        C1516680pSh c1516680pSh = (C1516680pSh) p;
        this.params = c1516680pSh;
        c1516680pSh.LIZLLL = new ALambdaS862S0100000_31(this, 67);
    }

    @LynxMethod
    public final void attachComponentV2(ReadableMap rm, Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/android/latch/internal/jsb/module/LynxLatchModule", "attachComponentV2", "(Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, rm, callback)) {
            return;
        }
        Intrinsics.checkNotNullParameter(rm, "rm");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.params.LIZIZ.LJIIJ(toJSONObject(rm));
        this.params.LIZ.LIZIZ(toJSONObject(rm));
        C1516680pSh c1516680pSh = this.params;
        C1516720pSl c1516720pSl = new C1516720pSl(c1516680pSh.LIZ, c1516680pSh.LIZJ, new ALambdaS504S0200000_31(this, callback, 11));
        c1516720pSl.LIZ();
        this.attachComponentMethodBase = c1516720pSl;
        lynxBridgeHook.hookReturn(null);
    }
}
