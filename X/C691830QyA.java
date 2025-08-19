package X;

import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0QyA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C691830QyA {
    public final int LIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final boolean LJI;
    public final int LIZIZ = LivePhotoEditExperiments.DEFAULT;
    public final int LJFF = 2;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C691830QyA) {
            return CheckNpe.checkEqual(((C691830QyA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LivePhotoConfig:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C691830QyA(int i, int i2, int i3, boolean z, boolean z2) {
        this.LIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z;
        this.LJ = i3;
        this.LJI = z2;
    }
}
