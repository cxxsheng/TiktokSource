package X;

import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.music.model.MusicPreviewInfoStruct;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Anm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194431Anm extends C2195731Aps implements InterfaceC2197441Asd, InterfaceC2199061AvF {
    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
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

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onUnRegister() {
        super.onUnRegister();
        InterfaceC2194161AnL interfaceC2194161AnL = (InterfaceC2194161AnL) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194161AnL != null) {
            interfaceC2194161AnL.LJJJJZ(this);
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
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

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onRegister(String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        super.onRegister(namespace);
        InterfaceC2194161AnL interfaceC2194161AnL = (InterfaceC2194161AnL) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194161AnL != null) {
            interfaceC2194161AnL.LJJJJI(this);
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
        long jLongValue;
        InterfaceC2194751AoI interfaceC2194751AoI;
        Long durationMs;
        InterfaceC2194751AoI interfaceC2194751AoI2 = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
        C2194581Ao1 current = null;
        if (interfaceC2194751AoI2 != null) {
            current = interfaceC2194751AoI2.getCurrent();
        }
        if ((current instanceof C2194521Anv) && current != null) {
            InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
            if (interfaceC2194661Ao9 != null) {
                long duration = interfaceC2194661Ao9.getDuration();
                if (duration > 0 && 100 + j > duration) {
                    return;
                }
            }
            MusicPreviewInfoStruct previewInfoStruct = current.getPreviewInfoStruct();
            if (previewInfoStruct != null && (durationMs = previewInfoStruct.getDurationMs()) != null) {
                jLongValue = durationMs.longValue();
            } else {
                jLongValue = 30000;
            }
            if (j >= jLongValue && C2193281Alv.LIZJ(current) && (interfaceC2194751AoI = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class)) != null) {
                if (interfaceC2194751AoI.getPlayMode() == PlayMode.SINGLE_LOOP) {
                    if (interfaceC2194751AoI.LJIIL()) {
                        interfaceC2194751AoI.LJIIIZ(interfaceC2194751AoI.getCurrent(), new C18RH("FROM_AUTO_SINGLE_LOOP"));
                    }
                } else {
                    if (interfaceC2194751AoI.LJI(-1)) {
                        interfaceC2194751AoI.LJJJI(new C18RH("FROM_AUTO_PLAY_NEXT"));
                        return;
                    }
                    InterfaceC2194661Ao9 interfaceC2194661Ao92 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
                    if (interfaceC2194661Ao92 == null) {
                        return;
                    }
                    interfaceC2194661Ao92.stop(new C18RH("finished"));
                }
            }
        }
    }
}
