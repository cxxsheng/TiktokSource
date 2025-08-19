package X;

import android.content.Context;
import android.content.Intent;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.videoshop.context.VideoContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1CFw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2231611CFw {
    public MediaSession LIZ;
    public final Context LIZIZ;
    public final VideoContext LIZJ;
    public boolean LIZLLL;
    public C0H0O LJ;
    public final List<C1HT0> LJFF = new ArrayList();

    public final void LIZ() {
        if (this.LIZ != null) {
            return;
        }
        try {
            MediaSession mediaSession = new MediaSession(this.LIZIZ, "Xigua.MediaSession");
            this.LIZ = mediaSession;
            mediaSession.setFlags(3);
            this.LIZ.setMediaButtonReceiver(null);
            this.LIZ.setPlaybackState(new PlaybackState.Builder().setActions(566L).build());
            MediaSession mediaSession2 = this.LIZ;
            final VideoContext videoContext = this.LIZJ;
            mediaSession2.setCallback(new MediaSession.Callback(videoContext) { // from class: X.1HSa
                public final VideoContext LIZ;

                @Override // android.media.session.MediaSession.Callback
                public final void onPause() {
                    LIZ();
                    Iterator it = ((ArrayList) this.LIZIZ.LJFF).iterator();
                    while (it.hasNext()) {
                        ((C1HT0) it.next()).onPause();
                    }
                }

                @Override // android.media.session.MediaSession.Callback
                public final void onPlay() {
                    LIZ();
                    Iterator it = ((ArrayList) this.LIZIZ.LJFF).iterator();
                    while (it.hasNext()) {
                        ((C1HT0) it.next()).onPlay();
                    }
                }

                @Override // android.media.session.MediaSession.Callback
                public final void onSkipToNext() {
                    Iterator it = ((ArrayList) this.LIZIZ.LJFF).iterator();
                    while (it.hasNext()) {
                        ((C1HT0) it.next()).LIZ();
                    }
                }

                @Override // android.media.session.MediaSession.Callback
                public final void onSkipToPrevious() {
                    Iterator it = ((ArrayList) this.LIZIZ.LJFF).iterator();
                    while (it.hasNext()) {
                        ((C1HT0) it.next()).LIZIZ();
                    }
                }

                public final void LIZ() {
                    if (!this.LIZ.isPlayed() || this.LIZ.isReleased() || this.LIZ.isVideoPatchPlaying()) {
                        return;
                    }
                    if (this.LIZ.isPlaying()) {
                        this.LIZ.pause();
                    } else if (this.LIZ.isPaused()) {
                        this.LIZ.play();
                    }
                }

                @Override // android.media.session.MediaSession.Callback
                public final boolean onMediaButtonEvent(Intent intent) {
                    return super.onMediaButtonEvent(intent);
                }

                {
                    this.LIZ = videoContext;
                }
            });
            this.LIZ.setActive(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.videoshop.hea23.HeadsetHelper", "startObserveInner", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C2231611CFw(Context context, VideoContext videoContext) {
        this.LIZIZ = context;
        this.LIZJ = videoContext;
    }
}
