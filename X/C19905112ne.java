package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* renamed from: X.12ne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19905112ne {
    public final int LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public final List<Long> LJFF;
    public long LJI;
    public int LJII;
    public final long LJIIIIZZ;

    public C19905112ne() {
        this(0, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), this.LJFF, Long.valueOf(this.LJI), Integer.valueOf(this.LJII), Long.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19905112ne) {
            return CheckNpe.checkEqual(((C19905112ne) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MemCollectResult:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C19905112ne(int i, int i2) {
        ArrayList arrayList;
        i = (i2 & 1) != 0 ? 0 : i;
        if ((i2 & 32) != 0) {
            arrayList = new ArrayList();
        } else {
            arrayList = null;
        }
        this.LIZ = i;
        this.LIZIZ = false;
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        this.LJ = 0L;
        this.LJFF = arrayList;
        this.LJI = 0L;
        this.LJII = 0;
        this.LJIIIIZZ = 0L;
    }
}
