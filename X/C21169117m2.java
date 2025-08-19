package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.wallet.model.PayChannel;
import com.bytedance.android.live.wallet.utils.monitor.OrderMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17m2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21169117m2 {
    public static String LIZ(Map<String, String> map) {
        if (map != null) {
            String str = map.get("pay_info");
            if (TextUtils.isEmpty(str)) {
                return map.get("tt_cj_pay_payment_method");
            }
            try {
                return LJ(JSONObjectProtectorUtils.getString(new JSONObject(str), "paytype"));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.wal.pay1.wal4", "gpaymetfcalban2i", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }
        return "";
    }

    public static String LJ(String str) {
        if (TextUtils.equals(str, "wx")) {
            return "wxpay";
        }
        if (TextUtils.equals(str, "alipay")) {
            return "alipay";
        }
        if (TextUtils.equals(str, "quickpay")) {
            return "card";
        }
        if (TextUtils.equals(str, "balance")) {
            return "change";
        }
        return "";
    }

    public static void LIZJ(int i, String str, long j, PayChannel payChannel, String str2) {
        OrderMonitor.Stage stage;
        HashMap map = new HashMap();
        map.put("product_id", Long.valueOf(j));
        map.put("order_id", str);
        map.put("error_code", str2);
        map.put("error_msg", "");
        map.put("channel", payChannel.getValue());
        if (i == 0) {
            C1611440rvX.LIZ(10, 0L, i, map);
            return;
        }
        C1611440rvX.LIZ(10, 0L, i, map);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttlive_charge_pay_sequence");
        sb.append("_error");
        C936910aNa.LJIIIZ(i + 10, StringBuilderCache.release(sb), 0L, map);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("detail_code", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.wal.pay1.wal4", "hpaymo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (payChannel == PayChannel.WEIXIN) {
            stage = OrderMonitor.Stage.WECHAT_PAY;
        } else {
            stage = OrderMonitor.Stage.ALI_PAY;
        }
        OrderMonitor.LIZ(stage, String.valueOf(i), "", jSONObject);
    }

    public static void LIZLLL(int i, int i2, C21187817p3 c21187817p3, Throwable th, String str) throws JSONException {
        int errorCode;
        String message;
        HashMap map = new HashMap();
        map.put("times", Integer.valueOf(i2));
        map.put("order_id", c21187817p3.LIZ());
        map.put("channel_id", null);
        if (th instanceof ApiException) {
            errorCode = ((ApiException) th).getErrorCode();
        } else {
            errorCode = -11;
        }
        if (th != null) {
            message = th.getMessage();
        } else {
            message = "";
        }
        if (i == 0) {
            C1611440rvX.LIZ(20, 0L, i, map);
            return;
        }
        map.put("error_code", Integer.valueOf(errorCode));
        map.put("error_msg", message);
        map.put("pay_error_code", str);
        C1611440rvX.LIZ(20, 0L, i, map);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttlive_charge_pay_sequence");
        sb.append("_error");
        C936910aNa.LJIIIZ(i + 20, StringBuilderCache.release(sb), 0L, map);
        OrderMonitor.LIZ(OrderMonitor.Stage.CHECK_ORDER, String.valueOf(errorCode), message, new JSONObject());
    }

    public static void LIZIZ(long j, int i, PayChannel payChannel, long j2, Throwable th) throws JSONException {
        int errorCode;
        String message;
        long jUptimeMillis = SystemClock.uptimeMillis() - j;
        HashMap map = new HashMap();
        map.put("product_id", Long.valueOf(j2));
        map.put("channel", payChannel.getValue());
        if (i == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ttlive_charge_order");
            sb.append("_all");
            C936910aNa.LJIIIZ(i, StringBuilderCache.release(sb), jUptimeMillis, map);
            C1611440rvX.LIZ(0, jUptimeMillis, i, map);
            return;
        }
        if (th instanceof ApiException) {
            errorCode = ((ApiException) th).getErrorCode();
        } else {
            errorCode = -14;
        }
        if (th != null) {
            message = th.getMessage();
        } else {
            message = "";
        }
        map.put("error_code", Integer.valueOf(errorCode));
        map.put("error_msg", message);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ttlive_charge_order");
        sb2.append("_all");
        C936910aNa.LJIIIZ(i, StringBuilderCache.release(sb2), jUptimeMillis, map);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ttlive_charge_order");
        sb3.append("_error");
        C936910aNa.LJIIIZ(i, StringBuilderCache.release(sb3), jUptimeMillis, map);
        OrderMonitor.LIZ(OrderMonitor.Stage.CREATE_ORDER, String.valueOf(errorCode), message, null);
    }
}
