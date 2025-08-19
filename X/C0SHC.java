package X;

import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.new_model.AVMusicWaveBean;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SHC, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SHC {
    public final MusicBuzModel LIZ;
    public final AVMusicWaveBean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public MusicEditMobParams LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SHC)) {
            return false;
        }
        C0SHC c0shc = (C0SHC) obj;
        return Intrinsics.areEqual(this.LIZ, c0shc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0shc.LIZIZ) && this.LIZJ == c0shc.LIZJ && this.LIZLLL == c0shc.LIZLLL && this.LJ == c0shc.LJ && this.LJFF == c0shc.LJFF && this.LJI == c0shc.LJI && this.LJII == c0shc.LJII && this.LJIIIIZZ == c0shc.LJIIIIZZ && this.LJIIIZ == c0shc.LJIIIZ && this.LJIIJ == c0shc.LJIIJ && this.LJIIJJI == c0shc.LJIIJJI;
    }

    public final int hashCode() {
        MusicBuzModel musicBuzModel = this.LIZ;
        int iHashCode = (musicBuzModel == null ? 0 : musicBuzModel.hashCode()) * 31;
        AVMusicWaveBean aVMusicWaveBean = this.LIZIZ;
        return ((((((((((((((((((((iHashCode + (aVMusicWaveBean != null ? aVMusicWaveBean.hashCode() : 0)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237);
    }

    public final String toString() {
        return "CutViewInitData(currentMusic=" + this.LIZ + ", musicWaveBean=" + this.LIZIZ + ", videoLength=" + this.LIZJ + ", musicStart=" + this.LIZLLL + ", isManualControlLoopEnable=" + this.LJ + ", isLoopSwitchOn=" + this.LJFF + ", isMusicLengthLegal=" + this.LJI + ", isSupportApplyWholeMusic=" + this.LJII + ", isApplyWholeMusic=" + this.LJIIIIZZ + ", needMusicPlayer=" + this.LJIIIZ + ", isSkipEditAndSingleActivity=" + this.LJIIJ + ", isImageEditMode=" + this.LJIIJJI + ')';
    }

    public /* synthetic */ C0SHC(MusicBuzModel musicBuzModel, AVMusicWaveBean aVMusicWaveBean, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this(musicBuzModel, aVMusicWaveBean, i, i2, z, z2, z3, z4, z5, false, false, z6);
    }

    public C0SHC(MusicBuzModel musicBuzModel, AVMusicWaveBean aVMusicWaveBean, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.LIZ = musicBuzModel;
        this.LIZIZ = aVMusicWaveBean;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = z4;
        this.LJIIIIZZ = z5;
        this.LJIIIZ = z6;
        this.LJIIJ = z7;
        this.LJIIJJI = z8;
        this.LJIIL = new MusicEditMobParams();
    }
}
