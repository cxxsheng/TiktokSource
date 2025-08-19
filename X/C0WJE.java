package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.sensor.AccMonitor;
import com.bytedance.bdturing.sensor.GyroMonitor;
import com.bytedance.bdturing.sensor.SensorStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WJE, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WJE {
    public AccMonitor LIZ;
    public GyroMonitor LIZIZ;
    public SensorStatus LIZJ;
    public PthreadHandlerThreadV2 LIZLLL;
    public TransmitHandler LJ;
    public final JSONObject LJFF = new JSONObject();

    public final void LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZJ.b.add(Long.valueOf(jCurrentTimeMillis));
        GyroMonitor gyroMonitor = this.LIZIZ;
        if (gyroMonitor != null) {
            gyroMonitor.onPause();
        }
        AccMonitor accMonitor = this.LIZ;
        if (accMonitor != null) {
            accMonitor.onPause();
        }
        JSONObject jSONObject = this.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause_");
        sb.append(jCurrentTimeMillis);
        C01ZZ.LIZIZ(StringBuilderCache.release(sb), "", jSONObject);
    }

    public final void LIZIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZJ.c.add(Long.valueOf(jCurrentTimeMillis));
        GyroMonitor gyroMonitor = this.LIZIZ;
        if (gyroMonitor != null) {
            gyroMonitor.onResume();
        }
        AccMonitor accMonitor = this.LIZ;
        if (accMonitor != null) {
            accMonitor.onResume();
        }
        JSONObject jSONObject = this.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume_");
        sb.append(jCurrentTimeMillis);
        C01ZZ.LIZIZ(StringBuilderCache.release(sb), "", jSONObject);
    }

    public C0WJE(Activity activity) throws JSONException {
        boolean z;
        boolean z2;
        boolean zPrivacyPolicyAgree;
        try {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("bdTuring_sensor");
            this.LIZLLL = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(this.LIZLLL.getLooper());
            QmiHandler.setName2(transmitHandler, "MonitorManager_initSensorHandler_mSensorHandler");
            this.LJ = transmitHandler;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.sen16.MonitorManager", "initSensorHandler", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            C01ZZ.LIZIZ("init_handler_error", "errorMessage:" + e, this.LJFF);
        }
        this.LIZJ = new SensorStatus();
        C825650WKi c825650WKi = C825650WKi.LIZ;
        if (C825650WKi.LJ("common").optInt("h5_verify_acc_switch", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (C825650WKi.LJ("common").optInt("h5_verify_gyro_switch", 0) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
        if (bdTuringConfig != null) {
            zPrivacyPolicyAgree = bdTuringConfig.privacyPolicyAgree();
        } else {
            zPrivacyPolicyAgree = false;
        }
        SensorStatus sensorStatus = this.LIZJ;
        sensorStatus.cb = z2;
        sensorStatus.ve = z;
        sensorStatus.a = zPrivacyPolicyAgree;
        double dOptDouble = C825650WKi.LJ("common").optDouble("sensor_update_interval", 0.05d);
        long jOptInt = C825650WKi.LJ("common").optInt("sensor_max_num", 6000);
        JSONObject jSONObject = this.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("h5AccEnable=");
        sb.append(z);
        sb.append(":h5GyroEnable=");
        sb.append(z2);
        sb.append(":privacyPolicyAgree=");
        sb.append(zPrivacyPolicyAgree);
        sb.append(":updateInterval=");
        sb.append(dOptDouble);
        sb.append(":eventNum=");
        sb.append(jOptInt);
        C01ZZ.LIZIZ("init_config", StringBuilderCache.release(sb), jSONObject);
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("key", "sensor_collect_start");
            jSONObject2.put("h5AccEnable", z);
            jSONObject2.put("h5GyroEnable", z2);
            jSONObject2.put("privacyPolicyAgree", zPrivacyPolicyAgree);
            jSONObject2.put("updateInterval", dOptDouble);
            jSONObject2.put("eventMaxNum", jOptInt);
            EventReport.onEvent("turing_verify_sdk", jSONObject2, null);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bdt.EventReport", "sensorCollectStart", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        if (zPrivacyPolicyAgree) {
            if (dOptDouble > 1.0d) {
                dOptDouble = 1.0d;
            } else if (dOptDouble < 0.01d) {
                dOptDouble = 0.01d;
            }
            int i = (int) (dOptDouble * 1000.0d);
            if (jOptInt > 0) {
                long j = PageSessionHandleDelay.DEFAULT;
                if (jOptInt <= PageSessionHandleDelay.DEFAULT) {
                    j = jOptInt;
                    if (j == 0) {
                        return;
                    }
                }
                if (z) {
                    AccMonitor accMonitor = new AccMonitor(activity, this.LJ, i, j);
                    this.LIZ = accMonitor;
                    this.LIZJ.ef = accMonitor.sensorEnable();
                    C01ZZ.LIZIZ("acc_enbale", Boolean.valueOf(this.LIZJ.ef), this.LJFF);
                    EventReport.LJJIJ(0, this.LIZJ.ef);
                }
                if (!z2) {
                    return;
                }
                GyroMonitor gyroMonitor = new GyroMonitor(activity, this.LJ, i, j);
                this.LIZIZ = gyroMonitor;
                this.LIZJ.ka = gyroMonitor.sensorEnable();
                C01ZZ.LIZIZ("gyro_enbale", Boolean.valueOf(this.LIZJ.ka), this.LJFF);
                EventReport.LJJIJ(1, this.LIZJ.ka);
            }
        }
    }
}
