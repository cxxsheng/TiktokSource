package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.android.live.performance.api.IPerfToolsService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0aKj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935140aKj {
    public static final IPerfToolsService LIZ = (IPerfToolsService) ServiceManager.getService(IPerfToolsService.class);
    public static C935140aKj LIZIZ;

    public C935140aKj() {
        new C289860BHp("audience_resolution_last_play_resolution_key", "");
        new Runnable(this) { // from class: X.0aKn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IPerfToolsService iPerfToolsService = C935140aKj.LIZ;
            }
        };
        new BroadcastReceiver() { // from class: X.0Gyr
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

            public final void LIZ(Intent intent) throws NumberFormatException {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                if ("com.bytedance.live.perftools".equals(intent.getAction())) {
                    String stringExtra = intent.getStringExtra("type");
                    String stringExtra2 = intent.getStringExtra(MiPushMessage.KEY_CONTENT);
                    if ("sr_scale".equals(stringExtra)) {
                        try {
                            Integer.parseInt(stringExtra2);
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.per20.PerfToolsHelper$2", "com_bytedance_android_livesdk_perftools_PerfToolsHelper$2__onReceive$___twin___", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        }
                        this.LIZ.getClass();
                        return;
                    }
                    if ("sr_enable".equals(stringExtra)) {
                        try {
                            Integer.parseInt(stringExtra2);
                        } catch (NumberFormatException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.per20.PerfToolsHelper$2", "com_bytedance_android_livesdk_perftools_PerfToolsHelper$2__onReceive$___twin___", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        }
                        this.LIZ.getClass();
                    }
                }
            }
        };
        new Runnable(this) { // from class: X.0aKo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IPerfToolsService iPerfToolsService = C935140aKj.LIZ;
            }
        };
    }

    public static C935140aKj LIZ() {
        if (LIZIZ == null) {
            synchronized (C935140aKj.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C935140aKj();
                }
            }
        }
        return LIZIZ;
    }
}
