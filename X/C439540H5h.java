package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.logging.Logger;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0H5h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439540H5h extends BroadcastReceiver {
    public final /* synthetic */ C1284410jQ4 LIZ;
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

    public C439540H5h(C1284410jQ4 c1284410jQ4) {
        this.LIZ = c1284410jQ4;
    }

    public final void LIZ(Intent intent) {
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
        try {
            String stringExtra = intent.getStringExtra("PROCESS_NAME");
            ApmContext.getContext();
            String strLIZ = C713202jf.LIZ();
            if (ApmContext.isDebugMode()) {
                Logger.i("apm_initializing", "BroadcastReceiver.onReceive, processName:", stringExtra, "currentProcessName:", strLIZ);
            }
            if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(strLIZ) && !stringExtra.equals(strLIZ)) {
                AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0H5i
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            this.a.LIZ.LJIIJJI();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.apm.con1.SlardarConfigFetcher$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.con1.SlardarConfigFetcher$1", "com_bytedance_apm_config_SlardarConfigFetcher$1__onReceive$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
