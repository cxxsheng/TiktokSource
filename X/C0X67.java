package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.power.FeedAdLowPowerServiceImpl;
import com.ss.android.ugc.aweme.commercialize.power.IFeedAdLowPowerService;
import com.ss.android.ugc.aweme.dpf.scenario.IPowerBridge;
import com.ss.android.ugc.aweme.dpf.scenario.PowerBridge;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.power.powersave.PowerSavingMode;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0X67, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0X67 extends BroadcastReceiver {
    public final /* synthetic */ C20037313Lk LIZ;
    public AsyncContext _async_context;

    public C0X67(C20037313Lk c20037313Lk) {
        this.LIZ = c20037313Lk;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(final Context context, final Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            C20038213Lt.LIZ().LIZIZ(0L, new Runnable() { // from class: X.13Lj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IPowerBridge iPowerBridgeLIZJ;
                    if ("android.os.action.POWER_SAVE_MODE_CHANGED".equals(intent.getAction())) {
                        Object systemService = context.getSystemService("power");
                        if (systemService instanceof PowerManager) {
                            this.LIZ.LIZLLL = ((PowerManager) systemService).isPowerSaveMode();
                        }
                    }
                    C20037313Lk c20037313Lk = this.LIZ;
                    c20037313Lk.LIZIZ(intent);
                    PowerSavingMode.LIZ().LIZIZ();
                    C20037113Li c20037113LiLIZIZ = C20037113Li.LIZIZ();
                    int i = c20037313Lk.LIZ;
                    boolean z = c20037313Lk.LIZJ;
                    int i2 = c20037313Lk.LIZIZ;
                    c20037113LiLIZIZ.LIZJ = z;
                    c20037113LiLIZIZ.LIZIZ = i;
                    c20037113LiLIZIZ.LJFF = i2;
                    IPowerThermalTransmitter powerThermalTransmitter = ISimPlayerService.CC.get().getPowerThermalTransmitter();
                    if (powerThermalTransmitter != null) {
                        powerThermalTransmitter.LIZJ(c20037113LiLIZIZ.LIZIZ, c20037113LiLIZIZ.LJFF, c20037113LiLIZIZ.LIZJ);
                    }
                    IFeedAdLowPowerService iFeedAdLowPowerServiceLIZJ = FeedAdLowPowerServiceImpl.LIZJ();
                    if (iFeedAdLowPowerServiceLIZJ != null) {
                        iFeedAdLowPowerServiceLIZJ.LIZIZ();
                    }
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPowerBridge.class, false);
                    if (serviceFromMap != null) {
                        iPowerBridgeLIZJ = (IPowerBridge) serviceFromMap;
                    } else {
                        iPowerBridgeLIZJ = PowerBridge.LIZJ();
                    }
                    if (iPowerBridgeLIZJ != null) {
                        iPowerBridgeLIZJ.LIZIZ(c20037113LiLIZIZ.LIZIZ, c20037113LiLIZIZ.LIZJ);
                    }
                }
            });
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }
}
