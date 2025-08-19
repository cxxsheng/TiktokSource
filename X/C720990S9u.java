package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S9u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C720990S9u {
    public final AVMusicWaveBean LIZ;
    public final AVMusic LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final String LJI;
    public final Boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C720990S9u)) {
            return false;
        }
        C720990S9u c720990S9u = (C720990S9u) obj;
        return Intrinsics.areEqual(this.LIZ, c720990S9u.LIZ) && Intrinsics.areEqual(this.LIZIZ, c720990S9u.LIZIZ) && this.LIZJ == c720990S9u.LIZJ && this.LIZLLL == c720990S9u.LIZLLL && this.LJ == c720990S9u.LJ && this.LJFF == c720990S9u.LJFF && Intrinsics.areEqual(this.LJI, c720990S9u.LJI) && Intrinsics.areEqual(this.LJII, c720990S9u.LJII);
    }

    public final int hashCode() {
        AVMusicWaveBean aVMusicWaveBean = this.LIZ;
        int iHashCode = (aVMusicWaveBean == null ? 0 : aVMusicWaveBean.hashCode()) * 31;
        AVMusic aVMusic = this.LIZIZ;
        int iHashCode2 = (((((((((iHashCode + (aVMusic == null ? 0 : aVMusic.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str = this.LJI;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LJII;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicWaveRefreshData(waveBean=");
        sb.append(this.LIZ);
        sb.append(", music=");
        sb.append(this.LIZIZ);
        sb.append(", startTime=");
        sb.append(this.LIZJ);
        sb.append(", videoLength=");
        sb.append(this.LIZLLL);
        sb.append(", isMusicLoop=");
        sb.append(this.LJ);
        sb.append(", isRecommendClip=");
        sb.append(this.LJFF);
        sb.append(", musicEditedFrom=");
        sb.append(this.LJI);
        sb.append(", isApplyWholeMusic=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C720990S9u LIZ(C720990S9u c720990S9u, int i, boolean z, int i2) {
        AVMusicWaveBean aVMusicWaveBean;
        AVMusic aVMusic;
        int i3;
        boolean z2;
        String str;
        boolean z3 = z;
        int i4 = i;
        Boolean bool = null;
        if ((i2 & 1) != 0) {
            aVMusicWaveBean = c720990S9u.LIZ;
        } else {
            aVMusicWaveBean = null;
        }
        if ((i2 & 2) != 0) {
            aVMusic = c720990S9u.LIZIZ;
        } else {
            aVMusic = null;
        }
        if ((i2 & 4) != 0) {
            i3 = c720990S9u.LIZJ;
        } else {
            i3 = 0;
        }
        if ((i2 & 8) != 0) {
            i4 = c720990S9u.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            z3 = c720990S9u.LJ;
        }
        if ((i2 & 32) != 0) {
            z2 = c720990S9u.LJFF;
        } else {
            z2 = false;
        }
        if ((i2 & 64) != 0) {
            str = c720990S9u.LJI;
        } else {
            str = null;
        }
        if ((i2 & 128) != 0) {
            bool = c720990S9u.LJII;
        }
        c720990S9u.getClass();
        return new C720990S9u(aVMusicWaveBean, aVMusic, i3, i4, z3, z2, str, bool);
    }

    public C720990S9u(AVMusicWaveBean aVMusicWaveBean, AVMusic aVMusic, int i, int i2, boolean z, boolean z2, String str, Boolean bool) {
        this.LIZ = aVMusicWaveBean;
        this.LIZIZ = aVMusic;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = str;
        this.LJII = bool;
    }

    public /* synthetic */ C720990S9u(AVMusicWaveBean aVMusicWaveBean, AVMusic aVMusic, int i, int i2, boolean z, boolean z2, String str, Boolean bool, int i3) {
        this(aVMusicWaveBean, aVMusic, i, i2, z, (i3 & 32) != 0 ? false : z2, (i3 & 64) != 0 ? null : str, (i3 & 128) != 0 ? Boolean.FALSE : bool);
    }
}
