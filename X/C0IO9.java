package X;

import Y.ARunnableS347S0100000_11;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* renamed from: X.0IO9, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0IO9 extends BroadcastReceiver {
    public final /* synthetic */ C0IO8 LIZ;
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

    public C0IO9(C0IO8 c0io8) {
        this.LIZ = c0io8;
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
        if (!TextUtils.isEmpty(intent.getAction())) {
            String action = intent.getAction();
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceive: ");
                sb.append(action);
                TTVideoEngineLog.d("HeadsetStateMonitor", StringBuilderCache.release(sb));
            }
            String action2 = intent.getAction();
            action2.getClass();
            if (!action2.equals("android.intent.action.HEADSET_PLUG")) {
                if (action2.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                    int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                    if (intExtra == 2) {
                        C0IO8.LJI(this.LIZ.LIZIZ, new ARunnableS347S0100000_11(this, 56));
                        return;
                    } else {
                        if (intExtra != 0) {
                            return;
                        }
                        C0IO8.LJI(this.LIZ.LIZIZ, new ARunnableS347S0100000_11(this, 57));
                        return;
                    }
                }
                return;
            }
            int intExtra2 = intent.getIntExtra("state", -1);
            if (intExtra2 == 1) {
                C0IO8.LJI(this.LIZ.LIZIZ, new ARunnableS347S0100000_11(this, 54));
            } else {
                if (intExtra2 != 0) {
                    return;
                }
                C0IO8.LJI(this.LIZ.LIZIZ, new ARunnableS347S0100000_11(this, 55));
            }
        }
    }
}
