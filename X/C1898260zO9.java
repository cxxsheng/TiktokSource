package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.widget.ChapterOuterSeekBar;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zO9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898260zO9 {
    public final boolean LIZ;
    public final C0UVE LIZIZ;
    public final List<ChapterOuterSeekBar.ChapterBean> LIZJ;
    public final C1898240zO7 LIZLLL;
    public final C1898240zO7 LJ;
    public final C1898240zO7 LJFF;
    public final boolean LJI;
    public final Integer LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1898260zO9)) {
            return false;
        }
        C1898260zO9 c1898260zO9 = (C1898260zO9) obj;
        return this.LIZ == c1898260zO9.LIZ && Intrinsics.areEqual(this.LIZIZ, c1898260zO9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1898260zO9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1898260zO9.LIZLLL) && Intrinsics.areEqual(this.LJ, c1898260zO9.LJ) && Intrinsics.areEqual(this.LJFF, c1898260zO9.LJFF) && this.LJI == c1898260zO9.LJI && Intrinsics.areEqual(this.LJII, c1898260zO9.LJII);
    }

    public final int hashCode() {
        int iHashCode = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31;
        List<ChapterOuterSeekBar.ChapterBean> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        C1898240zO7 c1898240zO7 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c1898240zO7 == null ? 0 : c1898240zO7.hashCode())) * 31;
        C1898240zO7 c1898240zO72 = this.LJ;
        int iHashCode4 = (iHashCode3 + (c1898240zO72 == null ? 0 : c1898240zO72.hashCode())) * 31;
        C1898240zO7 c1898240zO73 = this.LJFF;
        int iHashCode5 = (((iHashCode4 + (c1898240zO73 == null ? 0 : c1898240zO73.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        Integer num = this.LJII;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChapterDetailProcessStates(textBarIsOpen=");
        sb.append(this.LIZ);
        sb.append(", playTimeLine=");
        sb.append(this.LIZIZ);
        sb.append(", updateChapters=");
        sb.append(this.LIZJ);
        sb.append(", update=");
        sb.append(this.LIZLLL);
        sb.append(", add=");
        sb.append(this.LJ);
        sb.append(", delete=");
        sb.append(this.LJFF);
        sb.append(", clear=");
        sb.append(this.LJI);
        sb.append(", color=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1898260zO9(boolean z, C0UVE playTimeLine, List<ChapterOuterSeekBar.ChapterBean> list, C1898240zO7 c1898240zO7, C1898240zO7 c1898240zO72, C1898240zO7 c1898240zO73, boolean z2, Integer num) {
        Intrinsics.checkNotNullParameter(playTimeLine, "playTimeLine");
        this.LIZ = z;
        this.LIZIZ = playTimeLine;
        this.LIZJ = list;
        this.LIZLLL = c1898240zO7;
        this.LJ = c1898240zO72;
        this.LJFF = c1898240zO73;
        this.LJI = z2;
        this.LJII = num;
    }

    public static C1898260zO9 LIZ(C1898260zO9 c1898260zO9, boolean z, C0UVE c0uve, C1898240zO7 c1898240zO7, C1898240zO7 c1898240zO72, C1898240zO7 c1898240zO73, boolean z2, Integer num, int i) {
        List<ChapterOuterSeekBar.ChapterBean> list;
        Integer num2 = num;
        boolean z3 = z2;
        C1898240zO7 c1898240zO74 = c1898240zO73;
        C1898240zO7 c1898240zO75 = c1898240zO72;
        C1898240zO7 c1898240zO76 = c1898240zO7;
        C0UVE playTimeLine = c0uve;
        boolean z4 = z;
        if ((i & 1) != 0) {
            z4 = c1898260zO9.LIZ;
        }
        if ((i & 2) != 0) {
            playTimeLine = c1898260zO9.LIZIZ;
        }
        if ((i & 4) != 0) {
            list = c1898260zO9.LIZJ;
        } else {
            list = null;
        }
        if ((i & 8) != 0) {
            c1898240zO76 = c1898260zO9.LIZLLL;
        }
        if ((i & 16) != 0) {
            c1898240zO75 = c1898260zO9.LJ;
        }
        if ((i & 32) != 0) {
            c1898240zO74 = c1898260zO9.LJFF;
        }
        if ((i & 64) != 0) {
            z3 = c1898260zO9.LJI;
        }
        if ((i & 128) != 0) {
            num2 = c1898260zO9.LJII;
        }
        c1898260zO9.getClass();
        Intrinsics.checkNotNullParameter(playTimeLine, "playTimeLine");
        return new C1898260zO9(z4, playTimeLine, list, c1898240zO76, c1898240zO75, c1898240zO74, z3, num2);
    }
}
