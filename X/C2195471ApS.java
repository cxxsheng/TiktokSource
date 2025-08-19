package X;

import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.musiclist.PlaybackStatus;
import com.ss.android.ugc.aweme.musiclist.player.playerservice.MusicPlayerServiceController;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ApS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2195471ApS implements InterfaceC2199061AvF, IMusicQueueListener {
    public final /* synthetic */ MusicPlayerServiceController a;

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
        InterfaceC2195491ApU interfaceC2195491ApU = this.a.c;
        if (interfaceC2195491ApU != null) {
            interfaceC2195491ApU.onCompletion();
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
        InterfaceC2195491ApU interfaceC2195491ApU = this.a.c;
        if (interfaceC2195491ApU != null) {
            interfaceC2195491ApU.onPlaybackState(PlaybackStatus.PREPARE);
        }
    }

    public C2195471ApS(MusicPlayerServiceController musicPlayerServiceController) {
        this.a = musicPlayerServiceController;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
        InterfaceC2195491ApU interfaceC2195491ApU = this.a.c;
        if (interfaceC2195491ApU != null) {
            interfaceC2195491ApU.onPlaybackTimeChangedFast(j);
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
        long duration;
        MusicPlayerServiceController musicPlayerServiceController = this.a;
        InterfaceC2195491ApU interfaceC2195491ApU = musicPlayerServiceController.c;
        if (interfaceC2195491ApU != null) {
            InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJIL = musicPlayerServiceController.LJJIJIIJIL();
            if (interfaceC2194661Ao9LJJIJIIJIL != null) {
                duration = interfaceC2194661Ao9LJJIJIIJIL.getDuration();
            } else {
                duration = 0;
            }
            interfaceC2195491ApU.onPlaybackTimeChanged(j, duration);
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        PlaybackStatus playbackStatus;
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        InterfaceC2195491ApU interfaceC2195491ApU = this.a.c;
        if (interfaceC2195491ApU != null) {
            int i = C1216560hed.LIZ[currentState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        playbackStatus = PlaybackStatus.STOPPED;
                    } else {
                        playbackStatus = PlaybackStatus.PAUSE;
                    }
                } else {
                    playbackStatus = PlaybackStatus.PLAYING;
                }
            } else {
                playbackStatus = PlaybackStatus.START;
            }
            this.a.LJJIII(playbackStatus);
            interfaceC2195491ApU.onPlaybackState(playbackStatus);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        String id;
        this.a.LJJIJIIJI().LJIIIIZZ().LIZ = c2194581Ao1;
        InterfaceC2195491ApU interfaceC2195491ApU = this.a.c;
        if (interfaceC2195491ApU != null) {
            if (c2194581Ao1 == null || (id = c2194581Ao1.getId()) == null) {
                id = "";
            }
            interfaceC2195491ApU.onCurrentPlayItemChanged(id);
        }
    }
}
