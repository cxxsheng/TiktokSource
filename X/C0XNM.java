package X;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0XNM, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XNM {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final int LJIIIIZZ;
    public final boolean LJIIIZ;

    public C0XNM() {
        this(false, 0, 0, false, false, false, 1023);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0XNM) {
            return CheckNpe.checkEqual(((C0XNM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReplayCollectorConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0XNM(boolean z, int i, int i2, boolean z2, boolean z3, boolean z4, int i3) {
        boolean z5;
        int i4;
        if ((i3 & 1) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        z = (i3 & 2) != 0 ? false : z;
        int i5 = i3 & 4;
        int i6 = LivePhotoEditExperiments.DEFAULT;
        if (i5 != 0) {
            i4 = LivePhotoEditExperiments.DEFAULT;
        } else {
            i4 = 0;
        }
        boolean z6 = (i3 & 8) != 0;
        i = (i3 & 16) != 0 ? 100 : i;
        i2 = (i3 & 32) != 0 ? CameraPositionSearchWaitTime.DEFAULT : i2;
        z2 = (i3 & 64) != 0 ? false : z2;
        z3 = (i3 & 128) != 0 ? false : z3;
        i6 = (i3 & 256) == 0 ? 0 : i6;
        z4 = (i3 & 512) != 0 ? false : z4;
        this.LIZ = z5;
        this.LIZIZ = z;
        this.LIZJ = i4;
        this.LIZLLL = z6;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = z2;
        this.LJII = z3;
        this.LJIIIIZZ = i6;
        this.LJIIIZ = z4;
    }
}
