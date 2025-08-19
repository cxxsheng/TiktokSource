package X;

import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.ErrorCode;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.LoadingState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.SeekState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.player.AudioPlayerController;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.player.MusicPlayerImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gs2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2349951Gs2 implements InterfaceC2349971Gs4, InterfaceC2200361AxL, InterfaceC2349921Grz {
    public final AudioPlayerController a;
    public C2200371AxM b;
    public C2200371AxM c;

    @Override // X.InterfaceC2349971Gs4
    public final boolean LIZLLL(C2200371AxM c2200371AxM) {
        return false;
    }

    @Override // X.InterfaceC2349971Gs4
    public final boolean LJFF(C2200371AxM c2200371AxM) {
        return false;
    }

    @Override // X.InterfaceC2200361AxL
    public final C2200371AxM LJIIIIZZ() {
        throw null;
    }

    @Override // X.InterfaceC2349971Gs4
    public final C2349611GrU LJIIIZ(C2349611GrU c2349611GrU) {
        return c2349611GrU;
    }

    @Override // X.InterfaceC2200361AxL
    public final C2200371AxM LJIIJ() {
        throw null;
    }

    @Override // X.InterfaceC2349921Grz
    public final void LJIILIIL(C2349611GrU c2349611GrU) {
    }

    @Override // X.InterfaceC2349921Grz
    public final void onCompletion() {
    }

    @Override // X.InterfaceC2349921Grz
    public final void onPlaybackTimeChanged(long j) {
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

    @Override // X.InterfaceC2349971Gs4
    public final boolean seek() {
        return false;
    }

    @Override // X.InterfaceC2349971Gs4
    public final boolean LIZIZ(C2200371AxM c2200371AxM) {
        this.c = c2200371AxM;
        return false;
    }

    @Override // X.InterfaceC2349971Gs4
    public final boolean LIZJ(C2200371AxM c2200371AxM) {
        this.b = c2200371AxM;
        return false;
    }

    @Override // X.InterfaceC2349921Grz
    public final void LJ(ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2349921Grz
    public final void LJIIL(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    @Override // X.InterfaceC2349921Grz
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    public C2349951Gs2(AudioPlayerController mMusicPlayerController) {
        Intrinsics.checkNotNullParameter(mMusicPlayerController, "mMusicPlayerController");
        this.a = mMusicPlayerController;
    }

    @Override // X.InterfaceC2349921Grz
    public final void LJIIJJI(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        if (currentState == PlaybackState.PLAYBACK_STATE_STOPPED) {
            MusicPlayerImpl musicPlayerImplLJIILIIL = this.a.LJIILIIL();
            if (musicPlayerImplLJIILIIL.LJFF != null && musicPlayerImplLJIILIIL.LIZIZ().LIZLLL()) {
                this.c = new C2200371AxM("STOP_FROM_PLAY_COMPLETION");
            }
        }
    }
}
