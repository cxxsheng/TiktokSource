package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447930Hae extends BaseJson implements InterfaceC447330HZg {
    public final C448450HbU a = new C448450HbU();

    public final void LJJ(JSONObject jSONObject) {
        String strValueOf;
        JSONObject jSONObject2 = new JSONObject();
        try {
            strValueOf = String.valueOf(Long.parseLong(jSONObject.optString("client_time")) / 1000);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.ms.cal1.MessageCallbackServiceImpl", "convertMsTimeToSTime", "java/lang/NumberFormatException", ProfileManager.VERSION);
            strValueOf = null;
        }
        add(jSONObject2, "client_time", strValueOf);
        add(jSONObject2, "rid", jSONObject.optString("rule_id"));
        add(jSONObject2, "rid64", jSONObject.optString("rule_id64"));
        add(jSONObject2, "group_id", jSONObject.optString("ttpush_group_id"));
        add(jSONObject2, "sender", jSONObject.optString("sender"));
        ThreadPlus.submitRunnable(new C0HK5("show", jSONObject2));
    }

    public final void LJJI(JSONObject jSONObject) throws JSONException {
        boolean z;
        String strValueOf;
        String strOptString = jSONObject.optString("rule_id64");
        String strOptString2 = jSONObject.optString("sender");
        C448450HbU c448450HbU = this.a;
        c448450HbU.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (TextUtils.equals(c448450HbU.LIZJ, strOptString2) && jElapsedRealtime - c448450HbU.LIZ <= 1000 && TextUtils.equals(c448450HbU.LIZIZ, strOptString)) {
            z = true;
        } else {
            c448450HbU.LIZIZ = strOptString;
            c448450HbU.LIZJ = strOptString2;
            c448450HbU.LIZ = jElapsedRealtime;
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not callback message click because mClickHelper.isDoubleClick,rid64:");
            sb.append(strOptString);
            sb.append(" sender:");
            sb.append(strOptString2);
            C0HZA.LIZIZ("MessageCallbackServiceImpl", StringBuilderCache.release(sb));
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            strValueOf = String.valueOf(Long.parseLong(jSONObject.optString("client_time")) / 1000);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.ms.cal1.MessageCallbackServiceImpl", "convertMsTimeToSTime", "java/lang/NumberFormatException", ProfileManager.VERSION);
            strValueOf = null;
        }
        add(jSONObject2, "client_time", strValueOf);
        add(jSONObject2, "rid", jSONObject.optString("rule_id"));
        add(jSONObject2, "click_position", jSONObject.optString("click_position"));
        add(jSONObject2, "group_id", jSONObject.optString("ttpush_group_id"));
        try {
            add(jSONObject2, "rid64", Long.parseLong(strOptString));
            add(jSONObject2, "sender", Integer.parseInt(strOptString2));
        } catch (NumberFormatException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.pus.ms.cal1.MessageCallbackServiceImpl", "callbackClick", "java/lang/NumberFormatException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("error when parse rid64 and sender to int,rid64:");
            sb2.append(strOptString);
            sb2.append(" sender:");
            sb2.append(strOptString2);
            C0HZA.LJ("MessageCallbackServiceImpl", StringBuilderCache.release(sb2));
        }
        ThreadPlus.submitRunnable(new C0HK5("click", jSONObject2));
    }

    public final void LJJII(JSONObject jSONObject, boolean z) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("callback message click because body.callbackClick is true,param is ");
            sb.append(jSONObject);
            C0HZA.LIZIZ("MessageCallbackServiceImpl", StringBuilderCache.release(sb));
            LJJI(jSONObject);
            return;
        }
        C0HZB.LIZIZ().getClass();
        if (C0HZB.LIZLLL().LLI().b) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("callback message click because MsgCallbackSettings.callbackMsgClick is true, param is ");
            sb2.append(jSONObject);
            C0HZA.LIZIZ("MessageCallbackServiceImpl", StringBuilderCache.release(sb2));
            LJJI(jSONObject);
            return;
        }
        C0HZA.LIZIZ("MessageCallbackServiceImpl", "not callback message click");
    }
}
