package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DCU, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DCU {
    public static final C0DCU LIZ = new C0DCU();

    public static String LIZ(String str, Map options) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(options, "options");
        if (TextUtils.isEmpty(str)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.ut.ecv4", "apjkv", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e, "V1LogUtil");
                jSONObject = new JSONObject();
            }
        }
        try {
            for (Map.Entry entry : options.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc.ut.ecv4", "apjkv", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e2, "V1LogUtil");
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static void LIZLLL(long j, String label, String value, JSONObject extra) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        ECEventService.INSTANCE.logV1(applicationContext, "views_product_item", label, value, j, extra);
    }

    public static void LJ(long j, String label, String value, JSONObject extra) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        ECEventService.INSTANCE.logV1(applicationContext, "shop_ad", label, value, j, extra);
    }

    public static JSONObject LIZIZ(Long l, String logExtra, String adExtraData, String str) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(logExtra)) {
            jSONObject.put("log_extra", logExtra);
        }
        if (!TextUtils.isEmpty(adExtraData)) {
            jSONObject.put("ad_extra_data", adExtraData);
            if (str != null) {
                jSONObject.put("refer", str);
            }
            if (l != null) {
                l.longValue();
                jSONObject.put("duration", l.longValue());
            }
        }
        jSONObject.put("is_ad_event", ProfileManager.VERSION);
        jSONObject.put("is_ad", ProfileManager.VERSION);
        String networkAccessType = ECNetworkService.INSTANCE.getNetworkAccessType(ECAppInfoService.INSTANCE.getApplicationContext());
        if ((!StringUtils.isEmpty(networkAccessType)) && networkAccessType != null) {
            jSONObject.put("nt", networkAccessType);
        }
        return jSONObject;
    }
}
