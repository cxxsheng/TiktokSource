package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fc2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1138070fc2 extends AbstractC8145030a {
    public static final C1138070fc2 c = new C1138070fc2();
    public static final C8147030c d = C8146030b.LIZ;
    public static final String e = "push_info";

    @Override // X.AbstractC8145030a, X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return d;
    }

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return e;
    }

    public static long LJIIJ(JSONObject jSONObject) throws NumberFormatException {
        String strSubstring = "0";
        long jOptLong = jSONObject.optLong("group_id", 0L);
        if (jOptLong > 0) {
            return jOptLong;
        }
        try {
            String strOptString = jSONObject.optString("group_id_str", "0");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            long j = Long.parseLong(strOptString);
            if (j > 0) {
                return j;
            }
            Uri uri = Uri.parse(jSONObject.optString("open_url"));
            String queryParameter = uri.getQueryParameter("gids");
            if (queryParameter != null) {
                strSubstring = queryParameter;
            }
            if (StringsKt__StringsKt.contains$default((CharSequence) strSubstring, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, (Object) null)) {
                strSubstring = strSubstring.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, Constants.ACCEPT_TIME_SEPARATOR_SP, 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            long j2 = Long.parseLong(strSubstring);
            if (j2 != 0) {
                return j2;
            }
            String queryParameter2 = uri.getQueryParameter("push_id");
            if (queryParameter2 != null) {
                jOptLong = Long.parseLong(queryParameter2);
                if (jOptLong != 0) {
                    return jOptLong;
                }
                return jOptLong;
            }
            return 0L;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.awe.com3.pus21", "trlogrid", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return jOptLong;
        }
    }

    @Override // X.AbstractC8145030a
    public final void LJIIIZ(C030M context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        String latestPushBody = PushService.createIPushApibyMonsterPlugin(false).getLatestPushBody();
        if (TextUtils.isEmpty(latestPushBody)) {
            return;
        }
        Intrinsics.checkNotNull(latestPushBody);
        try {
            JSONObject jSONObject = new JSONObject(latestPushBody);
            JSONObject jSONObject2 = new JSONObject(jSONObject.optString("ttpush_event_extra"));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("group_id", LJIIJ(jSONObject));
            jSONObject3.put("user_id", jSONObject2.optLong("uid"));
            jSONObject3.put("device_id", DeviceidManager.INSTANCE.tryGetDeviceId());
            jSONObject3.put("click_time", jSONObject.optLong("click_time", 0L));
            jSONObject3.put("event_type", jSONObject2.optString("event_type", ""));
            jSONObject3.put("item_type", jSONObject2.optString("item_type", ""));
            jSONObject3.put("push_type", jSONObject2.optString("push_type", ""));
            this.a.LIZ(jSONObject3);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.awe.com3.pus21", "con1pusbo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }
}
