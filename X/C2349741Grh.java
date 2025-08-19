package X;

import com.bytedance.ies.xelement.common.LynxPlaybackState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.ErrorCode;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.LoadingState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.SeekState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.queue.PlayMode;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.AudioPlayerServiceImpl;
import com.bytedance.ies.xelement.defaultimpl.player.impl.DefaultLynxAudioPlayer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1Grh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2349741Grh implements InterfaceC2349921Grz, InterfaceC2349861Grt {
    public final /* synthetic */ DefaultLynxAudioPlayer a;

    @Override // X.InterfaceC2349861Grt
    public final void LJI(InterfaceC2200501AxZ interfaceC2200501AxZ) {
    }

    @Override // X.InterfaceC2349921Grz
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // X.InterfaceC2349921Grz
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2349921Grz
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2349921Grz
    public final void onCompletion() {
        InterfaceC2349751Gri interfaceC2349751Gri = this.a.LIZIZ;
        if (interfaceC2349751Gri != null) {
            interfaceC2349751Gri.onPlaybackStateChanged(LynxPlaybackState.PLAYBACK_STATE_ENDED);
        }
    }

    public C2349741Grh(DefaultLynxAudioPlayer defaultLynxAudioPlayer) {
        this.a = defaultLynxAudioPlayer;
    }

    @Override // X.InterfaceC2349861Grt
    public final void LJIILJJIL(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
    }

    @Override // X.InterfaceC2349861Grt
    public final void LJIIJ(InterfaceC2349761Grj interfaceC2349761Grj) {
        InterfaceC2349751Gri interfaceC2349751Gri = this.a.LIZIZ;
        if (interfaceC2349751Gri != null) {
            interfaceC2349751Gri.onCurrentPlaylistChanged();
        }
    }

    @Override // X.InterfaceC2349921Grz
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
        InterfaceC2349751Gri interfaceC2349751Gri = this.a.LIZIZ;
        if (interfaceC2349751Gri != null) {
            interfaceC2349751Gri.onLoadStateChanged(loadingState);
        }
    }

    @Override // X.InterfaceC2349921Grz
    public final void onPlaybackTimeChanged(long j) {
        InterfaceC2349751Gri interfaceC2349751Gri = this.a.LIZIZ;
        if (interfaceC2349751Gri != null) {
            interfaceC2349751Gri.onPlaybackTimeChanged((int) j);
        }
    }

    @Override // X.InterfaceC2349921Grz
    public final void LJIIJJI(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        InterfaceC2349751Gri interfaceC2349751Gri = this.a.LIZIZ;
        if (interfaceC2349751Gri != null) {
            interfaceC2349751Gri.onPlaybackStateChanged(DefaultLynxAudioPlayer.LJIILJJIL(currentState));
        }
    }

    @Override // X.InterfaceC2349921Grz
    public final void LJIIL(SeekState seekState) {
        DefaultLynxAudioPlayer defaultLynxAudioPlayer;
        InterfaceC2349751Gri interfaceC2349751Gri;
        Intrinsics.checkNotNullParameter(seekState, "seekState");
        if (seekState == SeekState.SEEK_SUCCESS && (interfaceC2349751Gri = (defaultLynxAudioPlayer = this.a).LIZIZ) != null) {
            interfaceC2349751Gri.onSeekCompleted(defaultLynxAudioPlayer.getCurrentPlaybackTime());
        }
    }

    @Override // X.InterfaceC2349921Grz
    public final void LJIILIIL(C2349611GrU c2349611GrU) {
        AudioPlayerServiceImpl audioPlayerServiceImpl;
        DefaultLynxAudioPlayer defaultLynxAudioPlayer = this.a;
        InterfaceC2349751Gri interfaceC2349751Gri = defaultLynxAudioPlayer.LIZIZ;
        if (interfaceC2349751Gri != null) {
            interfaceC2349751Gri.onCurrentSrcChanged(defaultLynxAudioPlayer.LJFF());
        }
        DefaultLynxAudioPlayer defaultLynxAudioPlayer2 = this.a;
        if (defaultLynxAudioPlayer2.LJIILL && (audioPlayerServiceImpl = defaultLynxAudioPlayer2.LIZJ) != null) {
            audioPlayerServiceImpl.LJFF(null);
        }
    }

    @Override // X.InterfaceC2349921Grz
    public final void LJ(ErrorCode errorCode) throws JSONException {
        String string;
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        InterfaceC2349751Gri interfaceC2349751Gri = this.a.LIZIZ;
        if (interfaceC2349751Gri != null) {
            interfaceC2349751Gri.onError(errorCode.getCode(), errorCode.getMsg());
        }
        DefaultLynxAudioPlayer defaultLynxAudioPlayer = this.a;
        C1GZA c1gza = defaultLynxAudioPlayer.LJII;
        String desc = defaultLynxAudioPlayer.LJI.getDesc();
        DefaultLynxAudioPlayer defaultLynxAudioPlayer2 = this.a;
        boolean z = defaultLynxAudioPlayer2.LJIILL;
        InterfaceC2200501AxZ interfaceC2200501AxZ = defaultLynxAudioPlayer2.LJIILIIL;
        if (interfaceC2200501AxZ != null) {
            string = interfaceC2200501AxZ.toString();
        } else {
            string = null;
        }
        c1gza.LIZJ(z, -1, desc, "play error final", -1, string);
    }
}
