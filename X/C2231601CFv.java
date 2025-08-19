package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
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
import com.ss.android.videoshop.context.VideoContext;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1CFv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2231601CFv {
    public static volatile C2231601CFv LJFF;
    public MediaSession LIZ;
    public boolean LIZIZ;
    public Context LIZJ;
    public WeakReference<VideoContext> LIZLLL;
    public final List<C1HT0> LJ = new ArrayList();

    public final void LIZ(VideoContext videoContext) {
        this.LIZLLL = new WeakReference<>(videoContext);
        if (!this.LIZIZ && videoContext != null && videoContext.getContext() != null && videoContext.getContext().getApplicationContext() != null) {
            this.LIZJ = videoContext.getContext().getApplicationContext();
            if (this.LIZ == null) {
                try {
                    MediaSession mediaSession = new MediaSession(this.LIZJ, "Xigua.MediaSession");
                    this.LIZ = mediaSession;
                    mediaSession.setFlags(3);
                    this.LIZ.setMediaButtonReceiver(null);
                    this.LIZ.setPlaybackState(new PlaybackState.Builder().setActions(566L).build());
                    this.LIZ.setCallback(new MediaSession.Callback() { // from class: X.1HSZ
                        @Override // android.media.session.MediaSession.Callback
                        public final void onPause() {
                            LIZ();
                            Iterator it = ((ArrayList) this.LIZ.LJ).iterator();
                            while (it.hasNext()) {
                                ((C1HT0) it.next()).onPause();
                            }
                        }

                        @Override // android.media.session.MediaSession.Callback
                        public final void onPlay() {
                            LIZ();
                            Iterator it = ((ArrayList) this.LIZ.LJ).iterator();
                            while (it.hasNext()) {
                                ((C1HT0) it.next()).onPlay();
                            }
                        }

                        @Override // android.media.session.MediaSession.Callback
                        public final void onSkipToNext() {
                            Iterator it = ((ArrayList) this.LIZ.LJ).iterator();
                            while (it.hasNext()) {
                                ((C1HT0) it.next()).LIZ();
                            }
                        }

                        @Override // android.media.session.MediaSession.Callback
                        public final void onSkipToPrevious() {
                            Iterator it = ((ArrayList) this.LIZ.LJ).iterator();
                            while (it.hasNext()) {
                                ((C1HT0) it.next()).LIZIZ();
                            }
                        }

                        public final void LIZ() {
                            VideoContext videoContext2;
                            WeakReference<VideoContext> weakReference = this.LIZ.LIZLLL;
                            if (weakReference == null || (videoContext2 = weakReference.get()) == null || !videoContext2.isPlayed() || videoContext2.isReleased() || videoContext2.isVideoPatchPlaying()) {
                                return;
                            }
                            if (videoContext2.isPlaying()) {
                                videoContext2.pause();
                            } else if (videoContext2.isPaused()) {
                                videoContext2.play();
                            }
                        }

                        @Override // android.media.session.MediaSession.Callback
                        public final boolean onMediaButtonEvent(Intent intent) {
                            return super.onMediaButtonEvent(intent);
                        }
                    });
                    this.LIZ.setActive(true);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.videoshop.hea23.HeadsetHelperOpt", "startObserveInner", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            IntentFilter intentFilter = new IntentFilter("android.media.AUDIO_BECOMING_NOISY");
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.LIZJ, new BroadcastReceiver() { // from class: X.0H0N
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

                    public final void LIZ(Intent intent) {
                        WeakReference<VideoContext> weakReference;
                        VideoContext videoContext2;
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction()) && (weakReference = this.LIZ.LIZLLL) != null && (videoContext2 = weakReference.get()) != null) {
                            videoContext2.pause();
                        }
                    }
                }, intentFilter);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.videoshop.hea23.HeadsetHelperOpt", "registerBecomingNoisyReceiver", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.LIZIZ = true;
        }
    }
}
