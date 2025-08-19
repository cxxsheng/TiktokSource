package X;

import O.O;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.push.third.PushChannelHelper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HBz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441280HBz {
    public static WeakHandler.IHandler LIZ = new WeakHandler.IHandler() { // from class: X.0HC0
        @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
        public final void handleMsg(Message message) throws JSONException {
            if (message != null && message.what == 1001) {
                String strLJFF = PushChannelHelper.LJIIJJI(C0HAY.LIZ).LJFF(((Integer) message.obj).intValue());
                new StringBuilder();
                String strC = O.C(strLJFF, " register timeout");
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("status", 108);
                    jSONObject.put("pushType", message.obj);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.pus.mon.SenderMonitor", "hms", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                C0HZA.LJ("Monitor", O.C("Push Sender Monitor:", strC));
                C0HIE.LIZJ("push_monitor_register_result", jSONObject, null, null);
            }
        }
    };
    public static final WeakHandler LIZIZ;
    public static final Map<Integer, Boolean> LIZJ;

    static {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), LIZ);
        QmiHandler.setName2(weakHandler, "SenderMonitor_<clinit>_sHandler");
        LIZIZ = weakHandler;
        LIZJ = new ConcurrentHashMap(2);
    }

    public static void LIZ(int i, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("status", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.mon.SenderMonitor", "sendOuterSwitchUploadResultToMonitor", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C0HIE.LIZJ("outer_switch_upload_result", jSONObject2, null, jSONObject);
    }
}
