package X;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566940qll {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(C1566930qlk model, String reason) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(reason, "reason");
        LIZIZ("othershow_fail", model.q, reason);
    }

    @JvmStatic
    public static final void LIZIZ(String str, C934540aJl c934540aJl, String str2) throws JSONException {
        IAppLogDepend iAppLogDepend;
        String category;
        Application application;
        Context applicationContext;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_ad_event", ProfileManager.VERSION);
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null && (application = iHostContextDepend.getApplication()) != null && (applicationContext = application.getApplicationContext()) != null) {
            String networkAccessType = NetworkUtils.getNetworkAccessType(applicationContext);
            if (!TextUtils.isEmpty(networkAccessType)) {
                jSONObject.put("nt", networkAccessType);
            }
        }
        try {
            IAppLogDepend iAppLogDepend2 = C1544500qBZ.LIZIZ;
            if (iAppLogDepend2 == null || (category = iAppLogDepend2.getCategory(true)) == null || category.length() <= 0 || jSONObject.put("category", category) == null) {
                jSONObject.put("category", "umeng");
            }
            jSONObject.put("tag", "background_ad");
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("label", str);
            }
            Long l = c934540aJl.LIZ;
            if (l != null && l.longValue() > 0) {
                jSONObject.put("value", String.valueOf(c934540aJl.LIZ));
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("background_type", c934540aJl.LJFF);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject2.put("fail_reason", str2);
            }
            jSONObject.put("ad_extra_data", jSONObject2);
            if (!TextUtils.isEmpty(c934540aJl.LJ)) {
                jSONObject.put("log_extra", c934540aJl.LJ);
            }
            if (str.length() > 0 && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
                iAppLogDepend.onEventV3Json(str, jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.mas.ut.web66", "senev3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
