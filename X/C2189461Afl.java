package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.SongListPlaylist;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Afl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2189461Afl extends C1363370lTQ implements InterfaceC2199061AvF, IMusicQueueListener {
    public boolean c;
    public MDPageKey d;
    public SongListPlaylist e;
    public boolean f;
    public boolean h;
    public boolean g = true;
    public final MutableLiveData<Integer> i = new MutableLiveData<>();

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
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

    public final AbstractC2194381Anh Zk1() {
        C2191221Aib c2191221AibLIZLLL;
        MDPageKey mDPageKey = this.d;
        if (mDPageKey != null && (c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey)) != null) {
            return c2191221AibLIZLLL.LIZIZ;
        }
        return null;
    }

    @Override // X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        AbstractC2194381Anh abstractC2194381AnhZk1 = Zk1();
        if (abstractC2194381AnhZk1 != null) {
            abstractC2194381AnhZk1.LJII(this);
        }
        AbstractC2194381Anh abstractC2194381AnhZk12 = Zk1();
        if (abstractC2194381AnhZk12 != null) {
            abstractC2194381AnhZk12.removeMusicQueueListener(this);
        }
        EventBusWrapper.unregister(this);
        super.onCleared();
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
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    public final void Yk1(SongListPlaylist songListPlaylist) {
        C2191221Aib c2191221AibLIZLLL;
        InterfaceC2195121Aot interfaceC2195121Aot;
        if (this.c && this.f && !this.g && !this.h) {
            this.h = true;
            MDPageKey mDPageKey = this.d;
            if (mDPageKey != null && (c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey)) != null) {
                if (c2191221AibLIZLLL.LIZ.LIZJ()) {
                    interfaceC2195121Aot = c2191221AibLIZLLL.LIZ;
                } else if (c2191221AibLIZLLL.LIZIZ.LIZJ()) {
                    interfaceC2195121Aot = c2191221AibLIZLLL.LIZIZ;
                } else {
                    C2194401Anj c2194401Anj = c2191221AibLIZLLL.LIZJ;
                    if (c2194401Anj != null && c2194401Anj.LIZJ()) {
                        interfaceC2195121Aot = c2191221AibLIZLLL.LIZJ;
                    } else if (c2191221AibLIZLLL.LIZLLL.LIZJ()) {
                        interfaceC2195121Aot = c2191221AibLIZLLL.LIZLLL;
                    }
                }
                if (interfaceC2195121Aot != null) {
                    return;
                }
            }
            AbstractC2194381Anh abstractC2194381AnhZk1 = Zk1();
            if (abstractC2194381AnhZk1 != null) {
                abstractC2194381AnhZk1.LJJIFFI();
            }
            AbstractC2194381Anh abstractC2194381AnhZk12 = Zk1();
            if (abstractC2194381AnhZk12 != null) {
                abstractC2194381AnhZk12.LJJIIZI(songListPlaylist, false);
            }
            AbstractC2194381Anh abstractC2194381AnhZk13 = Zk1();
            if (abstractC2194381AnhZk13 != null) {
                abstractC2194381AnhZk13.play(new C18RH("auto_play"));
            }
            this.i.postValue(0);
        }
    }
}
