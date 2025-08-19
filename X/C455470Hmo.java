package X;

import android.hardware.SensorEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.usergrowth.data.deviceinfo.HostCommonServices;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hmo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C455470Hmo implements InterfaceC455080HmB {
    public final /* synthetic */ JSONObject LIZ;
    public final /* synthetic */ RunnableC455440Hml LIZIZ;

    @Override // X.InterfaceC455080HmB
    public final void onTimeout() {
        LIZ(null);
    }

    @Override // X.InterfaceC455080HmB
    public final void LIZ(final SensorEvent sensorEvent) {
        C455430Hmk c455430Hmk = this.LIZIZ.g;
        Runnable runnable = new Runnable() { // from class: X.0Hmm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject;
                RunnableC455440Hml runnableC455440Hml;
                RunnableC455440Hml runnableC455440Hml2 = this.b.LIZIZ;
                SensorEvent sensorEvent2 = sensorEvent;
                runnableC455440Hml2.getClass();
                if (sensorEvent2 == null) {
                    jSONObject = null;
                } else {
                    float[] fArr = sensorEvent2.values;
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("x", fArr[0]).put("y", fArr[1]).put("z", fArr[2]);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.TimingTask$CollectRunnable", "createGyro", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                synchronized (this) {
                    if (sensorEvent != null) {
                        C455040Hm7.LIZ(this.b.LIZ, "gyro", jSONObject);
                    }
                    runnableC455440Hml = this.b.LIZIZ;
                    runnableC455440Hml.c = true;
                }
                if (runnableC455440Hml.f.get()) {
                    C455470Hmo c455470Hmo = this.b;
                    c455470Hmo.LIZIZ.LIZ(c455470Hmo.LIZ);
                }
            }
        };
        c455430Hmk.getClass();
        HostCommonServices.LIZIZ(runnable);
    }

    public C455470Hmo(RunnableC455440Hml runnableC455440Hml, JSONObject jSONObject) {
        this.LIZIZ = runnableC455440Hml;
        this.LIZ = jSONObject;
    }
}
