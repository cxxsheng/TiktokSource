package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.FutureCallback;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseException;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0T4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745110T4o implements FutureCallback<SynthetiseResult> {
    @Override // com.google.common.util.concurrent.FutureCallback
    public final void onSuccess(SynthetiseResult synthetiseResult) {
        CreativeMonitorExperiment.LJIIIZ(0, "aweme_synthesis_error_rate_vesdk", C745100T4n.LIZ(synthetiseResult).build());
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public final void onFailure(Throwable th) throws JSONException {
        int code;
        SynthetiseResult result;
        if (th instanceof SynthetiseException) {
            SynthetiseException synthetiseException = (SynthetiseException) th;
            code = synthetiseException.getCode();
            result = synthetiseException.getResult();
            String string = result.toString();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("fileInfo", string);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.syn12", "mofxer", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            CreativeMonitorExperiment.LJIIJJI("synthesis_error", jSONObject);
        } else {
            code = 10038;
            result = null;
        }
        EventJsonBuilder eventJsonBuilderLIZ = C745100T4n.LIZ(result);
        eventJsonBuilderLIZ.addValuePair(BgAudioManagerClient.API_CALLBACK_EXCEPTION, C1785210wRo.LIZ(th));
        CreativeMonitorExperiment.LJIIIZ(code, "aweme_synthesis_error_rate_vesdk", eventJsonBuilderLIZ.build());
    }
}
