package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.player.dasp.system.SystemVolumeHelper;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Lazy;

/* renamed from: X.0Gzk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438010Gzk extends C138D {
    public boolean LIZIZ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Gzh] */
    @Override // X.C138D
    public final void LIZIZ() {
        Lazy lazy = SystemVolumeHelper.LIZ;
        InterfaceC437990Gzi interfaceC437990Gzi = new InterfaceC437990Gzi() { // from class: X.0Gzl
            @Override // X.InterfaceC437990Gzi
            public final void LIZ(int i) {
                boolean z;
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                C438010Gzk c438010Gzk = this.LIZ;
                if (c438010Gzk.LIZIZ != z) {
                    c438010Gzk.LIZIZ = z;
                    C138D.LIZ("mute", "bool", String.valueOf(z));
                }
            }
        };
        if (!SystemVolumeHelper.LJFF) {
            SystemVolumeHelper.LIZLLL = interfaceC437990Gzi;
            SystemVolumeHelper.LJ = new BroadcastReceiver() { // from class: X.0Gzh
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

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                public static void LIZ(Intent intent) {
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
                    String action = intent.getAction();
                    if (action == null) {
                        return;
                    }
                    switch (action.hashCode()) {
                        case -1940635523:
                            if (action.equals("android.media.VOLUME_CHANGED_ACTION")) {
                                if (intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3 || intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE_ALIAS", -1) == 3) {
                                    SystemVolumeHelper.LIZ();
                                    break;
                                }
                            }
                            break;
                        case -1676458352:
                            if (action.equals("android.intent.action.HEADSET_PLUG")) {
                                SystemVolumeHelper.LIZ();
                                break;
                            }
                            break;
                        case -549244379:
                            if (action.equals("android.media.AUDIO_BECOMING_NOISY")) {
                                SystemVolumeHelper.LIZ();
                                break;
                            }
                            break;
                        case 1123270207:
                            if (action.equals("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED")) {
                                SystemVolumeHelper.LIZ();
                                break;
                            }
                            break;
                    }
                }
            };
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            C437980Gzh c437980Gzh = SystemVolumeHelper.LJ;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
            intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
            intentFilter.addAction("android.intent.action.HEADSET_PLUG");
            intentFilter.addAction("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(applicationContext, c437980Gzh, intentFilter);
            SystemVolumeHelper.LJFF = true;
            SystemVolumeHelper.LIZ();
        }
    }
}
