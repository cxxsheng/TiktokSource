package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.entity.CrashBody;
import com.bytedance.crash.runtime.assembly.ActivityDataManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0itV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264220itV {
    public static volatile C1264220itV LIZIZ;
    public final Map<CrashType, AbstractC1264270ita> LIZ = new HashMap();

    public static C1264220itV LIZIZ() {
        if (LIZIZ == null) {
            Context contextLJ = C1264990iuk.LJ();
            if (contextLJ != null) {
                LIZIZ = new C1264220itV(contextLJ);
            } else {
                throw new IllegalArgumentException("NpthBus not init");
            }
        }
        return LIZIZ;
    }

    public C1264220itV(final Context context) {
        try {
            ActivityDataManager.getInstance();
            new Object(context) { // from class: X.0ial
                {
                    C1252560iah c1252560iahLIZ = C1252580iaj.LIZ();
                    c1252560iahLIZ.LIZ(Message.obtain(c1252560iahLIZ.LIZLLL, new Runnable() { // from class: X.0GzN
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                final C1252600ial c1252600ial = this.b;
                                Context context2 = context;
                                c1252600ial.getClass();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context2, new BroadcastReceiver() { // from class: X.0GzM
                                    public AsyncContext _async_context;

                                    @Override // android.content.BroadcastReceiver
                                    public final void onReceive(Context context3, Intent intent) {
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
                                        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                            PlayerJatoHelper.onReceiverReceive();
                                        }
                                        try {
                                            if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                                                intent.getIntExtra("level", 0);
                                                intent.getIntExtra("scale", 100);
                                                getClass();
                                            }
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.cr.ru.ass2.BatteryWatcher$BatteryBroadcastReceiver", "com_bytedance_crash_runtime_assembly_BatteryWatcher$BatteryBroadcastReceiver__onReceive$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                                        }
                                    }
                                }, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.cr.ru.ass2.BatteryWatcher$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    }), 0L);
                }
            };
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.ru.ass2.CrashContextAssembly", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            C1263980it7.LIZLLL(th);
        }
    }

    public final CrashBody LIZ(CrashType crashType, CrashBody crashBody) {
        AbstractC1264270ita abstractC1264270ita;
        if (crashType != null && ((HashMap) this.LIZ).get(crashType) == null) {
            switch (C1264210itU.LIZ[crashType.ordinal()]) {
                case 1:
                    final boolean z = false;
                    abstractC1264270ita = new AbstractC1264270ita(z) { // from class: X.0itY
                    };
                    break;
                case 2:
                    final boolean z2 = true;
                    abstractC1264270ita = new AbstractC1264270ita(z2) { // from class: X.0itY
                    };
                    break;
                case 3:
                    abstractC1264270ita = new AbstractC1264270ita() { // from class: X.0itZ
                    };
                    break;
                case 4:
                    abstractC1264270ita = new AbstractC1264270ita() { // from class: X.0itW
                    };
                    break;
                case 5:
                    abstractC1264270ita = new AbstractC1264270ita() { // from class: X.0itW
                    };
                    break;
                case 6:
                    abstractC1264270ita = new AbstractC1264270ita() { // from class: X.0itW
                    };
                    break;
                case 7:
                    abstractC1264270ita = new AbstractC1264270ita() { // from class: X.0itX
                    };
                    break;
            }
            ((HashMap) this.LIZ).put(crashType, abstractC1264270ita);
            return crashBody;
        }
        return crashBody;
    }
}
