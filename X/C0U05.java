package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U05, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U05 {
    public final long LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final int LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0U05() {
        this(0L, null, 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0U05)) {
            return false;
        }
        C0U05 c0u05 = (C0U05) obj;
        return this.LIZ == c0u05.LIZ && this.LIZIZ == c0u05.LIZIZ && this.LIZJ == c0u05.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0u05.LIZLLL) && this.LJ == c0u05.LJ && this.LJFF == c0u05.LJFF && this.LJI == c0u05.LJI && this.LJII == c0u05.LJII && this.LJIIIIZZ == c0u05.LJIIIIZZ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (((i + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        return ((((((((((i2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJ) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateInfo(startActionTime=");
        sb.append(this.LIZ);
        sb.append(", endActionTime=");
        sb.append(this.LIZIZ);
        sb.append(", isEnd=");
        sb.append(this.LIZJ);
        sb.append(", templateId=");
        sb.append(this.LIZLLL);
        sb.append(", templateType=");
        sb.append(this.LJ);
        sb.append(", templateSlotNum=");
        sb.append(this.LJFF);
        sb.append(", isMultiTrackTemplate=");
        sb.append(this.LJI);
        sb.append(", isAigcTemplate=");
        sb.append(this.LJII);
        sb.append(", templateDragType=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C0U05 LIZ(C0U05 c0u05, long j, long j2, boolean z, int i) {
        String str;
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        boolean z4 = z;
        long j3 = j2;
        long j4 = j;
        if ((i & 1) != 0) {
            j4 = c0u05.LIZ;
        }
        if ((i & 2) != 0) {
            j3 = c0u05.LIZIZ;
        }
        if ((i & 4) != 0) {
            z4 = c0u05.LIZJ;
        }
        if ((i & 8) != 0) {
            str = c0u05.LIZLLL;
        } else {
            str = null;
        }
        if ((i & 16) != 0) {
            i2 = c0u05.LJ;
        } else {
            i2 = 0;
        }
        if ((i & 32) != 0) {
            i3 = c0u05.LJFF;
        } else {
            i3 = 0;
        }
        if ((i & 64) != 0) {
            z2 = c0u05.LJI;
        } else {
            z2 = false;
        }
        if ((i & 128) != 0) {
            z3 = c0u05.LJII;
        } else {
            z3 = false;
        }
        if ((i & 256) != 0) {
            i4 = c0u05.LJIIIIZZ;
        } else {
            i4 = 0;
        }
        c0u05.getClass();
        return new C0U05(j4, j3, z4, str, i2, i3, z2, z3, i4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0U05(long j, String str, int i, boolean z, boolean z2, int i2, int i3) {
        int i4;
        int i5 = i2;
        String str2 = str;
        boolean z3 = z;
        int i6 = i;
        boolean z4 = z2;
        long j2 = (i3 & 1) != 0 ? 0L : j;
        str2 = (i3 & 8) != 0 ? null : str2;
        if ((i3 & 16) != 0) {
            i4 = 5;
        } else {
            i4 = 0;
        }
        this(j2, 0L, false, str2, i4, (i3 & 32) != 0 ? 0 : i6, (i3 & 64) != 0 ? false : z3, (i3 & 128) != 0 ? false : z4, (i3 & 256) != 0 ? 0 : i5);
    }

    public C0U05(long j, long j2, boolean z, String str, int i, int i2, boolean z2, boolean z3, int i3) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = z;
        this.LIZLLL = str;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = z2;
        this.LJII = z3;
        this.LJIIIIZZ = i3;
    }
}
