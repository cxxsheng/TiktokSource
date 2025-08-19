package X;

import Y.AUListenerS213S0100000_29;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import com.ss.android.ugc.aweme.closefriends.audio.wave.player.AudioPlayController;
import com.ss.android.ugc.aweme.closefriends.audio.wave.player.AudioPlayerState;
import com.ss.android.ugc.aweme.closefriends.audio.wave.player.IAudioPlayerContext;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioViewContext;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mbA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406610mbA implements InterfaceC1685030tqE {
    public final IAudioViewContext LIZ;
    public final IAudioPlayerContext LIZIZ;
    public IAudioControlView LIZJ;
    public ValueAnimator LIZLLL;

    @Override // X.InterfaceC1685030tqE
    public final void LJIILL() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void LJIJ() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void LJIJI() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void LLILZ(long j, long j2) {
    }

    @Override // X.InterfaceC1685030tqE
    public final void X0() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void j1() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void onBuffering(boolean z) {
    }

    @Override // X.InterfaceC1685030tqE
    public final void onPause() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void onPlayStop() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void onPrepared() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void onPreparing() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void onReplay() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void onResume() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void onSeekStart() {
    }

    @Override // X.InterfaceC1685030tqE
    public final void onPlayCompleted() {
        this.LIZ.setPlayProgress(1.0f);
    }

    @Override // X.InterfaceC1685030tqE
    public final void onRenderFirstFrame() {
        IAudioControlView iAudioControlView = this.LIZJ;
        if (iAudioControlView != null) {
            iAudioControlView.onRenderFirstFrame();
        }
    }

    @Override // X.InterfaceC1685030tqE
    public final void k1(AudioPlayerState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        int[] iArr = C1406680mbH.LIZ;
        int i = iArr[newState.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i != 4) {
                    IAudioControlView iAudioControlView = this.LIZJ;
                    if (iAudioControlView != null) {
                        iAudioControlView.onNonPlayingState();
                    }
                } else {
                    IAudioControlView iAudioControlView2 = this.LIZJ;
                    if (iAudioControlView2 != null) {
                        iAudioControlView2.onBufferingState();
                    }
                }
            } else {
                IAudioControlView iAudioControlView3 = this.LIZJ;
                if (iAudioControlView3 != null) {
                    iAudioControlView3.onErrorState();
                }
                IAudioControlView iAudioControlView4 = this.LIZJ;
                if (iAudioControlView4 != null) {
                    iAudioControlView4.onNonPlayingState();
                }
            }
        } else {
            IAudioControlView iAudioControlView5 = this.LIZJ;
            if (iAudioControlView5 != null) {
                iAudioControlView5.onPlayingState();
            }
        }
        int i2 = iArr[newState.ordinal()];
        if (i2 != 1 && i2 != 2) {
            ValueAnimator valueAnimator = this.LIZLLL;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                return;
            }
            return;
        }
        if (this.LIZLLL == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, NitaOptAB.OPEN_ALL));
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            this.LIZLLL = valueAnimatorOfFloat;
        }
        long videoLength = this.LIZIZ.getVideoLength();
        if (videoLength <= 0) {
            return;
        }
        ValueAnimator valueAnimator2 = this.LIZLLL;
        if (valueAnimator2 != null) {
            valueAnimator2.setDuration(videoLength);
        }
        ValueAnimator valueAnimator3 = this.LIZLLL;
        if (valueAnimator3 != null) {
            valueAnimator3.setCurrentPlayTime(this.LIZIZ.getCurrentPosition());
        }
        ValueAnimator valueAnimator4 = this.LIZLLL;
        if (valueAnimator4 == null) {
            return;
        }
        valueAnimator4.start();
    }

    public C1406610mbA(C1406470maw audioViewPresenter, AudioPlayController audioPlayerContext) {
        Intrinsics.checkNotNullParameter(audioViewPresenter, "audioViewPresenter");
        Intrinsics.checkNotNullParameter(audioPlayerContext, "audioPlayerContext");
        this.LIZ = audioViewPresenter;
        this.LIZIZ = audioPlayerContext;
    }
}
