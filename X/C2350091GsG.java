package X;

import Y.ARunnableS387S0100000_51;
import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.ErrorCode;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoModel;
import java.io.FileDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1GsG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2350091GsG implements InterfaceC2349961Gs3 {
    public static final String LJIILJJIL = C2350091GsG.class.getSimpleName();
    public final Context LIZ;
    public final InterfaceC2350101GsH LIZIZ;
    public MediaPlayer LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public long LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public PlaybackState LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public final TransmitHandler LJIILIIL;

    @Override // X.InterfaceC2349961Gs3
    public final long LIZJ() {
        return 0L;
    }

    @Override // X.InterfaceC2349961Gs3
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC2349961Gs3
    public final int LJFF() {
        return 0;
    }

    @Override // X.InterfaceC2349961Gs3
    public final PlaybackState getPlaybackState() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC2349961Gs3
    public final void release() {
        C2349701Grd.LIZ.LIZJ(LJIILJJIL, " ---> release()");
        LJIIIIZZ();
    }

    public final void LJI() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setAudioStreamType(3);
        mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: X.1GsI
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer2) {
                C2350091GsG this$0 = this.a;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                C2349701Grd.LIZ.LIZJ(C2350091GsG.LJIILJJIL, "---> onPrepared()");
                this$0.LIZLLL = true;
                this$0.LIZIZ.LJIILJJIL(this$0);
                if (this$0.LJ) {
                    this$0.LJIIIZ();
                }
            }
        });
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: X.1GsJ
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer2) {
                C2350091GsG this$0 = this.a;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.LJII();
                PlaybackState playbackState = PlaybackState.PLAYBACK_STATE_STOPPED;
                this$0.LJIIJ = playbackState;
                this$0.LIZIZ.LJIIJ(this$0, playbackState);
                this$0.LIZIZ.LJII(this$0);
            }
        });
        mediaPlayer.setLooping(false);
        this.LIZJ = mediaPlayer;
    }

    public final void LJII() {
        C2349701Grd.LIZ.LIZJ(LJIILJJIL, " ---> resetFlags()");
        this.LJIIIZ = true;
        this.LJ = false;
        this.LJI = false;
        this.LJII = false;
        this.LJIIIIZZ = false;
        LJIIJ(false);
    }

    public final void LJIIIIZZ() {
        MediaPlayer mediaPlayer = this.LIZJ;
        if (mediaPlayer != null) {
            LJII();
            mediaPlayer.setOnCompletionListener(null);
            mediaPlayer.setOnPreparedListener(null);
            mediaPlayer.setOnSeekCompleteListener(null);
            mediaPlayer.reset();
            mediaPlayer.release();
        }
        this.LIZJ = null;
    }

    @Override // X.InterfaceC2349961Gs3
    public final long getCurrentPlaybackTime() {
        MediaPlayer mediaPlayer;
        long currentPosition = 0;
        try {
            if (this.LIZLLL && (mediaPlayer = this.LIZJ) != null) {
                currentPosition = mediaPlayer.getCurrentPosition();
                return currentPosition;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.def3.pl.eng.im.pl.eng.med10", "gcupla11ti", "java/lang/Throwable", ProfileManager.VERSION);
            LJIIIIZZ();
        }
        return currentPosition;
    }

    public final void LJIIJJI() {
        long currentPlaybackTime = getCurrentPlaybackTime();
        if (currentPlaybackTime != this.LJIIJJI) {
            this.LIZIZ.LJFF(this, currentPlaybackTime);
            if (Math.abs(currentPlaybackTime - this.LJIIL) >= 500) {
                this.LIZIZ.LJIIJJI(this, currentPlaybackTime);
                this.LJIIL = currentPlaybackTime;
            }
            this.LJIIJJI = currentPlaybackTime;
        }
        this.LJIILIIL.postAtTime(new ARunnableS387S0100000_51(this, 7), this, SystemClock.uptimeMillis() + 50);
    }

    @Override // X.InterfaceC2349961Gs3
    public final long getDuration() {
        MediaPlayer mediaPlayer;
        try {
            if (this.LIZLLL && (mediaPlayer = this.LIZJ) != null) {
                return mediaPlayer.getDuration();
            }
            return 0L;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.def3.pl.eng.im.pl.eng.med10", "gdu", "java/lang/Throwable", ProfileManager.VERSION);
            C2349701Grd.LIZ.LIZIZ(LJIILJJIL, th.getMessage());
            LJIIIIZZ();
            return 0L;
        }
    }

    @Override // X.InterfaceC2349961Gs3
    public final void resume() {
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str = LJIILJJIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ---> resume(), mIsPaused: ");
        sb.append(this.LJII);
        c2349701Grd.LIZJ(str, StringBuilderCache.release(sb));
        if (this.LJII) {
            LJIIIZ();
        }
    }

    public final void LJIIIZ() {
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str = LJIILJJIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ---> start(), startPlayTime: ");
        sb.append(this.LJFF);
        sb.append(",   mIsStart: ");
        sb.append(this.LJI);
        sb.append(",   mIsPendingStart: ");
        sb.append(this.LJ);
        sb.append(",   mIsPrepared: ");
        sb.append(this.LIZLLL);
        c2349701Grd.LIZJ(str, StringBuilderCache.release(sb));
        long j = this.LJFF;
        if (j > 0) {
            LJ(j, null);
            this.LJFF = 0L;
        }
        try {
            MediaPlayer mediaPlayer = this.LIZJ;
            if (mediaPlayer != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer);
            }
            this.LJI = true;
            this.LJ = false;
            this.LJII = false;
            this.LJIIIZ = false;
            PlaybackState playbackState = PlaybackState.PLAYBACK_STATE_PLAYING;
            this.LJIIJ = playbackState;
            this.LIZIZ.LJIIJ(this, playbackState);
            LJIIJ(true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.def3.pl.eng.im.pl.eng.med10", "st", "java/lang/Throwable", ProfileManager.VERSION);
            C2349701Grd.LIZ.LIZIZ(str, th.getMessage());
            this.LIZIZ.LJ(ErrorCode.INVALIDATE_PLAYER_MODEL);
        }
    }

    @Override // X.InterfaceC2349961Gs3
    public final void pause() {
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str = LJIILJJIL;
        c2349701Grd.LIZJ(str, " ---> pause(), mIsStarted: " + this.LJI);
        if (this.LJI) {
            try {
                MediaPlayer mediaPlayer = this.LIZJ;
                if (mediaPlayer != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(mediaPlayer);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.xe.def3.pl.eng.im.pl.eng.med10", "pau", "java/lang/Throwable", ProfileManager.VERSION);
                C2349701Grd.LIZ.LIZIZ(str, th.getMessage());
                LJIIIIZZ();
            }
            this.LJII = true;
            this.LJI = false;
            this.LJ = false;
            this.LJIIIZ = false;
            PlaybackState playbackState = PlaybackState.PLAYBACK_STATE_PAUSED;
            this.LJIIJ = playbackState;
            this.LIZIZ.LJIIJ(this, playbackState);
            LJIIJ(false);
        }
    }

    @Override // X.InterfaceC2349961Gs3
    public final void stop() {
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str = LJIILJJIL;
        c2349701Grd.LIZJ(str, " ---> stop(), mIsStopped: " + this.LJIIIZ);
        if (this.LJIIIZ) {
            return;
        }
        try {
            MediaPlayer mediaPlayer = this.LIZJ;
            if (mediaPlayer != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(mediaPlayer);
            }
            PlaybackState playbackState = PlaybackState.PLAYBACK_STATE_STOPPED;
            this.LJIIJ = playbackState;
            this.LIZIZ.LJIIJ(this, playbackState);
            LJII();
            MediaPlayer mediaPlayer2 = this.LIZJ;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setOnSeekCompleteListener(null);
            }
            MediaPlayer mediaPlayer3 = this.LIZJ;
            if (mediaPlayer3 != null) {
                mediaPlayer3.seekTo(0);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.def3.pl.eng.im.pl.eng.med10", "sto", "java/lang/Throwable", ProfileManager.VERSION);
            C2349701Grd.LIZ.LIZIZ(str, th.getMessage());
            LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC2349961Gs3
    public final void setLocalURL(String str) {
        setDirectURL(str);
    }

    public final void LJIIJ(boolean z) {
        if (z) {
            this.LJIILIIL.postAtTime(new ARunnableS387S0100000_51(this, 6), this, SystemClock.uptimeMillis() + 50);
        } else {
            QmiHandler.removeCallbacksAndMessages2(this.LJIILIIL, this);
        }
    }

    @Override // X.InterfaceC2349961Gs3
    public final void LIZ(long j) {
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str = LJIILJJIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ---> play(), startPlayTime: ");
        sb.append(j);
        sb.append(",   mIsStart: ");
        sb.append(this.LJI);
        sb.append(",   mIsPendingStart: ");
        sb.append(this.LJ);
        sb.append(",   mIsPrepared: ");
        sb.append(this.LIZLLL);
        c2349701Grd.LIZJ(str, StringBuilderCache.release(sb));
        if (!this.LJI && !this.LJ) {
            this.LJFF = j;
            if (this.LIZLLL) {
                LJIIIZ();
            } else {
                this.LJ = true;
            }
        }
    }

    @Override // X.InterfaceC2349961Gs3
    public final void setDirectURL(String str) {
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str2 = LJIILJJIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ---> setDirectURL(), url is ");
        sb.append(str);
        c2349701Grd.LIZJ(str2, StringBuilderCache.release(sb));
        try {
            if (this.LIZJ == null) {
                c2349701Grd.LIZJ(str2, "mediaplayer is null ---> createMediaPlayer");
                LJI();
            }
            MediaPlayer mediaPlayer = this.LIZJ;
            if (mediaPlayer != null) {
                this.LIZLLL = false;
                mediaPlayer.reset();
                if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
                    mediaPlayer.setDataSource(this.LIZ, Uri.parse(str));
                } else {
                    mediaPlayer.setDataSource(str);
                }
                this.LIZIZ.LJIIL(this);
                mediaPlayer.prepareAsync();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.def3.pl.eng.im.pl.eng.med10", "sedir1url", "java/lang/Throwable", ProfileManager.VERSION);
            C2349701Grd.LIZ.LIZIZ(str2, th.getMessage());
            this.LIZIZ.LJ(ErrorCode.INVALIDATE_PLAYER_MODEL);
        }
    }

    @Override // X.InterfaceC2349961Gs3
    public final void setDirectUrlUseDataLoader(String str, String str2) {
        setDirectURL(str);
    }

    @Override // X.InterfaceC2349961Gs3
    public final void LIZIZ(Resolution resolution, VideoModel videoModel) {
        C2349701Grd.LIZ.LIZIZ(LJIILJJIL, "light player not support VideoModel src Type");
    }

    public C2350091GsG(Context context, C2349931Gs0 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = context;
        this.LIZIZ = listener;
        this.LJIIIZ = true;
        this.LJIIJ = PlaybackState.PLAYBACK_STATE_STOPPED;
        this.LJIIJJI = Long.MIN_VALUE;
        this.LJIIL = Long.MIN_VALUE;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MediaPlayerEngineImpl_<init>_mMainThreadHandler");
        this.LJIILIIL = transmitHandler;
    }

    @Override // X.InterfaceC2349961Gs3
    public final void LJ(final long j, final C2349981Gs5 c2349981Gs5) {
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str = LJIILJJIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ---> seekToTime(), time: ");
        sb.append(j);
        sb.append(",   mIsSeeking: ");
        sb.append(this.LJIIIIZZ);
        c2349701Grd.LIZJ(str, StringBuilderCache.release(sb));
        if (!this.LJIIIIZZ && j >= 0) {
            this.LJIIIIZZ = true;
            LJIIJ(false);
            try {
                MediaPlayer mediaPlayer = this.LIZJ;
                if (mediaPlayer != null) {
                    mediaPlayer.seekTo((int) j);
                }
                MediaPlayer mediaPlayer2 = this.LIZJ;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.setOnSeekCompleteListener(new MediaPlayer.OnSeekCompleteListener() { // from class: X.1GsK
                        @Override // android.media.MediaPlayer.OnSeekCompleteListener
                        public final void onSeekComplete(MediaPlayer mediaPlayer3) {
                            InterfaceC2350051GsC interfaceC2350051GsC = c2349981Gs5;
                            long j2 = j;
                            C2350091GsG this$0 = this;
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            if (interfaceC2350051GsC != null) {
                                interfaceC2350051GsC.LIZ(j2, true);
                            }
                            this$0.LJIIJ(true);
                            this$0.LJIIIIZZ = false;
                        }
                    });
                    return;
                }
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.xe.def3.pl.eng.im.pl.eng.med10", "seetti", "java/lang/Throwable", ProfileManager.VERSION);
                C2349701Grd.LIZ.LIZIZ(str, th.getMessage());
                LJIIIIZZ();
                return;
            }
        }
        if (c2349981Gs5 != null) {
            c2349981Gs5.LIZ(j, false);
        }
    }

    @Override // X.InterfaceC2349961Gs3
    public final void setDataSource(FileDescriptor fileDescriptor, long j, long j2) {
        String str = LJIILJJIL;
        try {
            C2349701Grd c2349701Grd = C2349701Grd.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" ---> setDataSource(), file descriptor is ");
            sb.append(fileDescriptor);
            c2349701Grd.LIZJ(str, StringBuilderCache.release(sb));
            if (this.LIZJ == null) {
                c2349701Grd.LIZJ(str, "mediaplayer is null ---> createMediaPlayer");
                LJI();
            }
            MediaPlayer mediaPlayer = this.LIZJ;
            if (mediaPlayer != null) {
                this.LIZLLL = false;
                mediaPlayer.reset();
                mediaPlayer.setDataSource(fileDescriptor, j, j2);
                this.LIZIZ.LJIIL(this);
                mediaPlayer.prepareAsync();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.def3.pl.eng.im.pl.eng.med10", "sedso", "java/lang/Throwable", ProfileManager.VERSION);
            C2349701Grd.LIZ.LIZIZ(str, th.getMessage());
            this.LIZIZ.LJ(ErrorCode.INVALIDATE_PLAYER_MODEL);
        }
    }
}
