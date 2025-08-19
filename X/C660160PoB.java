package X;

import com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytedance.ies.videoclip.api.player.IPlayer;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PoB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C660160PoB {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final long LJ;
    public final IPlayer.PlayerStatus LJFF;
    public final boolean LJI;
    public final Pair<TuningEffectItem, Boolean> LJII;
    public final List<TuningEffectItem> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C660160PoB)) {
            return false;
        }
        C660160PoB c660160PoB = (C660160PoB) obj;
        return this.LIZ == c660160PoB.LIZ && this.LIZIZ == c660160PoB.LIZIZ && this.LIZJ == c660160PoB.LIZJ && Float.compare(this.LIZLLL, c660160PoB.LIZLLL) == 0 && this.LJ == c660160PoB.LJ && this.LJFF == c660160PoB.LJFF && this.LJI == c660160PoB.LJI && Intrinsics.areEqual(this.LJII, c660160PoB.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c660160PoB.LJIIIIZZ);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31;
        long j = this.LJ;
        int i = (iFloatToIntBits + ((int) (j ^ (j >>> 32)))) * 31;
        IPlayer.PlayerStatus playerStatus = this.LJFF;
        int iHashCode = (((i + (playerStatus == null ? 0 : playerStatus.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        Pair<TuningEffectItem, Boolean> pair = this.LJII;
        int iHashCode2 = (iHashCode + (pair == null ? 0 : pair.hashCode())) * 31;
        List<TuningEffectItem> list = this.LJIIIIZZ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SoloKtvEditUIState(voiceVolume=");
        sb.append(this.LIZ);
        sb.append(", musicVolume=");
        sb.append(this.LIZIZ);
        sb.append(", voiceAlign=");
        sb.append(this.LIZJ);
        sb.append(", playProgress=");
        sb.append(this.LIZLLL);
        sb.append(", playTime=");
        sb.append(this.LJ);
        sb.append(", playStatus=");
        sb.append(this.LJFF);
        sb.append(", loadingTuningEffects=");
        sb.append(this.LJI);
        sb.append(", selectedTuningEffect=");
        sb.append(this.LJII);
        sb.append(", tuningEffectList=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C660160PoB(int i, int i2, int i3, float f, long j, IPlayer.PlayerStatus playerStatus, boolean z, Pair<TuningEffectItem, Boolean> pair, List<TuningEffectItem> list) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = f;
        this.LJ = j;
        this.LJFF = playerStatus;
        this.LJI = z;
        this.LJII = pair;
        this.LJIIIIZZ = list;
    }

    public static C660160PoB LIZ(C660160PoB c660160PoB, int i, int i2, int i3, float f, long j, IPlayer.PlayerStatus playerStatus, Pair pair, List list, int i4) {
        boolean z;
        List list2 = list;
        Pair pair2 = pair;
        IPlayer.PlayerStatus playerStatus2 = playerStatus;
        long j2 = j;
        float f2 = f;
        int i5 = i3;
        int i6 = i2;
        int i7 = i;
        if ((i4 & 1) != 0) {
            i7 = c660160PoB.LIZ;
        }
        if ((i4 & 2) != 0) {
            i6 = c660160PoB.LIZIZ;
        }
        if ((i4 & 4) != 0) {
            i5 = c660160PoB.LIZJ;
        }
        if ((i4 & 8) != 0) {
            f2 = c660160PoB.LIZLLL;
        }
        if ((i4 & 16) != 0) {
            j2 = c660160PoB.LJ;
        }
        if ((i4 & 32) != 0) {
            playerStatus2 = c660160PoB.LJFF;
        }
        if ((i4 & 64) != 0) {
            z = c660160PoB.LJI;
        } else {
            z = false;
        }
        if ((i4 & 128) != 0) {
            pair2 = c660160PoB.LJII;
        }
        if ((i4 & 256) != 0) {
            list2 = c660160PoB.LJIIIIZZ;
        }
        c660160PoB.getClass();
        return new C660160PoB(i7, i6, i5, f2, j2, playerStatus2, z, pair2, list2);
    }
}
