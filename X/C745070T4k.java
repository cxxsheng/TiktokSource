package X;

import Y.AObjectS309S0100000_18;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.FutureCallback;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0T4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745070T4k implements FutureCallback<SynthetiseResult> {
    public final List<String> LIZ;

    @Override // com.google.common.util.concurrent.FutureCallback
    public final void onFailure(Throwable th) {
    }

    public C745070T4k(List<String> list) {
        this.LIZ = list;
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public final void onSuccess(SynthetiseResult synthetiseResult) {
        final SynthetiseResult synthetiseResult2 = synthetiseResult;
        if (synthetiseResult2.audioLength - synthetiseResult2.videoLength > 3000.0f) {
            final int iLIZ = (int) C711390Roc.LIZ(synthetiseResult2.editPreviewInfo);
            CreativeMonitorExperiment.LJIIJ("aweme_synthesis_lost_video_log", new Function1() { // from class: X.0T4j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) throws JSONException {
                    SynthetiseResult synthetiseResult3 = synthetiseResult2;
                    int i = iLIZ;
                    JSONObject jSONObject = (JSONObject) obj;
                    try {
                        jSONObject.put("fileInfo", synthetiseResult3.toString());
                        jSONObject.put("duration", i);
                        return null;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.syn9", "lam5err", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
            });
        }
        if (!this.LIZ.isEmpty()) {
            CreativeMonitorExperiment.LJIIJ("aweme_synthesis_skip_frame_log", new AObjectS309S0100000_18(this, 1));
        }
    }
}
