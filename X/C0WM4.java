package X;

import android.content.res.Resources;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.livedetect.TuringLiveDetectActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0WM4, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0WM4 implements InterfaceC825880WLf {
    public final /* synthetic */ TuringLiveDetectActivity LIZ;

    public C0WM4(TuringLiveDetectActivity turingLiveDetectActivity) {
        this.LIZ = turingLiveDetectActivity;
    }

    @Override // X.InterfaceC825880WLf
    public final void onError(Throwable th) {
        this.LIZ.Z3(new Runnable() { // from class: X.0WM2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                TuringLiveDetectActivity turingLiveDetectActivity = this.a.LIZ;
                turingLiveDetectActivity.getClass();
                TimonTransmit.android_app_Activity_runOnUiThread(turingLiveDetectActivity, new C0WJR(turingLiveDetectActivity));
                this.a.LIZ.d4(null);
            }
        });
    }

    @Override // X.InterfaceC825880WLf
    public final void LIZ(final int i, final JSONObject jSONObject, final String... strArr) {
        this.LIZ.Z3(new Runnable() { // from class: X.0WLu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException, Resources.NotFoundException {
                TuringLiveDetectActivity turingLiveDetectActivity = this.d.LIZ;
                turingLiveDetectActivity.getClass();
                TimonTransmit.android_app_Activity_runOnUiThread(turingLiveDetectActivity, new C0WJR(turingLiveDetectActivity));
                boolean zOptBoolean = true;
                if (i == 200) {
                    TuringLiveDetectActivity turingLiveDetectActivity2 = this.d.LIZ;
                    turingLiveDetectActivity2.l = 0;
                    EventReport.LIZJ(turingLiveDetectActivity2.v, "", true);
                    final TuringLiveDetectActivity turingLiveDetectActivity3 = this.d.LIZ;
                    turingLiveDetectActivity3.f.setDetectResult(true);
                    TransmitHandler transmitHandler = turingLiveDetectActivity3.e;
                    if (transmitHandler != null) {
                        transmitHandler.postDelayed(new Runnable() { // from class: X.0WM6
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                turingLiveDetectActivity3.finish();
                            }
                        }, 500L);
                        return;
                    }
                    return;
                }
                this.d.LIZ.f.setDetectResult(false);
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 != null) {
                    zOptBoolean = jSONObject2.optBoolean("retryable", false);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("retryable:");
                sb.append(zOptBoolean);
                EventReport.LIZJ(this.d.LIZ.v, StringBuilderCache.release(sb), false);
                if (zOptBoolean) {
                    this.d.LIZ.d4(strArr);
                } else {
                    this.d.LIZ.a4(strArr);
                }
            }
        });
    }
}
