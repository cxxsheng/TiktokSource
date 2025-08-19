package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.platform.onekey.NetworkTypeHelper;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0HEm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441930HEm extends BroadcastReceiver {
    public static C441930HEm LIZ;
    public static boolean LIZIZ;
    public AsyncContext _async_context;

    public static void LIZ(Context context) {
        if (!LIZIZ && context != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED");
            if (LIZ == null) {
                LIZ = new C441930HEm();
            }
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, LIZ, intentFilter, 0);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, LIZ, intentFilter);
                }
                LIZIZ = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.onekey.DefaultDataSubscriptionReceiver", "reg", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            C441920HEl.LIZIZ = 0;
            C441920HEl.LIZ = "";
            NetworkTypeHelper.LIZIZ = "";
            NetworkTypeHelper.LIZJ = -1;
            C804830Vaw.LIZ.remove(-1);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }
}
