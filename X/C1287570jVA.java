package X;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.data.type.PerfData;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jVA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1287570jVA extends AbstractC1283320jOJ {
    public boolean h;
    public int i;
    public long j;
    public String k;
    public boolean r;
    public final ConcurrentHashMap<String, C1287630jVG> l = new ConcurrentHashMap<>();

    /* renamed from: m, reason: collision with root package name */
    public final Object f3128m = new Object();
    public long n = 0;
    public float o = 0.0f;
    public long p = 0;
    public long q = 0;
    public final C1286820jTx s = C1287100jUP.LIZ;

    /* renamed from: t, reason: collision with root package name */
    public final CopyOnWriteArrayList<Long> f3129t = new CopyOnWriteArrayList<>();
    public final C1287580jVB u = new C1287580jVB(this);

    @Override // X.AbstractC1283320jOJ
    public final void LJFF() {
    }

    @Override // X.AbstractC1283320jOJ
    public final long LJIIIIZZ() {
        return this.j;
    }

    @Override // X.AbstractC1283320jOJ
    public final boolean LIZJ() {
        return !this.b;
    }

    public final void LJIIJ() {
        this.n = 0L;
        this.o = 0.0f;
    }

    public final void LJIIIZ() {
        if (!TextUtils.isEmpty(this.k)) {
            this.k = null;
            AsyncEventManager.getInstance().removeTimeTask(this);
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = C1287600jVD.LIZ;
            if (pthreadHandlerThreadV2 != null) {
                pthreadHandlerThreadV2.quit();
                ((C1287580jVB) C1287600jVD.LIZJ).LIZ.LJIIJ();
                C1287600jVD.LIZ = null;
                C1287600jVD.LIZIZ = null;
                C1287600jVD.LIZJ = null;
            }
            LJIIJ();
        }
    }

    public C1287570jVA() {
        boolean z;
        this.e = "battery";
        Context context = ApmContext.getContext();
        try {
            Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, new BroadcastReceiver() { // from class: X.0H0S
                public AsyncContext _async_context;

                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context2, Intent intent) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZ(intent);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                public final void LIZ(Intent intent) {
                    boolean z2;
                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                    LocationManagerLancet.dealWithLocationEnableChanged(intent);
                    if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                    int intExtra = intent.getIntExtra("status", -1);
                    C1287570jVA c1287570jVA = this.LIZ;
                    if (intExtra != 2 && intExtra != 5) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    c1287570jVA.r = z2;
                    if (z2) {
                        synchronized (c1287570jVA.f3128m) {
                            this.LIZ.LJIIIZ();
                        }
                    }
                }
            }, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver != null) {
                int intExtra = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("status", -1);
                if (intExtra != 2 && intExtra != 5) {
                    z = false;
                } else {
                    z = true;
                }
                this.r = z;
                return;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.bat13.BatteryEnergyCollector", "initBatteryReceiver", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.r = true;
    }

    @Override // X.AbstractC1283320jOJ
    public final void LJ() throws JSONException {
        for (Map.Entry<String, C1287630jVG> entry : this.l.entrySet()) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(Scene.SCENE_SERVICE, entry.getKey());
                jSONObject.put("current", entry.getValue().LIZ);
                jSONObject.put("capacity", entry.getValue().LIZLLL);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("cpu_time", entry.getValue().LIZIZ);
                jSONObject3.put("traffic", entry.getValue().LIZJ);
                jSONObject3.put("loc", entry.getValue().LJ.toString());
                C1284700jQX.LJI().LIZIZ(new PerfData("battery", "", jSONObject, jSONObject2, jSONObject3));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.bat13.BatteryEnergyCollector", "ost", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        this.l.clear();
    }

    @Override // X.AbstractC1283320jOJ, com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onFront(Activity activity) {
        super.onFront(activity);
    }

    @Override // X.AbstractC1283320jOJ, com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onBackground(Activity activity) {
        super.onBackground(activity);
        AsyncEventManager.getInstance().removeTimeTask(this);
        synchronized (this.f3128m) {
            LJIIIZ();
        }
    }

    @Override // X.AbstractC1283320jOJ
    public final void LIZ(JSONObject jSONObject) {
        boolean z = false;
        if (jSONObject.optInt("energy_enable", 0) == 1) {
            z = true;
        }
        this.h = z;
        if (z) {
            this.i = jSONObject.optInt("battery_energy_sample_interval", 3000);
            this.j = jSONObject.optLong("battery_energy_upload_interval", 120000L);
        } else {
            ActivityLifeObserver.getInstance().unregister(this);
            AsyncEventManager.getInstance().removeTimeTask(this);
        }
    }
}
