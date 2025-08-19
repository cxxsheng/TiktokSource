package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.PiperData;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pSR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516520pSR {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONArray LIZJ(ReadableArray readableArray) throws JSONException {
        Intrinsics.checkNotNullParameter(readableArray, "readableArray");
        ArrayList<Object> arrayList = readableArray.toArrayList();
        JSONArray jSONArray = new JSONArray();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object objLIZJ = arrayList.get(i);
            if (objLIZJ instanceof ReadableMap) {
                objLIZJ = LIZLLL((ReadableMap) objLIZJ);
            } else if (objLIZJ instanceof ReadableArray) {
                objLIZJ = LIZJ((ReadableArray) objLIZJ);
            }
            try {
                jSONArray.put(i, objLIZJ);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ann1.lyn38.lyn39", "convertReadableArrayToJSONArray$miniapp_plug_anniecontainer_release", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return jSONArray;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static JSONObject LIZLLL(ReadableMap readableMap) throws JSONException {
        if (readableMap == 0) {
            return null;
        }
        HashMap map = (HashMap) readableMap;
        JSONObject jSONObject = new JSONObject();
        for (String str : map.keySet()) {
            Object objLIZJ = map.get(str);
            if (objLIZJ instanceof ReadableMap) {
                objLIZJ = LIZLLL((ReadableMap) objLIZJ);
            } else if (objLIZJ instanceof ReadableArray) {
                objLIZJ = LIZJ((ReadableArray) objLIZJ);
            }
            try {
                jSONObject.putOpt(str, objLIZJ);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ann1.lyn38.lyn39", "convertReadableMapToJSONObject$miniapp_plug_anniecontainer_release", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }

    public static JavaOnlyArray LIZ(JSONArray jSONArray) {
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray.opt(i);
            if (objOpt == null) {
                javaOnlyArray.pushNull();
            } else if (objOpt instanceof Boolean) {
                javaOnlyArray.pushBoolean(((Boolean) objOpt).booleanValue());
            } else if (objOpt instanceof Float) {
                javaOnlyArray.pushDouble(((Number) objOpt).floatValue());
            } else if (objOpt instanceof Double) {
                javaOnlyArray.pushDouble(((Number) objOpt).doubleValue());
            } else if (objOpt instanceof Integer) {
                javaOnlyArray.pushInt(((Number) objOpt).intValue());
            } else if (objOpt instanceof Long) {
                javaOnlyArray.pushLong(((Number) objOpt).longValue());
            } else if (objOpt instanceof String) {
                javaOnlyArray.pushString((String) objOpt);
            } else if (objOpt instanceof JSONArray) {
                javaOnlyArray.pushArray(LIZ((JSONArray) objOpt));
            } else if (objOpt instanceof JSONObject) {
                javaOnlyArray.pushMap(LIZIZ((JSONObject) objOpt));
            } else if (objOpt instanceof byte[]) {
                javaOnlyArray.pushByteArray((byte[]) objOpt);
            } else if (objOpt instanceof PiperData) {
                javaOnlyArray.pushPiperData((PiperData) objOpt);
            }
        }
        return javaOnlyArray;
    }

    public static JavaOnlyMap LIZIZ(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jsonObject.opt(next);
            if (objOpt == null) {
                javaOnlyMap.putNull(next);
            } else if (objOpt instanceof Boolean) {
                javaOnlyMap.putBoolean(next, ((Boolean) objOpt).booleanValue());
            } else if (objOpt instanceof Double) {
                javaOnlyMap.putDouble(next, ((Number) objOpt).doubleValue());
            } else if (objOpt instanceof Float) {
                javaOnlyMap.putDouble(next, ((Number) objOpt).floatValue());
            } else if (objOpt instanceof Integer) {
                javaOnlyMap.putInt(next, ((Number) objOpt).intValue());
            } else if (objOpt instanceof Long) {
                javaOnlyMap.putLong(next, ((Number) objOpt).longValue());
            } else if (objOpt instanceof String) {
                javaOnlyMap.putString(next, (String) objOpt);
            } else if (objOpt instanceof JSONArray) {
                javaOnlyMap.putArray(next, LIZ((JSONArray) objOpt));
            } else if (objOpt instanceof JSONObject) {
                javaOnlyMap.putMap(next, LIZIZ((JSONObject) objOpt));
            } else if (objOpt instanceof byte[]) {
                javaOnlyMap.putByteArray(next, (byte[]) objOpt);
            } else if (objOpt instanceof PiperData) {
                javaOnlyMap.putPiperData(next, (PiperData) objOpt);
            }
        }
        return javaOnlyMap;
    }
}
