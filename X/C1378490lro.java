package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1378490lro {
    public final AVMusic LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final float LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1378490lro)) {
            return false;
        }
        C1378490lro c1378490lro = (C1378490lro) obj;
        return Intrinsics.areEqual(this.LIZ, c1378490lro.LIZ) && this.LIZIZ == c1378490lro.LIZIZ && this.LIZJ == c1378490lro.LIZJ && this.LIZLLL == c1378490lro.LIZLLL && Float.compare(this.LJ, c1378490lro.LJ) == 0 && Float.compare(this.LJFF, c1378490lro.LJFF) == 0 && Float.compare(this.LJI, c1378490lro.LJI) == 0 && this.LJII == c1378490lro.LJII && this.LJIIIIZZ == c1378490lro.LJIIIIZZ;
    }

    public final int hashCode() {
        AVMusic aVMusic = this.LIZ;
        int iHashCode = aVMusic == null ? 0 : aVMusic.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZLLL;
        return ((((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + Float.floatToIntBits(this.LJ)) * 31) + Float.floatToIntBits(this.LJFF)) * 31) + Float.floatToIntBits(this.LJI)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserSelectedMusicInfo(music=");
        sb.append(this.LIZ);
        sb.append(", musicStart=");
        sb.append(this.LIZIZ);
        sb.append(", musicEnd=");
        sb.append(this.LIZJ);
        sb.append(", musicLength=");
        sb.append(this.LIZLLL);
        sb.append(", musicVolume=");
        sb.append(this.LJ);
        sb.append(", voiceVolume=");
        sb.append(this.LJFF);
        sb.append(", previewStart=");
        sb.append(this.LJI);
        sb.append(", isSoundLoop=");
        sb.append(this.LJII);
        sb.append(", isRecommendClip=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1378490lro(AVMusic aVMusic, long j, long j2, long j3, float f, float f2, float f3, boolean z) {
        this.LIZ = aVMusic;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = f;
        this.LJFF = f2;
        this.LJI = f3;
        this.LJII = z;
    }
}
