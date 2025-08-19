package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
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

/* renamed from: X.0Gup, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C434960Gup {
    public static AudioManager LIZ = null;
    public static int LIZIZ = -1;
    public static int LIZJ = -1;
    public static boolean LIZLLL;
    public static C437420Gyn LJ;

    public static boolean LIZ(Context context) {
        if (LIZ == null) {
            try {
                LIZ = (AudioManager) context.getSystemService("audio");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.ut.aud20", "issernu", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (LIZ == null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0Gyn] */
    public static void LIZIZ(Context context) {
        if (!LIZLLL) {
            try {
                if (LIZ(context)) {
                    return;
                }
                final AudioManager audioManager = LIZ;
                LJ = new BroadcastReceiver(audioManager) { // from class: X.0Gyn
                    public final WeakReference<AudioManager> LIZ;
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

                    {
                        this.LIZ = new WeakReference<>(audioManager);
                    }

                    public final void LIZ(Intent intent) {
                        int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                        try {
                            if ("android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction()) && intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3 && this.LIZ.get() != null && (iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(this.LIZ.get(), 3)) >= 0) {
                                C434960Gup.LIZJ = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.ut.aud74", "com_ss_videoarch_liveplayer_utils_AudioUtils$OnVolumeChangeListener__onReceive$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                            C434960Gup.LIZJ = -1;
                        }
                    }
                };
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, LJ, intentFilter);
                LIZLLL = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.ut.aud20", "registerVolumeChangedListener", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
