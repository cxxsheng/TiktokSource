package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.model.BridgeMsg;
import com.bytedance.unbridge.utils.LogUtil;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12hD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19865212hD {
    public static String LIZ() {
        return UUID.randomUUID().toString();
    }

    public static String LIZIZ() {
        return UUID.randomUUID().toString();
    }

    public static BridgeMsg LJII(JSONObject jSONObject) {
        BridgeMsg bridgeMsg = new BridgeMsg();
        try {
            bridgeMsg.setMsgId(jSONObject.optString("msg_id"));
            bridgeMsg.setCallbackId(jSONObject.optString("callback_id"));
            bridgeMsg.setType(jSONObject.optInt("type"));
            bridgeMsg.setTarget(jSONObject.optString("target"));
            bridgeMsg.setParam(jSONObject.optJSONObject("param"));
            bridgeMsg.setData(jSONObject.optJSONObject("data"));
            bridgeMsg.setCode(jSONObject.optInt("code"));
            bridgeMsg.setFailMsg(jSONObject.optString("failMsg"));
            bridgeMsg.setSource(jSONObject.optInt("source"));
            bridgeMsg.setNativeSdkVer(3);
            bridgeMsg.setUnitySdkVer(jSONObject.optInt("unity_sdk_ver"));
            return bridgeMsg;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.unbridge.ut.MsgPacker", "unPacketMsg", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("unPacketMsg", e);
            return bridgeMsg;
        }
    }

    public static JSONObject LJFF(BridgeMsg bridgeMsg, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("native_sdk_ver", 3);
            jSONObject2.put("msg_id", LIZIZ());
            jSONObject2.put("type", bridgeMsg.getType());
            jSONObject2.put("target", bridgeMsg.getTarget());
            jSONObject2.put("callback_id", bridgeMsg.getCallbackId());
            jSONObject2.put("source", bridgeMsg.getSource());
            jSONObject2.put("data", jSONObject);
            jSONObject2.put("code", 0);
            jSONObject2.put("failMsg", (Object) null);
            jSONObject2.put("param", (Object) null);
            return jSONObject2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.unbridge.ut.MsgPacker", "packetCallbackMsg", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("packetCallbackMsg", e);
            return jSONObject2;
        }
    }

    public static JSONObject LJI(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("native_sdk_ver", 3);
            jSONObject2.put("msg_id", LIZIZ());
            jSONObject2.put("type", 3);
            jSONObject2.put("target", str);
            jSONObject2.put("source", 2);
            jSONObject2.put("data", jSONObject);
            jSONObject2.put("callback_id", "");
            jSONObject2.put("code", 0);
            jSONObject2.put("failMsg", (Object) null);
            jSONObject2.put("param", (Object) null);
            return jSONObject2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.unbridge.ut.MsgPacker", "packetEventMsg", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("packetEventMsg", e);
            return jSONObject2;
        }
    }

    public static JSONObject LIZJ(String str, String str2, Map map) {
        return LIZLLL(str, str2, new JSONObject(map));
    }

    public static JSONObject LIZLLL(String str, String str2, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("native_sdk_ver", 3);
            jSONObject2.put("msg_id", LIZIZ());
            jSONObject2.put("type", 0);
            jSONObject2.put("source", 2);
            jSONObject2.put("target", str);
            jSONObject2.put("callback_id", str2);
            jSONObject2.put("param", jSONObject);
            jSONObject2.put("code", 0);
            jSONObject2.put("failMsg", (Object) null);
            jSONObject2.put("data", (Object) null);
            return jSONObject2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.unbridge.ut.MsgPacker", "packetCallMsg", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("packetCallMsg", e);
            return jSONObject2;
        }
    }

    public static JSONObject LJ(BridgeMsg bridgeMsg, int i, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("native_sdk_ver", 3);
            jSONObject.put("msg_id", LIZIZ());
            jSONObject.put("type", bridgeMsg.getType());
            jSONObject.put("target", bridgeMsg.getTarget());
            jSONObject.put("callback_id", bridgeMsg.getCallbackId());
            jSONObject.put("source", bridgeMsg.getSource());
            jSONObject.put("code", i);
            jSONObject.put("failMsg", str);
            jSONObject.put("errorType", str2);
            jSONObject.put("data", (Object) null);
            jSONObject.put("param", (Object) null);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.unbridge.ut.MsgPacker", "packetCallbackFailMsg", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("packetCallbackFailMsg", e);
            return jSONObject;
        }
    }
}
