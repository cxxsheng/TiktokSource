package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0mCD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391140mCD {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final float LJFF;
    public final float LJI;
    public final float LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final float LJIIJ;
    public final float LJIIJJI;

    public C1391140mCD() {
        this(0, 0, 0.0f, 0.0f, 0.0f, 4095);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Float.valueOf(this.LJFF), Float.valueOf(this.LJI), Float.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ), Float.valueOf(this.LJIIJ), Float.valueOf(this.LJIIJJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1391140mCD) {
            return CheckNpe.checkEqual(((C1391140mCD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CKBeautySeekBarViewConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1391140mCD(int i, int i2, float f, float f2, float f3, int i3) {
        int i4;
        int i5;
        float f4;
        boolean z;
        if ((i3 & 1) != 0) {
            i4 = R.color.__res_0x7f061c27;
        } else {
            i4 = 0;
        }
        i = (i3 & 2) != 0 ? R.color.__res_0x7f061bb4 : i;
        i2 = (i3 & 4) != 0 ? R.color.__res_0x7f0618bd : i2;
        int i6 = i3 & 8;
        int i7 = R.color.white;
        if (i6 != 0) {
            i5 = R.color.white;
        } else {
            i5 = 0;
        }
        i7 = (i3 & 16) == 0 ? 0 : i7;
        if ((i3 & 32) != 0) {
            f4 = 3.0f;
        } else {
            f4 = 0.0f;
        }
        f = (i3 & 64) != 0 ? 11.0f : f;
        f2 = (i3 & 128) != 0 ? 12.0f : f2;
        if ((i3 & 512) != 0) {
            z = true;
        } else {
            z = false;
        }
        f3 = (i3 & 1024) != 0 ? 12.0f : f3;
        float f5 = (i3 & 2048) != 0 ? 4.0f : 0.0f;
        this.LIZ = i4;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i5;
        this.LJ = i7;
        this.LJFF = f4;
        this.LJI = f;
        this.LJII = f2;
        this.LJIIIIZZ = false;
        this.LJIIIZ = z;
        this.LJIIJ = f3;
        this.LJIIJJI = f5;
    }
}
