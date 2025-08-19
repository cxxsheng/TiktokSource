package X;

import android.os.Bundle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LJY, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LJY {
    public int LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final Bundle LJ;

    public C0LJY() {
        this(0, false, 0, null, null, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LJY) {
            return CheckNpe.checkEqual(((C0LJY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AuthorizeErrorState:%s,%s,%s,%s,%s", LIZ());
    }

    public C0LJY(int i, boolean z, int i2, String str, Bundle bundle, int i3) {
        i = (i3 & 1) != 0 ? 0 : i;
        z = (i3 & 2) != 0 ? false : z;
        i2 = (i3 & 4) != 0 ? -1 : i2;
        str = (i3 & 8) != 0 ? null : str;
        bundle = (i3 & 16) != 0 ? null : bundle;
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = i2;
        this.LIZLLL = str;
        this.LJ = bundle;
    }
}
