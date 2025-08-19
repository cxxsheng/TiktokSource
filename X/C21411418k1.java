package X;

import android.media.MediaPlayer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.18k1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21411418k1 {
    public final String LIZ;
    public MediaPlayer LIZIZ;

    public final void LIZ() {
        Object objCreateFailure;
        try {
            MediaPlayer mediaPlayer = this.LIZIZ;
            if (mediaPlayer != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(mediaPlayer);
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla5.f.ut.fee90", "pau", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }

    public C21411418k1(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
    }

    public final void LIZIZ(final Function0<Boolean> shouldPlay) {
        MediaPlayer mediaPlayer;
        Intrinsics.checkNotNullParameter(shouldPlay, "shouldPlay");
        try {
            if (MuteModeService.LIZIZ.LIZIZ()) {
                return;
            }
            if (this.LIZIZ == null) {
                MediaPlayer mediaPlayer2 = new MediaPlayer();
                mediaPlayer2.reset();
                mediaPlayer2.setDataSource(this.LIZ);
                mediaPlayer2.prepareAsync();
                mediaPlayer2.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: X.18jz
                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public final void onPrepared(MediaPlayer mediaPlayer3) throws JSONException {
                        Object objCreateFailure;
                        C19I4.LIZ.LJII("playable_bgm_ready_to_play", this.a.LIZ);
                        C21411418k1 c21411418k1 = this.a;
                        Function0<Boolean> function0 = shouldPlay;
                        try {
                            MediaPlayer mediaPlayer4 = c21411418k1.LIZIZ;
                            if (mediaPlayer4 != null) {
                                mediaPlayer4.release();
                            }
                            c21411418k1.LIZIZ = mediaPlayer3;
                            objCreateFailure = null;
                            if (function0.invoke().booleanValue()) {
                                MediaPlayer mediaPlayer5 = c21411418k1.LIZIZ;
                                if (mediaPlayer5 != null) {
                                    mediaPlayer5.setLooping(true);
                                }
                                MediaPlayer mediaPlayer6 = c21411418k1.LIZIZ;
                                if (mediaPlayer6 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer6);
                                    objCreateFailure = Unit.INSTANCE;
                                }
                            } else {
                                MediaPlayer mediaPlayer7 = c21411418k1.LIZIZ;
                                if (mediaPlayer7 != null) {
                                    mediaPlayer7.release();
                                }
                                c21411418k1.LIZIZ = null;
                                objCreateFailure = Unit.INSTANCE;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla5.f.ut.FeedPlayableAudioManager$start$1$1", "opre8", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1869exceptionOrNullimpl(objCreateFailure);
                    }
                });
                mediaPlayer2.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: X.18k0
                    @Override // android.media.MediaPlayer.OnErrorListener
                    public final boolean onError(MediaPlayer mediaPlayer3, int i, int i2) throws JSONException {
                        if (mediaPlayer3 != null) {
                            mediaPlayer3.release();
                        }
                        C19I4.LIZ.LJII("playable_bgm_failed", this.a.LIZ);
                        return false;
                    }
                });
                mediaPlayer2.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: X.18k2
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer mediaPlayer3) {
                        if (mediaPlayer3 != null) {
                            mediaPlayer3.release();
                        }
                    }
                });
                return;
            }
            if (shouldPlay.invoke().booleanValue() && (mediaPlayer = this.LIZIZ) != null) {
                mediaPlayer.setLooping(true);
                mediaPlayer.seekTo(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.ut.fee90", "st", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
