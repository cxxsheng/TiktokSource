package X;

import com.ss.android.ugc.aweme.abtest.bean.LunaChorusModeAB;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.miniluna.idl.media.MediaResType;
import com.ss.android.ugc.aweme.miniluna.idl.media.PlayerInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Anr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194481Anr extends C2195731Aps implements InterfaceC2192051Ajw, InterfaceC2199061AvF {
    public String a;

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
    public final void onPlaybackTimeChangedFast(long j) {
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
        InterfaceC2194161AnL interfaceC2194161AnL = (InterfaceC2194161AnL) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194161AnL != null) {
            interfaceC2194161AnL.LJJJJZ(this);
        }
        super.onUnRegister();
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
    public final void onPlayerInfoSet(IPlayable playable) {
        MediaResType mediaResType;
        boolean z;
        long jLongValue;
        Intrinsics.checkNotNullParameter(playable, "playable");
        if (!((Boolean) LunaChorusModeAB.LIZ.getValue()).booleanValue()) {
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual(this.a, playable.getPlayId());
        this.a = playable.getPlayId();
        Track trackMaybeGetTrack = playable.MaybeGetTrack();
        if (trackMaybeGetTrack == null) {
            return;
        }
        PlayerInfo playerInfo = trackMaybeGetTrack.getPlayerInfo();
        PlayMode playMode = null;
        if (playerInfo != null) {
            mediaResType = playerInfo.getMediaResType();
        } else {
            mediaResType = null;
        }
        boolean z2 = true;
        if (mediaResType == MediaResType.FULL) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
        if (interfaceC2194751AoI != null) {
            playMode = interfaceC2194751AoI.getPlayMode();
        }
        if (playMode != PlayMode.SINGLE_LOOP) {
            z2 = false;
        }
        if (z) {
            if (!z2 || !zAreEqual) {
                Long chorusStartTime = playable.getChorusStartTime();
                if (chorusStartTime != null) {
                    jLongValue = chorusStartTime.longValue();
                } else {
                    jLongValue = 0;
                }
                InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
                if (interfaceC2194661Ao9 != null) {
                    interfaceC2194661Ao9.LJII(jLongValue);
                }
            }
        }
    }
}
