package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lrp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1378500lrp {
    public final AVMusic LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final float LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1378500lrp)) {
            return false;
        }
        C1378500lrp c1378500lrp = (C1378500lrp) obj;
        return Intrinsics.areEqual(this.LIZ, c1378500lrp.LIZ) && this.LIZIZ == c1378500lrp.LIZIZ && this.LIZJ == c1378500lrp.LIZJ && this.LIZLLL == c1378500lrp.LIZLLL && Float.compare(this.LJ, c1378500lrp.LJ) == 0 && Float.compare(this.LJFF, c1378500lrp.LJFF) == 0 && Float.compare(this.LJI, c1378500lrp.LJI) == 0 && this.LJII == c1378500lrp.LJII && this.LJIIIIZZ == c1378500lrp.LJIIIIZZ;
    }

    public final int hashCode() {
        AVMusic aVMusic = this.LIZ;
        return ((((((((((((((((aVMusic == null ? 0 : aVMusic.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + Float.floatToIntBits(this.LJ)) * 31) + Float.floatToIntBits(this.LJFF)) * 31) + Float.floatToIntBits(this.LJI)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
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

    public C1378500lrp(AVMusic aVMusic, int i, int i2, int i3, float f, float f2, float f3, boolean z, boolean z2) {
        this.LIZ = aVMusic;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = f;
        this.LJFF = f2;
        this.LJI = f3;
        this.LJII = z;
        this.LJIIIIZZ = z2;
    }
}
