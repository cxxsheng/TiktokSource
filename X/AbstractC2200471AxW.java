package X;

import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.ErrorCode;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.LoadingState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.SeekState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.queue.PlayMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AxW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2200471AxW implements InterfaceC2349911Gry {
    public C2200481AxX a;

    @Override // X.InterfaceC2349861Grt
    public void LJI(InterfaceC2200501AxZ interfaceC2200501AxZ) {
    }

    @Override // X.InterfaceC2349861Grt
    public final void LJIIJ(InterfaceC2349761Grj interfaceC2349761Grj) {
    }

    @Override // X.InterfaceC2349921Grz
    public final void LJIILIIL(C2349611GrU c2349611GrU) {
    }

    @Override // X.InterfaceC2349921Grz
    public void onCompletion() {
    }

    @Override // X.InterfaceC2349921Grz
    public void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2349921Grz
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // X.InterfaceC2349921Grz
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2349921Grz
    public void onPrepared() {
    }

    @Override // X.InterfaceC2349921Grz
    public void LJ(ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2349921Grz
    public void LJIIJJI(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
    }

    @Override // X.InterfaceC2349921Grz
    public void LJIIL(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    @Override // X.InterfaceC2349861Grt
    public final void LJIILJJIL(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
    }

    @Override // X.InterfaceC2349911Gry
    public void LJIILLIIL(C2200481AxX attachInfo) {
        Intrinsics.checkNotNullParameter(attachInfo, "attachInfo");
        this.a = attachInfo;
    }

    @Override // X.InterfaceC2349921Grz
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }
}
