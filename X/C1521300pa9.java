package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.Environment;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pa9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521300pa9 extends AbstractBridge {
    public final Context LJIILIIL;
    public final InterfaceC1521350paE LJIILJJIL;
    public final Map<String, C1521330paC> LJIILL;

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final String LJI() {
        return "https://snssdk.com";
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIIZ(Environment environment) {
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final Context LJFF(Environment environment) {
        return this.LJIILIIL;
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIJ(String str) throws JSONException {
        JSONObject jSONObject;
        String str2;
        Integer num;
        int iIntValue;
        if (str != null) {
            try {
                Object objRemove = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str).remove("__params");
                JSONObject jSONObject2 = null;
                if ((objRemove instanceof JSONObject) && (jSONObject = (JSONObject) objRemove) != null) {
                    Object objRemove2 = jSONObject.remove("eventName");
                    if (objRemove2 instanceof String) {
                        str2 = (String) objRemove2;
                    } else {
                        str2 = null;
                    }
                    Object objRemove3 = jSONObject.remove("eventId");
                    if (objRemove3 instanceof Integer) {
                        num = (Integer) objRemove3;
                    } else {
                        num = null;
                    }
                    Object objRemove4 = jSONObject.remove("data");
                    if (objRemove4 instanceof JSONObject) {
                        jSONObject2 = (JSONObject) objRemove4;
                    }
                    C1521340paD c1521340paD = new C1521340paD();
                    if (str2 == null) {
                        str2 = "";
                    }
                    c1521340paD.LIZ.put("eventName", str2);
                    if (num == null) {
                        iIntValue = 0;
                    } else {
                        iIntValue = num.intValue();
                    }
                    c1521340paD.LIZ.put("eventId", iIntValue);
                    JSONObject jSONObject3 = c1521340paD.LIZ;
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                    }
                    jSONObject3.put("data", jSONObject2);
                    this.LJIILJJIL.LIZ(c1521340paD.LIZ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.mi.plu7", "inv1js", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public C1521300pa9(Context ctx, C1521310paA sender) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(sender, "sender");
        this.LJIILIIL = ctx;
        this.LJIILJJIL = sender;
        this.LJIILL = new LinkedHashMap();
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIL(String str, Js2JavaCall js2JavaCall) throws JSONException {
        String str2;
        String str3;
        String str4;
        String str5 = "";
        if (js2JavaCall == null || (str2 = js2JavaCall.callbackId) == null) {
            str2 = "";
        }
        C1521330paC c1521330paCRemove = this.LJIILL.remove(str2);
        if (c1521330paCRemove == null) {
            Object[] objArr = new Object[4];
            objArr[0] = "event handler is null, event id: ";
            objArr[1] = str2;
            objArr[2] = ", name: ";
            if (js2JavaCall == null || (str4 = js2JavaCall.methodName) == null) {
                str4 = "null";
            }
            objArr[3] = str4;
            C1465310o7q.LJ("PluginJsBridgeAdapter", objArr);
        }
        C1521340paD c1521340paD = new C1521340paD();
        if (c1521330paCRemove != null && (str3 = c1521330paCRemove.LIZ) != null) {
            str5 = str3;
        }
        c1521340paD.LIZ.put("eventName", str5);
        c1521340paD.LIZ.put("eventId", Integer.parseInt(str2));
        if (c1521330paCRemove != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                jSONObject.remove("__msg_type");
                jSONObject.remove("__callback_id");
                Object objRemove = jSONObject.remove("__params");
                Intrinsics.checkNotNull(objRemove, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject2 = (JSONObject) objRemove;
                int iOptInt = jSONObject2.optInt("errCode", -1);
                if (iOptInt == -1) {
                    iOptInt = jSONObject2.optInt("code");
                }
                c1521340paD.LIZ.put(MiPushCommandMessage.KEY_RESULT_CODE, iOptInt);
                c1521340paD.LIZ.put("data", jSONObject2);
                c1521330paCRemove.LIZIZ.LIZ(c1521340paD.LIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.ope.mi.plu7", "inv1jscal1", "java/lang/Throwable", ProfileManager.VERSION);
                c1521340paD.LIZ.put(MiPushCommandMessage.KEY_RESULT_CODE, -1);
                c1521340paD.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "数据解析错误，操作失败");
                c1521330paCRemove.LIZIZ.LIZ(c1521340paD.LIZ);
            }
        }
    }
}
