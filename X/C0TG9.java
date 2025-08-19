package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Stopwatch;
import com.google.common.util.concurrent.FutureCallback;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.io.File;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0TG9, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TG9 implements FutureCallback<SynthetiseResult> {
    public final File LIZ;
    public final long LIZIZ;
    public final Stopwatch LIZJ = Stopwatch.createStarted();

    @Override // com.google.common.util.concurrent.FutureCallback
    public final void onFailure(Throwable th) {
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public final void onSuccess(SynthetiseResult synthetiseResult) {
        final long jElapsed = this.LIZJ.elapsed(TimeUnit.MILLISECONDS);
        if (this.LIZ.exists()) {
            final float f = this.LIZIZ / jElapsed;
            CreativeMonitorExperiment.LJIIJ("type_av_publish_concat", new Function1() { // from class: X.0IOP
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) throws JSONException {
                    float f2 = f;
                    long j = jElapsed;
                    JSONObject jSONObject = (JSONObject) obj;
                    try {
                        jSONObject.put("speed", f2);
                        jSONObject.put("processTime", j);
                        return null;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.syn17", "lamsuc4", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
            });
        }
    }

    public C0TG9(String str, long j) {
        this.LIZ = new File(str);
        this.LIZIZ = j;
    }
}
