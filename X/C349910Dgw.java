package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuErrorMonitorType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Dgw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349910Dgw {
    public static final Map<String, C349910Dgw> LIZIZ = new LinkedHashMap();
    public final JSONObject LIZ;

    public C349910Dgw(JSONObject jSONObject) {
        this.LIZ = jSONObject;
    }

    public static void LIZIZ(String str, String str2, JSONObject jSONObject) throws JSONException {
        try {
            ECProcessMonitor.LJIIJ(ECProcessMonitor.LIZ, "yata_sku_or_ultimate", str, str2, jSONObject, null, null, null, 228);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.com.mon.er.sku19", "skumoerwpag", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            ECMonitorService.Companion companion = ECMonitorService.Companion;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("EVENT_ORIGIN_FEATURE", "TEMAI");
            jSONObject2.put("EVENT_PAGE_TECHNOLOGY", "YATA_Android");
            jSONObject2.put(PushMessageHelper.ERROR_TYPE, "CRASH");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("error_msg", e.getMessage());
            jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject3);
            companion.monitorEvent("sku_error_monitor", jSONObject2, null, null);
        }
    }

    public final void LIZ(final SkuErrorMonitorType errorType, final String errorMsg, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        final JSONObject jSONObjectLIZ = C280700Asb.LIZ(this.LIZ);
        jSONObjectLIZ.put(PushMessageHelper.ERROR_TYPE, errorType.getValue());
        jSONObjectLIZ.put("error_msg", errorMsg);
        jSONObjectLIZ.put(MiPushMessage.KEY_EXTRA, jSONObject);
        ECMonitorService.Companion.monitorEvent("sku_error_monitor", jSONObjectLIZ, null, null);
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZIZ(errorType.getValue(), errorMsg, jSONObjectLIZ);
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SkuErrorMonitor_reportError");
        transmitHandler.post(new Runnable() { // from class: X.0Dgy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C349910Dgw c349910Dgw = this.a;
                String value = errorType.getValue();
                String str = errorMsg;
                JSONObject jSONObject2 = jSONObjectLIZ;
                c349910Dgw.getClass();
                C349910Dgw.LIZIZ(value, str, jSONObject2);
            }
        });
    }
}
