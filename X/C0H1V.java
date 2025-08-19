package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Locale;

/* renamed from: X.0H1V, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H1V extends BroadcastReceiver {
    public static boolean LIZ = false;
    public static ArrayList<C0H1W> LIZIZ = new ArrayList<>();
    public static C0H1V LIZJ;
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

    public static BroadcastReceiver LIZIZ() {
        if (LIZJ == null) {
            synchronized (C0H1V.class) {
                if (LIZJ == null) {
                    LIZJ = new C0H1V();
                }
            }
        }
        return LIZJ;
    }

    public static void LJ(C0H1W c0h1w) {
        ArrayList<C0H1W> arrayList = LIZIZ;
        if (arrayList != null && arrayList.contains(c0h1w)) {
            LIZIZ.remove(c0h1w);
        }
    }

    public static void LIZLLL(C0H1W c0h1w) {
        if (LIZIZ == null) {
            LIZIZ = new ArrayList<>();
        }
        if (!LIZIZ.contains(c0h1w)) {
            LIZIZ.add(c0h1w);
        }
    }

    public static void LJFF(FragmentActivity fragmentActivity) {
        if (LIZJ != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(fragmentActivity.getApplicationContext(), LIZJ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ne.net49", "unregnetsta1rec4", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZJ(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.ss.ugc.aweme.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        if (Build.VERSION.SDK_INT >= 34) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context.getApplicationContext(), LIZIZ(), intentFilter, 4);
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (LIZJ == null) {
            synchronized (C0H1V.class) {
                if (LIZJ == null) {
                    LIZJ = new C0H1V();
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(applicationContext, LIZJ, intentFilter);
    }

    public final void LIZ(Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        LIZJ = this;
        if (intent.getAction().equalsIgnoreCase("android.net.conn.CONNECTIVITY_CHANGE") || intent.getAction().equalsIgnoreCase("com.ss.ugc.aweme.CONNECTIVITY_CHANGE")) {
            if (!NetUtils.LIZJ(context)) {
                LIZ = false;
            } else {
                LIZ = true;
                NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && NetUtils.LIZ(networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo) != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() == 0) {
                    NetUtils.LIZ(networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo).toLowerCase(Locale.getDefault()).equals("cmnet");
                }
            }
            if (!LIZIZ.isEmpty()) {
                int size = LIZIZ.size();
                for (int i = 0; i < size; i++) {
                    C0H1W c0h1w = LIZIZ.get(i);
                    if (c0h1w != null) {
                        if (LIZ) {
                            c0h1w.LIZIZ();
                        } else {
                            c0h1w.LIZ();
                        }
                    }
                }
            }
        }
    }
}
