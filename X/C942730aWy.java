package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* renamed from: X.0aWy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C942730aWy extends AbstractC1481590oY6 {
    public C942730aWy(WeakReference<Context> weakReference) {
        super(weakReference);
    }

    public static Boolean LJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(!TextUtils.equals(Uri.parse(str).getQueryParameter("engine_type"), "old"));
    }

    public C942730aWy(WeakReference<Context> weakReference, WeakReference<View> weakReference2) {
        super(weakReference, weakReference2);
    }

    public static void LIZLLL(Bundle bundle, JSONObject jSONObject) throws NumberFormatException {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        long j;
        long j2;
        if (jSONObject.has("business_params") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("business_params")) != null && jSONObjectOptJSONObject.has("live_community_params") && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("live_community_params")) != null) {
            boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("show_red_envelope", false);
            String strOptString = jSONObjectOptJSONObject2.optString("red_envelope_id", ProfileManager.VERSION);
            boolean zOptBoolean2 = jSONObjectOptJSONObject2.optBoolean("show_lottery", false);
            String strOptString2 = jSONObjectOptJSONObject2.optString("lottery_id", "0");
            bundle.putBoolean("click_red_packet_from_preview", zOptBoolean);
            try {
                j = Long.parseLong(strOptString2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.met.ope14", "prbusp", "java/lang/Exception", ProfileManager.VERSION);
                j = 0;
            }
            try {
                j2 = Long.parseLong(strOptString);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.bro1.j.met.ope14", "prbusp", "java/lang/Exception", ProfileManager.VERSION);
                j2 = 1;
            }
            bundle.putLong("click_red_packet_from_preview_id", j2);
            bundle.putBoolean("click_lottery_from_preview", zOptBoolean2);
            bundle.putLong("preview_lottery_id", j);
        }
    }
}
