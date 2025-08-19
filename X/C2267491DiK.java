package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import ho.n;

/* renamed from: X.1DiK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2267491DiK implements InterfaceC2267531DiO {
    public C0IU5 LIZIZ;
    public boolean LIZ = false;
    public final C0IU4 LIZJ = new BroadcastReceiver() { // from class: X.0IU4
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
            C0IU5 c0iu5;
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            if ("miui.intent.action.MIRROR_STATE_CHANGED".equals(intent.getAction())) {
                boolean booleanExtra = intent.getBooleanExtra("connect_state", false);
                if (booleanExtra) {
                    C2267491DiK c2267491DiK = this.LIZ;
                    if (!c2267491DiK.LIZ && (c0iu5 = c2267491DiK.LIZIZ) != null) {
                        c2267491DiK.LIZ(context, c0iu5);
                    }
                }
                this.LIZ.LIZ = booleanExtra;
            }
        }
    };
    public final BinderC2267471DiI LIZLLL = new BinderC2267471DiI(this);

    @Override // X.InterfaceC2267531DiO
    public final int LIZIZ(Context context, n.b bVar, Bundle bundle) {
        bundle.putString("relay_package_name", context.getPackageName());
        bundle.putInt("relay_data_type", n.LIZ(bVar));
        bundle.putInt("relay_app_pid", Process.myPid());
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("bundle", bundle);
        try {
            C0HP2.LIZ(context.getContentResolver(), "showRelayData", bundle2);
            return 0;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return -1;
        }
    }

    @Override // X.InterfaceC2267531DiO
    public final int LIZJ(Context context, n.b bVar, Bundle bundle) {
        if (this.LIZIZ == null) {
            return -1;
        }
        bundle.putString("relay_package_name", context.getPackageName());
        bundle.putInt("relay_data_type", n.LIZ(bVar));
        bundle.putInt("relay_app_pid", Process.myPid());
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("bundle", bundle);
        try {
            C0HP2.LIZ(context.getContentResolver(), "syncRelayData", bundle2);
            return 0;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return -1;
        }
    }

    @Override // X.InterfaceC2267531DiO
    public final int a(Context context) {
        n.b bVar = n.b.APP_INTENT;
        Bundle bundle = new Bundle();
        bundle.putString("relay_package_name", context.getPackageName());
        bundle.putInt("relay_data_type", n.LIZ(bVar));
        bundle.putInt("relay_app_pid", Process.myPid());
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("bundle", bundle);
        try {
            C0HP2.LIZ(context.getContentResolver(), "cancelRelayData", bundle2);
            return 0;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return -1;
        }
    }

    @Override // X.InterfaceC2267531DiO
    /* renamed from: a */
    public final void mo28a(Context context) {
        this.LIZIZ = null;
        try {
            Bundle bundle = new Bundle();
            BinderC2267471DiI binderC2267471DiI = this.LIZLLL;
            binderC2267471DiI.getClass();
            bundle.putBinder("relayCallback", binderC2267471DiI);
            C0HP2.LIZ(context.getContentResolver(), "unRegisterRelayCallback", bundle);
        } catch (Exception e) {
            e.toString();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, this.LIZJ);
    }

    @Override // X.InterfaceC2267531DiO
    public final void LIZ(Context context, C0IU5 c0iu5) {
        this.LIZIZ = c0iu5;
        try {
            Bundle bundle = new Bundle();
            BinderC2267471DiI binderC2267471DiI = this.LIZLLL;
            binderC2267471DiI.getClass();
            bundle.putBinder("relayCallback", binderC2267471DiI);
            C0HP2.LIZ(context.getContentResolver(), "registerRelayCallback", bundle);
        } catch (Exception e) {
            e.toString();
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("miui.intent.action.MIRROR_STATE_CHANGED");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, this.LIZJ, intentFilter, "android.permission.INJECT_EVENTS", null);
    }
}
