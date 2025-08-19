package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0Gzf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437960Gzf {
    public static volatile C437950Gze LIZIZ;
    public static volatile C437960Gzf LIZJ;
    public static volatile NetworkUtils.NetworkType LIZLLL = NetworkUtils.NetworkType.MOBILE;
    public static final AtomicInteger LJ = new AtomicInteger(0);
    public final Context LIZ;

    public static C437960Gzf LIZ(Context context) {
        if (LIZJ == null) {
            synchronized (C437960Gzf.class) {
                if (LIZJ == null) {
                    LIZJ = new C437960Gzf(context);
                }
            }
        }
        return LIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Gze] */
    public C437960Gzf(Context context) {
        this.LIZ = context;
        C0I9Q.LIZ("NetworkStatusProvider init monitor...");
        LIZLLL = NetworkUtils.getNetworkType(context);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        LIZIZ = new BroadcastReceiver() { // from class: X.0Gze
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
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
                C437960Gzf.LIZLLL = NetworkUtils.getNetworkType(this.LIZ.LIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("NetworkStatusProvider init broadcast receive that network type is ");
                sb.append(C437960Gzf.LIZLLL.name());
                C0I9Q.LIZ(StringBuilderCache.release(sb));
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, LIZIZ, intentFilter);
    }
}
