package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SHB, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SHB {
    public final MusicBuzModel LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SHB)) {
            return false;
        }
        C0SHB c0shb = (C0SHB) obj;
        return Intrinsics.areEqual(this.LIZ, c0shb.LIZ) && this.LIZIZ == c0shb.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0shb.LIZJ) && this.LIZLLL == c0shb.LIZLLL && this.LJ == c0shb.LJ && this.LJFF == c0shb.LJFF && this.LJI == c0shb.LJI && this.LJII == c0shb.LJII && this.LJIIIIZZ == c0shb.LJIIIIZZ;
    }

    public final int hashCode() {
        MusicBuzModel musicBuzModel = this.LIZ;
        int iHashCode = (((musicBuzModel == null ? 0 : musicBuzModel.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        return ((((((((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CutViewUpdateData(music=");
        sb.append(this.LIZ);
        sb.append(", isRecommendClip=");
        sb.append(this.LIZIZ);
        sb.append(", musicEditFrom=");
        sb.append(this.LIZJ);
        sb.append(", musicLength=");
        sb.append(this.LIZLLL);
        sb.append(", musicStart=");
        sb.append(this.LJ);
        sb.append(", videoLength=");
        sb.append(this.LJFF);
        sb.append(", isManualControlLoopEnable=");
        sb.append(this.LJI);
        sb.append(", isLoopSwitchOn=");
        sb.append(this.LJII);
        sb.append(", isApplyWholeMusic=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0SHB(MusicBuzModel musicBuzModel, boolean z, String str, int i, int i2, int i3, boolean z2, boolean z3, boolean z4) {
        this.LIZ = musicBuzModel;
        this.LIZIZ = z;
        this.LIZJ = str;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = z2;
        this.LJII = z3;
        this.LJIIIIZZ = z4;
    }
}
