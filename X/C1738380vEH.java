package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vEH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1738380vEH {
    public final long LIZ;
    public final int LIZIZ;
    public final Map<String, C1738420vEL> LIZJ;
    public int LIZLLL;
    public final ArrayList<Long> LJ;
    public int LJFF;
    public String LJI;
    public long LJII;
    public final int LJIIIIZZ;

    public C1738380vEH() {
        this(0L, 0, 0, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1738380vEH)) {
            return false;
        }
        C1738380vEH c1738380vEH = (C1738380vEH) obj;
        return this.LIZ == c1738380vEH.LIZ && this.LIZIZ == c1738380vEH.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1738380vEH.LIZJ) && this.LIZLLL == c1738380vEH.LIZLLL && Intrinsics.areEqual(this.LJ, c1738380vEH.LJ) && this.LJFF == c1738380vEH.LJFF && Intrinsics.areEqual(this.LJI, c1738380vEH.LJI) && this.LJII == c1738380vEH.LJII && this.LJIIIIZZ == c1738380vEH.LJIIIIZZ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31;
        String str = this.LJI;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j2 = this.LJII;
        return ((((iHashCode + iHashCode2) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputMobTempData(startTime=");
        sb.append(this.LIZ);
        sb.append(", startTextSize=");
        sb.append(this.LIZIZ);
        sb.append(", actions=");
        sb.append(this.LIZJ);
        sb.append(", inputTimes=");
        sb.append(this.LIZLLL);
        sb.append(", frameList=");
        sb.append(this.LJ);
        sb.append(", textSize=");
        sb.append(this.LJFF);
        sb.append(", setTextFrom=");
        sb.append(this.LJI);
        sb.append(", startGc=");
        sb.append(this.LJII);
        sb.append(", chatType=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1738380vEH(long j, int i, int i2, int i3) {
        LinkedHashMap actions;
        int i4;
        ArrayList<Long> frameList;
        j = (i3 & 1) != 0 ? 0L : j;
        i = (i3 & 2) != 0 ? 0 : i;
        if ((i3 & 4) != 0) {
            actions = new LinkedHashMap();
        } else {
            actions = null;
        }
        if ((i3 & 8) != 0) {
            i4 = 1;
        } else {
            i4 = 0;
        }
        if ((i3 & 16) != 0) {
            frameList = new ArrayList<>();
        } else {
            frameList = null;
        }
        i2 = (i3 & 256) != 0 ? -1 : i2;
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(frameList, "frameList");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = actions;
        this.LIZLLL = i4;
        this.LJ = frameList;
        this.LJFF = 0;
        this.LJI = null;
        this.LJII = 0L;
        this.LJIIIIZZ = i2;
    }
}
