package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.wallet.monitor.WalletMonitorEvent;
import com.bytedance.android.live.wallet.monitor.WalletMonitorService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17lz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21168817lz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Throwable th, Map map) {
        if (th == null) {
            return;
        }
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (!TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                map.put("error_code", Integer.valueOf(apiServerException.getErrorCode()));
                String errorMsg = apiServerException.getErrorMsg();
                Intrinsics.checkNotNull(errorMsg);
                map.put("error_msg", errorMsg);
                return;
            }
        }
        if (th instanceof ApiException) {
            ApiException apiException = (ApiException) th;
            map.put("error_code", Integer.valueOf(apiException.getErrorCode()));
            String message = apiException.getMessage();
            if (message == null) {
                return;
            }
            map.put("error_msg", message);
            return;
        }
        if (!(th instanceof Exception)) {
            return;
        }
        map.put("error_code", -1);
        String message2 = th.getMessage();
        if (message2 == null) {
            return;
        }
        map.put("error_msg", message2);
    }

    public static void LIZJ(WalletMonitorService monitorService, Map extra, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(monitorService, "monitorService");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LIZIZ(th, extra);
        LIZ(monitorService.getServiceName(), 0, extra);
    }

    public static void LIZ(String str, int i, Map extra) throws JSONException {
        Intrinsics.checkNotNullParameter(extra, "extra");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : extra.entrySet()) {
            try {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.wal.ut.mon.wal5", "matj", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        C936910aNa.LJIIL(str, i, jSONObject);
    }

    public static void LIZLLL(boolean z, WalletMonitorEvent walletMonitorEvent, Map extra, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(walletMonitorEvent, "walletMonitorEvent");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LIZIZ(th, extra);
        LIZ(walletMonitorEvent.getService().getServiceName(), walletMonitorEvent.getStatusCode() + (!z ? 1 : 0), extra);
    }
}
