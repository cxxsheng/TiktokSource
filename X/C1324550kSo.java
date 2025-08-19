package X;

import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;

/* renamed from: X.0kSo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324550kSo implements InterfaceC1343810kxs {
    public final ISimPlayer.IPlayState LIZ;

    @Override // X.InterfaceC1343810kxs
    public final int getState() {
        ISimPlayer.IPlayState iPlayState = this.LIZ;
        if (iPlayState != null) {
            return iPlayState.getState();
        }
        return 0;
    }

    @Override // X.InterfaceC1343810kxs
    public final boolean isLoading() {
        ISimPlayer.IPlayState iPlayState = this.LIZ;
        if (iPlayState != null && iPlayState.isLoading()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1343810kxs
    public final boolean isPaused() {
        ISimPlayer.IPlayState iPlayState = this.LIZ;
        if (iPlayState != null && iPlayState.isPaused()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1343810kxs
    public final boolean isPlaying() {
        ISimPlayer.IPlayState iPlayState = this.LIZ;
        if (iPlayState != null && iPlayState.isPlaying()) {
            return true;
        }
        return false;
    }

    public C1324550kSo(ISimPlayer.IPlayState iPlayState) {
        this.LIZ = iPlayState;
    }
}
