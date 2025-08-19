package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import org.json.JSONObject;

/* renamed from: X.0g3p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155300g3p {
    public long LIZ;
    public volatile boolean LIZIZ;
    public volatile long LIZJ;
    public volatile long LIZLLL;

    public C1155300g3p() {
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: X.0H0a
            public long LIZ;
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
                if (C433810Gsy.LIZ(context)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - this.LIZ >= 1000) {
                        this.LIZ = jCurrentTimeMillis;
                        this.LIZIZ.LIZ("networkChange");
                    }
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(LuckyCatConfigManager.getInstance().getAppContext(), broadcastReceiver, intentFilter);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0g3q] */
    public final void LIZ(final String str) {
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        RunnableC436420GxB.LIZ(new RunnableC1155290g3o(str, new InterfaceC1155220g3h() { // from class: X.0g3q
            @Override // X.InterfaceC1155220g3h
            public final void onSuccess(JSONObject jSONObject) {
                long jElapsedRealtime;
                long jElapsedRealtime2;
                this.LIZIZ.LIZIZ = false;
                this.LIZIZ.LIZJ = jSONObject.optLong("cur_time") * 1000;
                if (this.LIZIZ.LIZJ == 0) {
                    this.LIZIZ.LIZJ = System.currentTimeMillis();
                }
                this.LIZIZ.LIZLLL = SystemClock.elapsedRealtime();
                LuckyCatConfigManager.getInstance().updateRedDot(str, jSONObject);
                long jOptLong = jSONObject.optLong("next_time") * 1000;
                if (jOptLong > 0) {
                    final C1155300g3p c1155300g3p = this.LIZIZ;
                    if (c1155300g3p.LIZJ <= 0) {
                        jElapsedRealtime = System.currentTimeMillis();
                    } else {
                        jElapsedRealtime = c1155300g3p.LIZJ + (SystemClock.elapsedRealtime() - c1155300g3p.LIZLLL);
                    }
                    if (jElapsedRealtime > 0) {
                        if (c1155300g3p.LIZJ <= 0) {
                            jElapsedRealtime2 = System.currentTimeMillis();
                        } else {
                            jElapsedRealtime2 = c1155300g3p.LIZJ + (SystemClock.elapsedRealtime() - c1155300g3p.LIZLLL);
                        }
                        long j = jOptLong - jElapsedRealtime2;
                        if (j > 0) {
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "RedDotManager_tryCountDownNextRefreshTime");
                            transmitHandler.postDelayed(new Runnable() { // from class: X.0g3w
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c1155300g3p.LIZ("countDown");
                                }
                            }, j);
                        }
                    }
                }
            }

            @Override // X.InterfaceC1155220g3h
            public final void onFailed(int i, String str2) {
                this.LIZIZ.LIZIZ = false;
                LuckyCatConfigManager.getInstance().onUpdateRedDotFailed(str, i, str2);
            }
        }));
    }
}
