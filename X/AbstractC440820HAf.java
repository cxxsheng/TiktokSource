package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0HAf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC440820HAf extends BroadcastReceiver implements InterfaceC440810HAe {
    public final String TAG = "AbsSystemStatusMonitor";
    public AsyncContext _async_context;
    public Context mContext;
    public boolean mHasMonitorScreenStatus;

    public void com_bytedance_push_client_intelligence_AbsSystemStatusMonitor_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_bytedance_push_client_intelligence_AbsSystemStatusMonitor_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    public abstract void onNotificationBarPull();

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_bytedance_push_client_intelligence_AbsSystemStatusMonitor_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public abstract void onUserPresent();

    public void startMonitorNotificationBarPull() {
        C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
        if (c0hz3.LJIJ == null) {
            synchronized (c0hz3) {
                if (c0hz3.LJIJ == null) {
                    c0hz3.LJIJ = new C440790HAc();
                }
            }
        }
        c0hz3.LJIJ.LIZ(this);
    }

    public void startMonitorScreenOn() {
        if (this.mHasMonitorScreenStatus) {
            return;
        }
        this.mHasMonitorScreenStatus = true;
        IntentFilter intentFilter = new IntentFilter("android.intent.action.USER_PRESENT");
        C0HZA.LIZIZ("AbsSystemStatusMonitor", "register as : android.intent.action.USER_PRESENT");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.mContext, this, intentFilter);
    }

    public void startMonitorSystemBroadCastForUnDoze() {
        if (ToolUtils.LJJIFFI(this.mContext)) {
            C0HZA.LIZIZ("AbsSystemStatusMonitor", "register system action for un doze");
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            PushCommonSupport.getInstance().getIPushCommonConfiguration().registerReceiver(this.mContext, this, intentFilter);
            startMonitorScreenOn();
        }
    }

    public AbstractC440820HAf(Context context) {
        this.mContext = context;
    }

    @Override // X.InterfaceC440810HAe
    public void onReceiveFromPushSystemBroadcastService(Intent intent) {
        if (TextUtils.equals(intent.getAction(), "com.android.systemui.fsgesture")) {
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HAh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.onNotificationBarPull();
                }
            });
        }
    }

    public void com_bytedance_push_client_intelligence_AbsSystemStatusMonitor__onReceive$___twin___(Context context, Intent intent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceive:");
        sb.append(intent.getAction());
        C0HZA.LIZIZ("AbsSystemStatusMonitor", StringBuilderCache.release(sb));
        if (TextUtils.equals(intent.getAction(), "android.intent.action.USER_PRESENT")) {
            C0HZA.LIZIZ("AbsSystemStatusMonitor", "on user present");
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HAg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.onUserPresent();
                }
            });
        }
    }

    public static void com_bytedance_push_client_intelligence_AbsSystemStatusMonitor_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AbstractC440820HAf abstractC440820HAf, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        abstractC440820HAf.com_bytedance_push_client_intelligence_AbsSystemStatusMonitor__onReceive$___twin___(context, intent);
    }
}
