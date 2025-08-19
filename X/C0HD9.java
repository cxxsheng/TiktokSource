package X;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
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
import java.lang.ref.WeakReference;

/* renamed from: X.0HD9, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HD9 extends BroadcastReceiver {
    public final Context LIZ;
    public final KeyguardManager LIZIZ;
    public final PowerManager LIZJ;
    public final WeakReference<C0HDA> LIZLLL;
    public boolean LJ;
    public boolean LJFF;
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

    public final boolean LIZIZ() {
        try {
            KeyguardManager keyguardManager = this.LIZIZ;
            if (keyguardManager != null) {
                if (keyguardManager.isKeyguardLocked()) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.videoshop.kits.autopause.VideoScreenStateController", "isKeyguardPresent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return true;
        }
    }

    public final void LIZJ() {
        try {
            if (!this.LJFF) {
                this.LJFF = true;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                intentFilter.addAction("android.intent.action.USER_PRESENT");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.LIZ, this, intentFilter);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.videoshop.kits.autopause.VideoScreenStateController", "registerScreenStateReceiver", "java/lang/Exception", ProfileManager.VERSION);
            this.LJFF = false;
        }
    }

    public final void LIZ(Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        C0HDA c0hda = this.LIZLLL.get();
        if (c0hda != null) {
            String action = intent.getAction();
            if ("android.intent.action.SCREEN_OFF".equals(action)) {
                this.LJ = false;
                c0hda.onScreenOff();
                return;
            }
            if ("android.intent.action.SCREEN_ON".equals(action)) {
                c0hda.onScreenOn();
                if (this.LJ || LIZIZ()) {
                    return;
                }
                this.LJ = true;
                c0hda.onScreenUserPresent(true);
                return;
            }
            if (!"android.intent.action.USER_PRESENT".equals(action) || this.LJ) {
                return;
            }
            this.LJ = true;
            c0hda.onScreenUserPresent(false);
        }
    }

    public C0HD9(Context context, C0HDA c0hda) {
        this.LIZ = context.getApplicationContext();
        this.LIZJ = (PowerManager) context.getSystemService("power");
        this.LIZIZ = (KeyguardManager) context.getSystemService("keyguard");
        this.LIZLLL = new WeakReference<>(c0hda);
        LIZJ();
    }
}
