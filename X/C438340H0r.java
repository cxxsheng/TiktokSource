package X;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H0r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438340H0r extends BroadcastReceiver {
    public final Activity LIZ;
    public final AtomicBoolean LIZIZ;
    public InterfaceC438350H0s LIZJ;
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

    public C438340H0r(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = new AtomicBoolean(false);
    }

    public final void LIZ(Intent intent) {
        String action;
        InterfaceC438350H0s interfaceC438350H0s;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        String action2 = null;
        if (intent != null) {
            action = intent.getAction();
        } else {
            action = null;
        }
        if (Intrinsics.areEqual("android.intent.action.SCREEN_ON", action)) {
            InterfaceC438350H0s interfaceC438350H0s2 = this.LIZJ;
            if (interfaceC438350H0s2 != null) {
                interfaceC438350H0s2.onScreenOn();
                return;
            }
            return;
        }
        if (intent != null) {
            action2 = intent.getAction();
        }
        if (!Intrinsics.areEqual("android.intent.action.SCREEN_OFF", action2) || (interfaceC438350H0s = this.LIZJ) == null) {
            return;
        }
        interfaceC438350H0s.onScreenOff();
    }
}
