package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ttm.player.MediaPlayer;
import java.util.Objects;

/* renamed from: X.0VWw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C803430VWw implements C0V3H {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C803430VWw() {
        this(false, (int) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C803430VWw) {
            return CheckNpe.checkEqual(((C803430VWw) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AccountOtherLoginSectionUIState:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public static C803430VWw LIZ(C803430VWw c803430VWw, boolean z) {
        boolean z2 = c803430VWw.LIZIZ;
        int i = c803430VWw.LIZJ;
        boolean z3 = c803430VWw.LIZLLL;
        boolean z4 = c803430VWw.LJ;
        boolean z5 = c803430VWw.LJFF;
        boolean z6 = c803430VWw.LJI;
        boolean z7 = c803430VWw.LJII;
        boolean z8 = c803430VWw.LJIIIIZZ;
        c803430VWw.getClass();
        return new C803430VWw(z, z2, z3, z4, z5, z6, z7, z8, i);
    }

    public C803430VWw(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, int i) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = z6;
        this.LJII = z7;
        this.LJIIIIZZ = z8;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C803430VWw(boolean z, int i, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i2) {
        boolean z8;
        boolean z9 = z7;
        boolean z10 = z6;
        boolean z11 = z5;
        boolean z12 = z4;
        boolean z13 = z3;
        boolean z14 = z2;
        int i3 = i;
        boolean z15 = z;
        if ((i2 & 1) != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this(z8, (i2 & 2) != 0 ? false : z15, (i2 & 8) != 0 ? false : z14, (i2 & 16) != 0 ? true : z13, (i2 & 32) != 0 ? true : z12, (i2 & 64) != 0 ? false : z11, (i2 & 128) != 0 ? false : z10, (i2 & 256) != 0 ? false : z9, (i2 & 4) != 0 ? 0 : i3);
    }
}
