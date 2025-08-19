package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEListener;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vgt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1756120vgt implements VEListener.VECallListener {
    public final /* synthetic */ float LIZ;
    public final /* synthetic */ VEListener.VECallListener LIZIZ;

    @Override // com.ss.android.vesdk.VEListener.VECallListener
    public final void onDone(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rate", this.LIZ);
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, i);
            if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
                C1765520vw3.onEvent("vesdk_event_recorder_start_record_async", jSONObject, "business", false, true);
            } else {
                C1765520vw3.onEvent("vesdk_event_recorder_start_record_async", jSONObject, "business");
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder$2", "onDone", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        VEListener.VECallListener vECallListener = this.LIZIZ;
        if (vECallListener != null) {
            vECallListener.onDone(i);
        }
    }

    public C1756120vgt(float f, VEListener.VECallListener vECallListener) {
        this.LIZ = f;
        this.LIZIZ = vECallListener;
    }
}
