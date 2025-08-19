package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0sgD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640380sgD {
    @JvmStatic
    public static void LIZ(Object msgId, String content, Object obj, C1640400sgF c1640400sgF) {
        String string;
        Object obj2;
        String str;
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        Intrinsics.checkNotNullParameter(content, "content");
        String string2 = msgId.toString();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("timestamp", System.currentTimeMillis());
            C2354311Gz4.LIZLLL().getClass();
            int i = 1;
            if (C2354311Gz4.LIZIZ.get(C2354311Gz4.LIZJ) == null) {
                i = 0;
            }
            jSONObject.put("player_state", i);
            jSONObject.put("message_id", string2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("event", "consume_message_err");
            jSONObject2.put("message_id", string2);
            String str2 = "";
            if (obj == null || (string = obj.toString()) == null) {
                string = "";
            }
            jSONObject2.put("gift_id", string);
            jSONObject2.put("err_info", content);
            if (c1640400sgF != null && (str = c1640400sgF.LIZIZ) != null) {
                str2 = str;
            }
            jSONObject2.put("err_title", str2);
            if (c1640400sgF == null || (obj2 = c1640400sgF.LIZ) == null) {
                obj2 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            jSONObject2.put("err_code", obj2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("err_info", content);
            C1641790siU.LJIILIIL(jSONObject2, jSONObject3, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.ut.rec1.gre5", "mo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
