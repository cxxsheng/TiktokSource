package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.appcompat.app.AppCompatDelegateImpl;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0HNJ, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0HNJ {
    public C437520Gyx LIZ;
    public final /* synthetic */ AppCompatDelegateImpl LIZIZ;

    public abstract IntentFilter LIZIZ();

    public abstract int LIZJ();

    public abstract void LIZLLL();

    public final void LIZ() {
        C437520Gyx c437520Gyx = this.LIZ;
        if (c437520Gyx != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.LIZIZ.mContext, c437520Gyx);
            } catch (IllegalArgumentException unused) {
            }
            this.LIZ = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Gyx] */
    public final void LJ() {
        LIZ();
        IntentFilter intentFilterLIZIZ = LIZIZ();
        if (intentFilterLIZIZ != null && intentFilterLIZIZ.countActions() != 0) {
            if (this.LIZ == null) {
                this.LIZ = new BroadcastReceiver() { // from class: X.0Gyx
                    public AsyncContext _async_context;

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                            LocationManagerLancet.dealWithLocationEnableChanged(intent);
                            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                PlayerJatoHelper.onReceiverReceive();
                            }
                            this.LIZ.LIZLLL();
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }
                };
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.LIZIZ.mContext, this.LIZ, intentFilterLIZIZ);
        }
    }

    public C0HNJ(AppCompatDelegateImpl appCompatDelegateImpl) {
        this.LIZIZ = appCompatDelegateImpl;
    }
}
