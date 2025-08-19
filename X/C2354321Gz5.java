package X;

import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.live.alphaplayer.model.MaskSrc;

/* renamed from: X.1Gz5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354321Gz5 implements InterfaceC21407218jL {
    public final C2354571GzU a;
    public final C2354571GzU b;

    @Override // X.InterfaceC21407218jL
    public final void LJII(DataSource dataSource, boolean z) {
    }

    @Override // X.InterfaceC21407218jL
    public final void LJIIIZ(MaskSrc maskSrc) {
    }

    @Override // X.InterfaceC21407218jL
    public final String getPlayerType() {
        return null;
    }

    @Override // X.InterfaceC21407218jL
    public final void setSurface(Surface surface) {
    }

    @Override // X.InterfaceC21407218jL
    public final int LJ() {
        return this.a.LJ();
    }

    @Override // X.InterfaceC21407218jL
    public final int getDuration() {
        return this.a.getDuration();
    }

    @Override // X.InterfaceC21407218jL
    public final View getView() {
        return this.a.getView();
    }

    @Override // X.InterfaceC21407218jL
    public final void LIZLLL() {
        this.a.LIZLLL();
        this.b.LIZLLL();
    }

    @Override // X.InterfaceC21407218jL
    public final void cancel() {
        this.a.cancel();
        this.b.cancel();
    }

    @Override // X.InterfaceC21407218jL
    public final void pause() {
        this.a.pause();
        this.b.pause();
    }

    @Override // X.InterfaceC21407218jL
    public final void release() {
        this.a.release();
        this.b.release();
    }

    @Override // X.InterfaceC21407218jL
    public final void reset() {
        this.a.reset();
        this.b.reset();
    }

    @Override // X.InterfaceC21407218jL
    public final void resume() {
        this.a.resume();
        this.b.resume();
    }

    @Override // X.InterfaceC21407218jL
    public final void stop() {
        this.a.stop();
        this.b.stop();
    }

    @Override // X.InterfaceC21407218jL
    public final boolean isPlaying() {
        if (this.a.isPlaying() && this.b.isPlaying()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC21407218jL
    public final void LIZ(ViewGroup viewGroup) {
        this.a.LIZ(viewGroup);
    }

    @Override // X.InterfaceC21407218jL
    public final void LIZIZ(InterfaceC21406918jI interfaceC21406918jI) {
        this.a.LIZIZ(interfaceC21406918jI);
    }

    @Override // X.InterfaceC21407218jL
    public final void LIZJ(ViewGroup viewGroup) {
        this.a.LIZJ(viewGroup);
    }

    @Override // X.InterfaceC21407218jL
    public final void LJI(DataSource dataSource) {
        this.a.LJII(dataSource, false);
    }

    @Override // X.InterfaceC21407218jL
    public final InterfaceC21407218jL LJIIIIZZ(InterfaceC21407118jK interfaceC21407118jK) {
        C2354571GzU c2354571GzU = this.a;
        c2354571GzU.h = interfaceC21407118jK;
        return c2354571GzU;
    }

    public final void LJIIJ(ViewGroup viewGroup) {
        this.b.LIZ(viewGroup);
    }

    public final void LJIIJJI(ViewGroup viewGroup) {
        this.b.LIZJ(viewGroup);
    }

    public final void LJIIL(C2354341Gz7 c2354341Gz7) {
        this.b.LIZIZ(c2354341Gz7);
    }

    @Override // X.InterfaceC21407218jL
    public final void seekTo(int i) {
        this.a.seekTo(i);
        this.b.seekTo(i);
    }

    @Override // X.InterfaceC21407218jL
    public final void LJFF(InterfaceC2335641GNz interfaceC2335641GNz, long j) {
        this.a.LJFF(interfaceC2335641GNz, j);
    }

    public C2354321Gz5(C2339031GaQ c2339031GaQ, C658060Pkn c658060Pkn, C658060Pkn c658060Pkn2) {
        C2339031GaQ c2339031GaQLIZ = c2339031GaQ.LIZ();
        c2339031GaQLIZ.LIZLLL = "alpha-play-thread";
        C2339031GaQ c2339031GaQLIZ2 = c2339031GaQ.LIZ();
        c2339031GaQLIZ2.LIZLLL = "alpha-play-background-thread";
        c2339031GaQLIZ2.LIZJ = 1;
        this.a = new C2354571GzU(c2339031GaQLIZ, c658060Pkn);
        this.b = new C2354571GzU(c2339031GaQLIZ2, c658060Pkn2);
    }
}
