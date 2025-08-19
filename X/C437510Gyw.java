package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0Gyw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437510Gyw {
    public static long LIZ = -1;
    public static boolean LIZIZ;
    public static final C437500Gyv LIZJ = new BroadcastReceiver() { // from class: X.0Gyv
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
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            if (!isInitialStickyBroadcast() && "android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                C437510Gyw.LIZ = System.currentTimeMillis();
            }
        }
    };

    public static boolean LIZIZ(Context context) {
        NetworkInfo networkInfoLIZ = LIZ(context);
        if (networkInfoLIZ != null && networkInfoLIZ.isConnected()) {
            return true;
        }
        return false;
    }

    public static NetworkInfo LIZ(Context context) {
        if (context == null) {
            return null;
        }
        try {
            if (!LIZIZ) {
                C437500Gyv c437500Gyv = LIZJ;
                synchronized (c437500Gyv) {
                    if (!LIZIZ) {
                        LIZIZ = true;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context.getApplicationContext(), c437500Gyv, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    }
                }
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.ne.NetUtils", "gneti", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LIZJ(Context context) {
        try {
            C437500Gyv c437500Gyv = LIZJ;
            synchronized (c437500Gyv) {
                if (LIZIZ && context != null) {
                    LIZIZ = false;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context.getApplicationContext(), c437500Gyv);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ne.NetUtils", "rel", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
