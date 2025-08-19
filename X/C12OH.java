package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.LunaAPKInstallScene;
import com.ss.android.ugc.aweme.utils.LunaAPKInstallType;

/* renamed from: X.12OH, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12OH {
    public final LunaAPKInstallScene LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final long LJI;
    public final long LJII;
    public final long LJIIIIZZ;
    public final LunaAPKInstallType LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12OH)) {
            return false;
        }
        C12OH c12oh = (C12OH) obj;
        return this.LIZ == c12oh.LIZ && this.LIZIZ == c12oh.LIZIZ && this.LIZJ == c12oh.LIZJ && this.LIZLLL == c12oh.LIZLLL && this.LJ == c12oh.LJ && this.LJFF == c12oh.LJFF && this.LJI == c12oh.LJI && this.LJII == c12oh.LJII && this.LJIIIIZZ == c12oh.LJIIIIZZ && this.LJIIIZ == c12oh.LJIIIZ;
    }

    public final int hashCode() {
        LunaAPKInstallScene lunaAPKInstallScene = this.LIZ;
        int iHashCode = (((lunaAPKInstallScene == null ? 0 : lunaAPKInstallScene.hashCode()) * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJ;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJFF;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJI;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.LJII;
        int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.LJIIIIZZ;
        int i7 = (i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        LunaAPKInstallType lunaAPKInstallType = this.LJIIIZ;
        return i7 + (lunaAPKInstallType != null ? lunaAPKInstallType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LunaAPKInstallInfo(scene=");
        sb.append(this.LIZ);
        sb.append(", installFrequency=");
        sb.append(this.LIZIZ);
        sb.append(", installTime=");
        sb.append(this.LIZJ);
        sb.append(", installAfterDownloadTime=");
        sb.append(this.LIZLLL);
        sb.append(", installedTime=");
        sb.append(this.LJ);
        sb.append(", installStageTime=");
        sb.append(this.LJFF);
        sb.append(", installPermissionAfterInstallStart=");
        sb.append(this.LJI);
        sb.append(", installingAfterInstallPermission=");
        sb.append(this.LJII);
        sb.append(", installedAfterInstalling=");
        sb.append(this.LJIIIIZZ);
        sb.append(", installType=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C12OH(LunaAPKInstallScene lunaAPKInstallScene, int i, long j, long j2, long j3, long j4, long j5, long j6, long j7, LunaAPKInstallType lunaAPKInstallType) {
        this.LIZ = lunaAPKInstallScene;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = j4;
        this.LJI = j5;
        this.LJII = j6;
        this.LJIIIIZZ = j7;
        this.LJIIIZ = lunaAPKInstallType;
    }
}
