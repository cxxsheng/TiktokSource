package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ttm.player.MediaPlayer;
import java.util.Objects;

/* renamed from: X.1DPv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2259681DPv {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;

    public C2259681DPv() {
        this(0, 0, 0, 0, 0, 0, 0, 0, false, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2259681DPv) {
            return CheckNpe.checkEqual(((C2259681DPv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TitleItemConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2259681DPv(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, int i9) {
        i = (i9 & 1) != 0 ? 0 : i;
        i2 = (i9 & 2) != 0 ? 0 : i2;
        i3 = (i9 & 4) != 0 ? 0 : i3;
        i4 = (i9 & 8) != 0 ? 0 : i4;
        i5 = (i9 & 16) != 0 ? 0 : i5;
        i6 = (i9 & 32) != 0 ? 0 : i6;
        i7 = (i9 & 64) != 0 ? 0 : i7;
        i8 = (i9 & 128) != 0 ? 0 : i8;
        z = (i9 & 256) != 0 ? false : z;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
        this.LJII = i8;
        this.LJIIIIZZ = z;
    }
}
