package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.alliance.services.impl.InstrumentationServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

/* renamed from: X.0HAi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C440850HAi extends BroadcastReceiver {
    public final /* synthetic */ InstrumentationServiceImpl LIZ;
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

    public C440850HAi(InstrumentationServiceImpl instrumentationServiceImpl) {
        this.LIZ = instrumentationServiceImpl;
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
        String action = intent.getAction();
        String stringExtra = intent.getStringExtra(MiPushCommandMessage.KEY_REASON);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceive:");
        sb.append(action);
        sb.append(" reason:");
        sb.append(stringExtra);
        C0HTH.LIZ("InstrumentationServiceImpl", StringBuilderCache.release(sb));
        if (TextUtils.equals(action, "android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
            if (TextUtils.equals(stringExtra, "recentapps") || TextUtils.equals(stringExtra, "fs_gesture")) {
                C0HTH.LIZ("InstrumentationServiceImpl", "update app status for multi task action");
                C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HXs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InstrumentationServiceImpl instrumentationServiceImpl = this.a.LIZ;
                        instrumentationServiceImpl.mAppAliveInfoModel.LJJ(instrumentationServiceImpl.mMainProcessPid, false);
                        ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZJ(this.a.LIZ.mContext).LLLLZLL(this.a.LIZ.mAppAliveInfoModel);
                    }
                });
            }
        }
    }
}
