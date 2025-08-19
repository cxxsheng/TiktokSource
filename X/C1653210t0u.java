package X;

import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;

/* renamed from: X.0t0u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1653210t0u implements InterfaceC1653220t0v {
    public final /* synthetic */ VideoViewHolder a;

    @Override // X.InterfaceC1653220t0v
    public final IPlayer.VideoMediaMeta LJFF() {
        return this.a.LJIILIIL().LJFF();
    }

    @Override // X.InterfaceC1653220t0v
    public final long getCurrentPosition() {
        return this.a.LJIILIIL().getCurrentPosition();
    }

    @Override // X.InterfaceC1653220t0v
    public final void pause() {
        this.a.LJIILIIL().pause();
    }

    @Override // X.InterfaceC1653220t0v
    public final void resume() {
        this.a.LJIILIIL().resume();
    }

    @Override // X.InterfaceC1653220t0v
    public final void stopSamplePlayProgress() {
        this.a.LJIILIIL().stopSamplePlayProgress();
    }

    public C1653210t0u(VideoViewHolder videoViewHolder) {
        this.a = videoViewHolder;
    }
}
