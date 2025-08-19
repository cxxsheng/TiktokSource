package X;

import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.core.encrypt.TTEncryptUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.usergrowth.data.deviceinfo.DeviceInfo;
import com.bytedance.usergrowth.data.deviceinfo.HostCommonServices;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class RunnableC455440Hml implements Runnable {
    public CallbackRunnable _d_p;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final AtomicBoolean f = new AtomicBoolean(false);
    public final /* synthetic */ C455430Hmk g;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        if (!C455360Hmd.LIZIZ()) {
            return;
        }
        C455430Hmk c455430Hmk = this.g;
        if (c455430Hmk.LIZJ == null) {
            c455430Hmk.LIZJ = new C455050Hm8(c455430Hmk.LIZ, c455430Hmk.LJFF, 4);
        }
        C455430Hmk c455430Hmk2 = this.g;
        if (c455430Hmk2.LIZLLL == null) {
            c455430Hmk2.LIZLLL = new C455050Hm8(c455430Hmk2.LIZ, c455430Hmk2.LJFF, 1);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            C455430Hmk c455430Hmk3 = this.g;
            this.a = c455430Hmk3.LIZJ.LIZ(new C455470Hmo(this, jSONObject), c455430Hmk3.LJ);
            C455430Hmk c455430Hmk4 = this.g;
            this.b = c455430Hmk4.LIZLLL.LIZ(new C455480Hmp(this, jSONObject), c455430Hmk4.LJ);
            this.f.set(true);
            if (!this.a && !this.b) {
                LIZ(jSONObject);
            }
            if (!this.a || !this.b) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("Gyroscope", this.a);
                jSONObject2.put("Gyroscope", this.b);
                HostCommonServices.LIZLLL("ugd_sensor_enable", jSONObject2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.use88.dat.dev32.TimingTask$CollectRunnable", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("stacktrace", Log.getStackTraceString(th));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.TimingTask$CollectRunnable", "ru", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            HostCommonServices.LIZLLL("weasel_cron_failed", jSONObject3);
        }
    }

    public RunnableC455440Hml(C455430Hmk c455430Hmk) {
        this.g = c455430Hmk;
    }

    public final void LIZ(JSONObject jSONObject) throws JSONException {
        if (this.a && !this.c) {
            return;
        }
        if ((this.b && !this.d) || this.e) {
            return;
        }
        this.e = true;
        if (C455360Hmd.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C455430Hmk.LJI);
            sb.append(" => ");
            sb.append(jSONObject);
            HostCommonServices.LJ(StringBuilderCache.release(sb));
            this.g.LIZIZ.getClass();
            C2396391Ikk c2396391IkkNewBuilder = DeviceInfo.CronUploadInfo.newBuilder();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("gyro");
            if (jSONObjectOptJSONObject != null) {
                C2396411Ikm c2396411IkmNewBuilder = DeviceInfo.Gyro.newBuilder();
                c2396411IkmNewBuilder.setX((float) jSONObjectOptJSONObject.optDouble("x"));
                c2396411IkmNewBuilder.setY((float) jSONObjectOptJSONObject.optDouble("y"));
                c2396411IkmNewBuilder.setZ((float) jSONObjectOptJSONObject.optDouble("z"));
                c2396391IkkNewBuilder.setGyro(c2396411IkmNewBuilder);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("acceleration");
            if (jSONObjectOptJSONObject2 != null) {
                C2396401Ikl c2396401IklNewBuilder = DeviceInfo.Acceleration.newBuilder();
                c2396401IklNewBuilder.setX((float) jSONObjectOptJSONObject2.optDouble("x"));
                c2396401IklNewBuilder.setY((float) jSONObjectOptJSONObject2.optDouble("y"));
                c2396401IklNewBuilder.setZ((float) jSONObjectOptJSONObject2.optDouble("z"));
                c2396391IkkNewBuilder.setAcceleration(c2396401IklNewBuilder);
            }
            byte[] byteArray = c2396391IkkNewBuilder.build().toByteArray();
            byte[] bArrEncrypt = TTEncryptUtils.encrypt(byteArray, byteArray.length);
            try {
                InterfaceC455490Hmq interfaceC455490Hmq = this.g.LIZIZ;
                String strLIZ = C455240HmR.LIZ("/weasel/v1/cron/");
                ((C455420Hmj) interfaceC455490Hmq).getClass();
                String strOptString = new JSONObject(HostCommonServices.LIZJ(strLIZ, new HashMap(), bArrEncrypt)).optString("msg");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("/weasel/v1/cron/ 返回 :");
                sb2.append(strOptString);
                HostCommonServices.LJ(StringBuilderCache.release(sb2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.TimingTask$CollectRunnable", "upi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("stacktrace", Log.getStackTraceString(e));
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.use88.dat.dev32.TimingTask$CollectRunnable", "upi", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                HostCommonServices.LIZLLL("weasel_cron_failed", jSONObject2);
            }
        }
    }
}
