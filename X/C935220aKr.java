package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.performance.battery.LivePerformancePowerHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0aKr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935220aKr {
    public boolean LIZJ;
    public boolean LJIIJJI;
    public float LIZLLL = -1.0f;
    public int LJ = -1;
    public int LJFF = -1;
    public int LJI = 1;
    public int LJII = 1;
    public boolean LJIIIIZZ = true;
    public int LJIIIZ = -1;
    public int LJIIJ = -1;
    public C935250aKu LIZ = new BroadcastReceiver() { // from class: X.0aKu
        public AsyncContext _async_context;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public final void LIZ(Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            if (!AppMonitor.INSTANCE.isAppBackground()) {
                if (intent != null) {
                    if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                } else {
                    return;
                }
            } else if (intent == null) {
                return;
            }
            this.LIZ.getClass();
            boolean z = false;
            this.LIZ.LIZLLL = intent.getIntExtra("temperature", 0) / 10.0f;
            this.LIZ.LJ = intent.getIntExtra("level", -1);
            this.LIZ.LJFF = intent.getIntExtra("scale", -1);
            this.LIZ.LJI = intent.getIntExtra("status", 1);
            this.LIZ.LJII = intent.getIntExtra("health", 1);
            this.LIZ.LJIIIIZZ = intent.getBooleanExtra("present", true);
            this.LIZ.LJIIIZ = intent.getIntExtra("plugged", -1);
            this.LIZ.LJIIJ = intent.getIntExtra("voltage", -1);
            C935220aKr c935220aKr = this.LIZ;
            if (intent.getStringExtra("technology") != null) {
                intent.getStringExtra("technology");
            }
            c935220aKr.getClass();
            C935220aKr c935220aKr2 = this.LIZ;
            int i = c935220aKr2.LJI;
            if (i == 2 || i == 4 || i == 5) {
                c935220aKr2.LJIIJJI = true;
            }
            if (C935270aKw.LIZ.getValue().booleanValue()) {
                C935220aKr c935220aKr3 = this.LIZ;
                int i2 = c935220aKr3.LJ;
                boolean z2 = c935220aKr3.LJIIJJI;
                C935260aKv.LJ = i2;
                C935260aKv.LIZLLL = z2;
                if (C935260aKv.LJFF) {
                    if (z2) {
                        C935260aKv.LIZ("charge");
                        C935260aKv.LJFF = false;
                    }
                } else if (i2 < 20 && !z2) {
                    C935260aKv.LJFF = true;
                    C935260aKv.LJI = System.currentTimeMillis();
                }
                float f = this.LIZ.LIZLLL;
                if (!C935260aKv.LJII) {
                    if (f > 39.0f) {
                        C935260aKv.LJII = true;
                        C935260aKv.LJIIIIZZ = System.currentTimeMillis();
                    }
                } else if (f < 39.0f) {
                    C935260aKv.LIZIZ("alleviate");
                }
            }
            int i3 = this.LIZ.LJI;
            if (!LivePerformancePowerHelper.LIZLLL) {
                if (i3 == 2 || i3 == 4 || i3 == 5) {
                    z = true;
                }
                LivePerformancePowerHelper.LIZLLL = z;
            }
        }
    };
    public IntentFilter LIZIZ = new IntentFilter("android.intent.action.BATTERY_CHANGED");

    public final synchronized void LIZ() {
        if (this.LIZJ) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(((C1486070ofK) TTLiveSDKContext.getHostService()).LIZIZ().context(), this.LIZ, this.LIZIZ);
            this.LIZJ = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pe.liv247", "regrec4", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
