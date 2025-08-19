package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13MA, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13MA {
    public final synchronized C13KI LIZ() {
        C13KI c13ki;
        if (C13KI.LIZLLL == null) {
            final C13KI c13ki2 = new C13KI();
            C13KI.LIZLLL = c13ki2;
            if (GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(C20059413Tx.LIZ, new BroadcastReceiver() { // from class: X.0GzT
                public AsyncContext _async_context;

                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZ(context, intent);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                public final void LIZ(Context context, Intent intent) {
                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                    LocationManagerLancet.dealWithLocationEnableChanged(intent);
                    if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(intent, "intent");
                    C13KI c13ki3 = c13ki2;
                    c13ki3.getClass();
                    c13ki3.LIZ = intent.getIntExtra("level", -1) / intent.getIntExtra("scale", -1);
                }
            }, new IntentFilter("android.intent.action.BATTERY_CHANGED")) != null) {
                c13ki2.LIZ = r3.getIntExtra("level", -1) / r3.getIntExtra("scale", -1);
            }
            C20091713ce.LJIJI.LJFF.LIZIZ(new InterfaceC791210Uu4() { // from class: X.13Ke
                @Override // X.InterfaceC791210Uu4
                public final void accept(Object obj) {
                    c13ki2.LIZIZ++;
                    c13ki2.getClass();
                }
            });
        }
        c13ki = C13KI.LIZLLL;
        if (c13ki == null) {
            Intrinsics.throwUninitializedPropertyAccessException("instance");
            c13ki = null;
        }
        return c13ki;
    }
}
