package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.shopping.collect.monitor.error.CollectErrorMonitorType;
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

/* renamed from: X.0DkS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352090DkS {
    public static final Map<String, C352090DkS> LIZIZ = new LinkedHashMap();
    public final JSONObject LIZ;

    public C352090DkS(JSONObject jSONObject) {
        this.LIZ = jSONObject;
    }

    public static void LIZ(String str, String str2, JSONObject jSONObject) throws JSONException {
        try {
            ECProcessMonitor.LJIIJ(ECProcessMonitor.LIZ, "yata_collect_or_ultimate", str, str2, jSONObject, null, null, null, 228);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.col.mon.er.col57", "collectMonitorErrorWithPage", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            ECMonitorService.Companion companion = ECMonitorService.Companion;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("EVENT_ORIGIN_FEATURE", "TEMAI");
            jSONObject2.put("EVENT_PAGE_TECHNOLOGY", "YATA_Android");
            jSONObject2.put(PushMessageHelper.ERROR_TYPE, "CRASH");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("error_msg", e.getMessage());
            jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject3);
            companion.monitorEvent("collect_error_monitor", jSONObject2, null, null);
        }
    }

    public final void LIZIZ(final CollectErrorMonitorType errorType, final String errorMsg, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        final JSONObject jSONObjectLIZ = C280700Asb.LIZ(this.LIZ);
        jSONObjectLIZ.put(PushMessageHelper.ERROR_TYPE, errorType.getValue());
        jSONObjectLIZ.put("error_msg", errorMsg);
        jSONObjectLIZ.put(MiPushMessage.KEY_EXTRA, jSONObject);
        ECMonitorService.Companion.monitorEvent("collect_error_monitor", jSONObjectLIZ, null, null);
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZ(errorType.getValue(), errorMsg, jSONObjectLIZ);
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CollectErrorMonitor_reportError");
        transmitHandler.post(new Runnable() { // from class: X.0DkT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C352090DkS c352090DkS = this.a;
                String value = errorType.getValue();
                String str = errorMsg;
                JSONObject jSONObject2 = jSONObjectLIZ;
                c352090DkS.getClass();
                C352090DkS.LIZ(value, str, jSONObject2);
            }
        });
    }
}
