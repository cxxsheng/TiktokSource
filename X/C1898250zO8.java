package X;

import android.graphics.Rect;
import com.ss.android.ugc.aweme.feed.widget.ChapterOuterSeekBar;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zO8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898250zO8 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final List<Long> LIZJ;
    public final Rect LIZLLL;
    public final C0UVE LJ;
    public final long LJFF;
    public final List<ChapterOuterSeekBar.ChapterBean> LJI;
    public final C1898240zO7 LJII;
    public final C1898240zO7 LJIIIIZZ;
    public final C1898240zO7 LJIIIZ;
    public final boolean LJIIJ;
    public final Integer LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1898250zO8)) {
            return false;
        }
        C1898250zO8 c1898250zO8 = (C1898250zO8) obj;
        return this.LIZ == c1898250zO8.LIZ && this.LIZIZ == c1898250zO8.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1898250zO8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1898250zO8.LIZLLL) && Intrinsics.areEqual(this.LJ, c1898250zO8.LJ) && this.LJFF == c1898250zO8.LJFF && Intrinsics.areEqual(this.LJI, c1898250zO8.LJI) && Intrinsics.areEqual(this.LJII, c1898250zO8.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1898250zO8.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1898250zO8.LJIIIZ) && this.LJIIJ == c1898250zO8.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1898250zO8.LJIIJJI);
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        long j = this.LJFF;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        List<ChapterOuterSeekBar.ChapterBean> list = this.LJI;
        int iHashCode2 = (i + (list == null ? 0 : list.hashCode())) * 31;
        C1898240zO7 c1898240zO7 = this.LJII;
        int iHashCode3 = (iHashCode2 + (c1898240zO7 == null ? 0 : c1898240zO7.hashCode())) * 31;
        C1898240zO7 c1898240zO72 = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (c1898240zO72 == null ? 0 : c1898240zO72.hashCode())) * 31;
        C1898240zO7 c1898240zO73 = this.LJIIIZ;
        int iHashCode5 = (((iHashCode4 + (c1898240zO73 == null ? 0 : c1898240zO73.hashCode())) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        Integer num = this.LJIIJJI;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "ChapterProcessStates(showChapterText=" + this.LIZ + ", textBarIsOpen=" + this.LIZIZ + ", updateChapterProcess=" + this.LIZJ + ", rect=" + this.LIZLLL + ", playTimeLine=" + this.LJ + ", videoDur=" + this.LJFF + ", updateChapters=" + this.LJI + ", update=" + this.LJII + ", add=" + this.LJIIIIZZ + ", delete=" + this.LJIIIZ + ", clear=" + this.LJIIJ + ", color=" + this.LJIIJJI + ')';
    }

    public static C1898250zO8 LIZ(C1898250zO8 c1898250zO8, boolean z, List list, C0UVE c0uve, C1898240zO7 c1898240zO7, C1898240zO7 c1898240zO72, C1898240zO7 c1898240zO73, boolean z2, Integer num, int i) {
        boolean z3;
        Rect rect;
        long j;
        Integer num2 = num;
        boolean z4 = z2;
        boolean z5 = z;
        C1898240zO7 c1898240zO74 = c1898240zO72;
        C1898240zO7 c1898240zO75 = c1898240zO7;
        C1898240zO7 c1898240zO76 = c1898240zO73;
        List updateChapterProcess = list;
        C0UVE playTimeLine = c0uve;
        if ((i & 1) != 0) {
            z3 = c1898250zO8.LIZ;
        } else {
            z3 = false;
        }
        if ((i & 2) != 0) {
            z5 = c1898250zO8.LIZIZ;
        }
        if ((i & 4) != 0) {
            updateChapterProcess = c1898250zO8.LIZJ;
        }
        List<ChapterOuterSeekBar.ChapterBean> list2 = null;
        if ((i & 8) != 0) {
            rect = c1898250zO8.LIZLLL;
        } else {
            rect = null;
        }
        if ((i & 16) != 0) {
            playTimeLine = c1898250zO8.LJ;
        }
        if ((i & 32) != 0) {
            j = c1898250zO8.LJFF;
        } else {
            j = 0;
        }
        if ((i & 64) != 0) {
            list2 = c1898250zO8.LJI;
        }
        if ((i & 128) != 0) {
            c1898240zO75 = c1898250zO8.LJII;
        }
        if ((i & 256) != 0) {
            c1898240zO74 = c1898250zO8.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            c1898240zO76 = c1898250zO8.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            z4 = c1898250zO8.LJIIJ;
        }
        if ((i & 2048) != 0) {
            num2 = c1898250zO8.LJIIJJI;
        }
        c1898250zO8.getClass();
        Intrinsics.checkNotNullParameter(updateChapterProcess, "updateChapterProcess");
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(playTimeLine, "playTimeLine");
        return new C1898250zO8(z3, z5, updateChapterProcess, rect, playTimeLine, j, list2, c1898240zO75, c1898240zO74, c1898240zO76, z4, num2);
    }

    public C1898250zO8(boolean z, boolean z2, List<Long> updateChapterProcess, Rect rect, C0UVE playTimeLine, long j, List<ChapterOuterSeekBar.ChapterBean> list, C1898240zO7 c1898240zO7, C1898240zO7 c1898240zO72, C1898240zO7 c1898240zO73, boolean z3, Integer num) {
        Intrinsics.checkNotNullParameter(updateChapterProcess, "updateChapterProcess");
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(playTimeLine, "playTimeLine");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = updateChapterProcess;
        this.LIZLLL = rect;
        this.LJ = playTimeLine;
        this.LJFF = j;
        this.LJI = list;
        this.LJII = c1898240zO7;
        this.LJIIIIZZ = c1898240zO72;
        this.LJIIIZ = c1898240zO73;
        this.LJIIJ = z3;
        this.LJIIJJI = num;
    }
}
