package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0VD0, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VD0 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0VD0) {
            return CheckNpe.checkEqual(((C0VD0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IThemeFragment$ThemeViewIds:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0VD0(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        int i9 = i5;
        int i10 = i4;
        int i11 = (i6 & 4) != 0 ? -1 : i3;
        i10 = (i6 & 8) != 0 ? -1 : i10;
        i9 = (i6 & 16) != 0 ? -1 : i9;
        if ((i6 & 32) != 0) {
            i7 = -1;
        } else {
            i7 = 0;
        }
        if ((i6 & 64) != 0) {
            i8 = -1;
        } else {
            i8 = 0;
        }
        this(i, i2, i11, i10, i9, i7, i8);
    }

    public C0VD0(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
    }
}
