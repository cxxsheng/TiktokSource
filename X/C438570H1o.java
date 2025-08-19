package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.0H1o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438570H1o extends BroadcastReceiver {
    public static volatile C438570H1o LIZJ;
    public String LIZ = "";
    public final Set<InterfaceC438580H1p> LIZIZ = new HashSet();
    public AsyncContext _async_context;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZIZ(intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public static C438570H1o LIZJ() {
        if (LIZJ == null) {
            synchronized (C438570H1o.class) {
                if (LIZJ == null) {
                    LIZJ = new C438570H1o();
                }
            }
        }
        return LIZJ;
    }

    public final void LIZLLL() throws Exception {
        C0HZA.LJI("NetWorkStatusMonitorHelper", "[register]");
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) C0HAY.LIZ.getSystemService("connectivity"));
        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null) {
            this.LIZ = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getTypeName();
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(C0HAY.LIZ, this, intentFilter);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[register]finished register,mLastNetWorkStatus:");
        sb.append(this.LIZ);
        C0HZA.LJI("NetWorkStatusMonitorHelper", StringBuilderCache.release(sb));
    }

    public final void LIZ(C439570H5k c439570H5k) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[addNetworkStatusListener]listener:");
        sb.append(c439570H5k);
        C0HZA.LJI("NetWorkStatusMonitorHelper", StringBuilderCache.release(sb));
        synchronized (this.LIZIZ) {
            if (((HashSet) this.LIZIZ).size() == 0) {
                C0HZA.LJI("NetWorkStatusMonitorHelper", "[addNetworkStatusListener]register BroadcastReceiver");
                LIZLLL();
            }
            ((HashSet) this.LIZIZ).add(c439570H5k);
        }
    }

    public final void LIZIZ(Intent intent) {
        NetworkInfo networkInfo;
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
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onReceive]action:");
        sb.append(action);
        C0HZA.LIZIZ("NetWorkStatusMonitorHelper", StringBuilderCache.release(sb));
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action) && (networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo")) != null) {
            if (networkInfo.isConnected()) {
                if (!TextUtils.equals(networkInfo.getTypeName(), this.LIZ)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[onReceive]network status chang to ");
                    sb2.append(networkInfo.getTypeName());
                    C0HZA.LJI("NetWorkStatusMonitorHelper", StringBuilderCache.release(sb2));
                    synchronized (this.LIZIZ) {
                        Iterator it = ((HashSet) this.LIZIZ).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC438580H1p) it.next()).LIZ(this.LIZ, networkInfo.getTypeName());
                        }
                    }
                    this.LIZ = networkInfo.getTypeName();
                    return;
                }
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[onReceive]find network disconnect:");
            sb3.append(this.LIZ);
            C0HZA.LJI("NetWorkStatusMonitorHelper", StringBuilderCache.release(sb3));
            this.LIZ = "";
        }
    }
}
