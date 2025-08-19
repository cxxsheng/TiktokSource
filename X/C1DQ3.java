package X;

import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DQ3, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DQ3 implements C1DQ2 {
    public final /* synthetic */ C1DQ2 LIZ;

    @Override // X.C1DQ2
    public final void LIZ(InterfaceC20284914Iq interfaceC20284914Iq) {
        this.LIZ.LIZ(interfaceC20284914Iq);
    }

    @Override // X.C1DQ2
    public final void LIZIZ() {
        this.LIZ.LIZIZ();
    }

    @Override // X.C1DQ2
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // X.C1DQ2
    public final void LIZLLL(InterfaceC20285014Ir interfaceC20285014Ir) {
        this.LIZ.LIZLLL(interfaceC20285014Ir);
    }

    @Override // X.C1DQ2
    public final void LJ(int i, int i2, boolean z, C14IW c14iw) {
        this.LIZ.LJ(i, i2, z, c14iw);
    }

    @Override // X.C1DQ2
    public final int LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // X.C1DQ2
    public final void LJI(C14IP musicPlayModel, boolean z) {
        Intrinsics.checkNotNullParameter(musicPlayModel, "musicPlayModel");
        this.LIZ.LJI(musicPlayModel, z);
    }

    @Override // X.C1DQ2
    public final void LJII(C14IU c14iu) {
        this.LIZ.LJII(c14iu);
    }

    @Override // X.C1DQ2
    public final void LJIIIIZZ() {
        this.LIZ.LJIIIIZZ();
    }

    @Override // X.C1DQ2
    public final void LJIIIZ(int i, C14IW c14iw) {
        this.LIZ.LJIIIZ(i, c14iw);
    }

    @Override // X.C1DQ2
    public final void LJIIJ(int i, int i2, C14IP musicPlayModel, boolean z) {
        Intrinsics.checkNotNullParameter(musicPlayModel, "musicPlayModel");
        this.LIZ.LJIIJ(i, i2, musicPlayModel, z);
    }

    @Override // X.C1DQ2
    public final int duration() {
        return this.LIZ.duration();
    }

    @Override // X.C1DQ2
    public final boolean isPlaying() {
        return this.LIZ.isPlaying();
    }

    @Override // X.C1DQ2
    public final void pause() {
        this.LIZ.pause();
    }

    @Override // X.C1DQ2
    public final void release() {
        this.LIZ.release();
    }

    @Override // X.C1DQ2
    public final void resume() {
        this.LIZ.resume();
    }

    @Override // X.C1DQ2
    public final void setVolume(float f, float f2) {
        this.LIZ.setVolume(f, f2);
    }

    public C1DQ3() {
        this(null);
    }

    public C1DQ3(String str) {
        this.LIZ = MusicServiceV2Impl.LIZJ().LJIIIIZZ(str);
    }
}
