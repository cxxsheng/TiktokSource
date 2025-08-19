package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0dqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070420dqv {
    public static String LIZIZ(String str) throws JSONException {
        if (str != null && str.length() != 0) {
            C0MIK c0mikLJJIJIIJIL = PlatformAbility.LIZIZ.getLegacy().LJJIJIIJIL(str);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from", "im_notice");
            c0mikLJJIJIIJIL.LIZ.LIZIZ("bdx_monitor_append_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            return c0mikLJJIJIIJIL.LIZIZ();
        }
        return "";
    }

    public static String LIZ(String str) throws JSONException {
        boolean z;
        JSONObject jSONObject;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        Uri uri = Uri.parse(str);
        try {
            String queryParameter = uri.getQueryParameter("bdp_log");
            if (queryParameter != null) {
                jSONObject = new JSONObject(queryParameter);
            } else {
                jSONObject = new JSONObject();
            }
            jSONObject.put("entrance_form", "push");
            jSONObject.put("enter_from_merge", "subscribe_message");
            jSONObject.put("enter_position", "subscribe_message");
            Uri.Builder builderBuildUpon = uri.buildUpon();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            String string = builderBuildUpon.appendQueryParameter("bdp_log", StringsKt__StringsJVMKt.replace$default(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "\\/", "/", false, 4, (Object) null)).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.ut.sch33", "apmicappentp", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return str;
        }
    }
}
